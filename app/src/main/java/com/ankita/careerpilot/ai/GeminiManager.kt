package com.ankita.careerpilot.ai

import android.util.Log
import com.ankita.careerpilot.BuildConfig
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.OkHttpClient
import okhttp3.Request
import okhttp3.RequestBody.Companion.toRequestBody
import org.json.JSONArray
import org.json.JSONObject
import java.util.concurrent.TimeUnit

object GeminiManager {

    // Primary model — tried first.
    private const val PRIMARY_MODEL = "gemini-flash-latest"

    // Fallback model — used if primary keeps failing with transient errors.
    // NOTE: use "-latest" aliases only. Dated/versioned model names (e.g.
    // "gemini-2.5-flash-lite") get cut off from new projects/keys over time
    // and start returning HTTP 404 "no longer available to new users".
    private const val FALLBACK_MODEL = "gemini-flash-lite-latest"

    private const val API_BASE =
        "https://generativelanguage.googleapis.com/v1beta/models"

    // How many times we'll retry a transient (overloaded/rate-limited) failure,
    // PER MODEL. So total attempts = MAX_ATTEMPTS_PER_MODEL * 2 (primary + fallback).
    private const val MAX_ATTEMPTS_PER_MODEL = 2

    // Base backoff in ms. Actual wait = BASE_BACKOFF_MS * 2^attempt (+ small jitter).
    private const val BASE_BACKOFF_MS = 3000L

    private val client = OkHttpClient.Builder()
        .connectTimeout(60, TimeUnit.SECONDS)
        .readTimeout(60, TimeUnit.SECONDS)
        .writeTimeout(60, TimeUnit.SECONDS)
        .build()

    fun analyzeResume(
        resumeText: String
    ): String {

        Log.d(
            "CareerPilot",
            "API Key Length = ${BuildConfig.GEMINI_API_KEY.length}"
        )

        Log.d(
            "CareerPilot",
            "Resume Length = ${resumeText.length}"
        )

        val prompt = """
You are an expert ATS Resume Analyzer and HR Recruiter.

Analyze the following resume carefully.

Return ONLY VALID JSON.

Never return markdown.
Never return explanation.
Never wrap inside ```json.

Schema:

{
  "resumeName":"",
  "resumeUrl":"",
  "name":"",
  "email":"",
  "phone":"",
  "github":"",
  "linkedin":"",
  "summary":"",

  "skills":[
    ""
  ],

  "education":[
    {
      "degree":"",
      "college":"",
      "cgpa":"",
      "duration":""
    }
  ],

  "experience":[
    {
      "company":"",
      "role":"",
      "duration":"",
      "description":""
    }
  ],

  "projects":[
    {
      "title":"",
      "technologies":[
        ""
      ],
      "description":""
    }
  ],

  "certifications":[
    {
      "name":"",
      "issuer":"",
      "year":""
    }
  ],

  "atsScore":0,

  "strengths":[
    ""
  ],

  "weaknesses":[
    ""
  ],

  "missingSkills":[
    ""
  ],

  "suggestions":[
    ""
  ]
}

Rules:

1. Return ONLY JSON.
2. Never convert objects into strings.
3. Technologies must always be array.
4. ATS score must be 0-100.
5. Empty value -> "".
6. Missing list -> [].
7. Summary maximum 80 words.

Resume:

$resumeText
""".trimIndent()

        val requestJson = JSONObject().apply {

            put(
                "contents",
                JSONArray().put(
                    JSONObject().apply {
                        put(
                            "parts",
                            JSONArray().put(
                                JSONObject().apply {
                                    put("text", prompt)
                                }
                            )
                        )
                    }
                )
            )

            put(
                "generationConfig",
                JSONObject().apply {
                    put("responseMimeType", "application/json")
                    put("temperature", 0.2)
                    put("topP", 0.8)
                    put("topK", 40)
                    put("maxOutputTokens", 8192)
                }
            )

        }

        val bodyString = requestJson.toString()

        // Models to try, in order. Primary first, then fallback.
        val modelsToTry = listOf(PRIMARY_MODEL, FALLBACK_MODEL)

        var lastException: Exception? = null

        for ((modelIndex, modelName) in modelsToTry.withIndex()) {

            val url = "$API_BASE/$modelName:generateContent?key=${BuildConfig.GEMINI_API_KEY}"

            val request = Request.Builder()
                .url(url)
                .post(bodyString.toRequestBody("application/json".toMediaType()))
                .build()

            repeat(MAX_ATTEMPTS_PER_MODEL) { attempt ->

                try {

                    Log.d(
                        "CareerPilot",
                        "Trying model = $modelName (attempt ${attempt + 1}/$MAX_ATTEMPTS_PER_MODEL)"
                    )

                    client.newCall(request).execute().use { response ->

                        if (!response.isSuccessful) {

                            val errorBody = response.body?.string()

                            Log.e("CareerPilot", "HTTP ${response.code} from $modelName")
                            Log.e("CareerPilot", errorBody ?: "Unknown Error")

                            val isTransient =
                                response.code == 429 ||
                                        response.code == 500 ||
                                        response.code == 502 ||
                                        response.code == 503 ||
                                        response.code == 504

                            val friendlyMessage = extractFriendlyMessage(
                                errorBody = errorBody,
                                httpCode = response.code
                            )

                            val isLastAttemptOnThisModel =
                                attempt == MAX_ATTEMPTS_PER_MODEL - 1

                            val isLastModel =
                                modelIndex == modelsToTry.size - 1

                            if (isTransient && !(isLastAttemptOnThisModel && isLastModel)) {

                                if (!isLastAttemptOnThisModel) {
                                    // Backoff and retry same model.
                                    val backoff =
                                        BASE_BACKOFF_MS * (1L shl attempt) +
                                                (0..500).random()

                                    Log.d(
                                        "CareerPilot",
                                        "Transient error (HTTP ${response.code}) on $modelName. " +
                                                "Retrying same model in ${backoff}ms " +
                                                "(attempt ${attempt + 1}/$MAX_ATTEMPTS_PER_MODEL)"
                                    )

                                    Thread.sleep(backoff)
                                } else {
                                    // Exhausted retries on this model — move to next model.
                                    Log.d(
                                        "CareerPilot",
                                        "Model $modelName exhausted retries. Falling back to next model."
                                    )
                                }

                                throw TransientGeminiException(friendlyMessage)
                            }

                            throw Exception(friendlyMessage)
                        }

                        val body = response.body?.string()
                            ?: throw Exception("Empty response from Gemini.")

                        Log.d("CareerPilot", "Full Response ($modelName) = $body")

                        val json = JSONObject(body)

                        val candidates = json.optJSONArray("candidates")
                            ?: throw Exception("No candidates returned.")

                        if (candidates.length() == 0) {
                            throw Exception("Gemini returned empty response.")
                        }

                        val candidate = candidates.getJSONObject(0)

                        Log.d(
                            "CareerPilot",
                            "Finish Reason = ${candidate.optString("finishReason")}"
                        )

                        if (candidate.has("safetyRatings")) {
                            Log.d(
                                "CareerPilot",
                                "Safety = ${candidate.getJSONArray("safetyRatings")}"
                            )
                        }

                        val content = candidate.optJSONObject("content")
                            ?: throw Exception("No content returned by Gemini.")

                        val parts = content.optJSONArray("parts")
                            ?: throw Exception("No parts returned by Gemini.")

                        if (parts.length() == 0) {
                            throw Exception("Gemini returned empty parts.")
                        }

                        val text = parts
                            .getJSONObject(0)
                            .optString("text")
                            .replace("```json", "")
                            .replace("```JSON", "")
                            .replace("```", "")
                            .trim()

                        if (text.isBlank()) {
                            throw Exception("Gemini returned blank response.")
                        }

                        // Success — return immediately, skipping any remaining models.
                        return text
                    }

                } catch (e: Exception) {
                    lastException = e
                    Log.e(
                        "CareerPilot",
                        "Model $modelName attempt ${attempt + 1} failed",
                        e
                    )
                }

            }
        }

        // Surface a clean, human-readable message rather than a raw JSON blob.
        val finalMessage = when (val e = lastException) {

            is TransientGeminiException ->
                "${e.message} Please try again in a minute."

            else ->
                e?.message ?: "Gemini request failed."

        }

        throw Exception(finalMessage)

    }

    /**
     * Pulls out the "message" field from Gemini's error JSON so the user
     * sees a readable sentence instead of a raw JSON blob. Falls back to
     * a generic message per HTTP code if parsing fails.
     */
    private fun extractFriendlyMessage(
        errorBody: String?,
        httpCode: Int
    ): String {

        if (!errorBody.isNullOrBlank()) {

            try {

                val errorJson = JSONObject(errorBody)
                    .optJSONObject("error")

                val message = errorJson?.optString("message")

                if (!message.isNullOrBlank()) {
                    return message
                }

            } catch (_: Exception) {
                // fall through to generic message below
            }

        }

        return when (httpCode) {

            429 -> "Gemini API rate limit reached."

            in 500..599 -> "Gemini API is temporarily unavailable."

            else -> "Gemini API Error ($httpCode)."

        }

    }

    /**
     * Marker exception used internally to track transient (retryable)
     * failures so the final error message can mention that it was
     * a temporary server-side issue.
     */
    private class TransientGeminiException(message: String) : Exception(message)

}