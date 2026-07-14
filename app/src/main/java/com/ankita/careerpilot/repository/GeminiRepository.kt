package com.ankita.careerpilot.repository

import com.ankita.careerpilot.ai.GeminiManager
import com.ankita.careerpilot.model.Certification
import com.ankita.careerpilot.model.Education
import com.ankita.careerpilot.model.Experience
import com.ankita.careerpilot.model.Project
import com.ankita.careerpilot.model.ResumeAnalysis
import org.json.JSONArray
import org.json.JSONObject

class GeminiRepository {

    suspend fun analyzeResume(
        resumeText: String
    ): Result<ResumeAnalysis> {

        return try {

            val response =
                GeminiManager.analyzeResume(resumeText)

            val cleanJson = response

                .replace("```json", "")

                .replace("```JSON", "")

                .replace("```", "")

                .trim()

            val json = JSONObject(cleanJson)

            val analysis = ResumeAnalysis(

                resumeName = json.optString("resumeName"),

                resumeUrl = json.optString("resumeUrl"),

                name = json.optString("name"),

                email = json.optString("email"),

                phone = json.optString("phone"),

                github = json.optString("github"),

                linkedin = json.optString("linkedin"),

                summary = json.optString("summary"),

                skills = parseStringList(
                    json.optJSONArray("skills")
                ),

                education = parseEducation(
                    json.optJSONArray("education")
                ),

                experience = parseExperience(
                    json.optJSONArray("experience")
                ),

                projects = parseProjects(
                    json.optJSONArray("projects")
                ),

                certifications = parseCertifications(
                    json.optJSONArray("certifications")
                ),

                atsScore = json
                    .optInt("atsScore")
                    .coerceIn(0, 100),

                strengths = parseStringList(
                    json.optJSONArray("strengths")
                ),

                weaknesses = parseStringList(
                    json.optJSONArray("weaknesses")
                ),

                missingSkills = parseStringList(
                    json.optJSONArray("missingSkills")
                ),

                suggestions = parseStringList(
                    json.optJSONArray("suggestions")
                ),

                rawText = resumeText,

                analyzedAt = System.currentTimeMillis()

            )

            Result.success(analysis)

        } catch (e: Exception) {

            Result.failure(e)

        }

    }

    private fun parseStringList(

        array: JSONArray?

    ): List<String> {

        if (array == null) return emptyList()

        val list = mutableListOf<String>()

        for (i in 0 until array.length()) {

            val value = array.optString(i)

            if (value.isNotBlank()) {

                list.add(value)

            }

        }

        return list

    }

    private fun parseEducation(

        array: JSONArray?

    ): List<Education> {

        if (array == null) return emptyList()

        val list = mutableListOf<Education>()

        for (i in 0 until array.length()) {

            val obj = array.optJSONObject(i)
                ?: continue

            list.add(

                Education(

                    degree = obj.optString("degree"),

                    college = obj.optString("college"),

                    cgpa = obj.optString("cgpa"),

                    duration = obj.optString("duration")

                )

            )

        }

        return list

    }

// ---------- PART 2 CONTINUES ----------
private fun parseExperience(

    array: JSONArray?

): List<Experience> {

    if (array == null) return emptyList()

    val list = mutableListOf<Experience>()

    for (i in 0 until array.length()) {

        val obj = array.optJSONObject(i)
            ?: continue

        list.add(

            Experience(

                company = obj.optString("company"),

                role = obj.optString("role"),

                duration = obj.optString("duration"),

                description = obj.optString("description")

            )

        )

    }

    return list

}

    private fun parseProjects(

        array: JSONArray?

    ): List<Project> {

        if (array == null) return emptyList()

        val list = mutableListOf<Project>()

        for (i in 0 until array.length()) {

            val obj = array.optJSONObject(i)
                ?: continue

            list.add(

                Project(

                    title = obj.optString("title"),

                    technologies = parseStringList(
                        obj.optJSONArray("technologies")
                    ),

                    description = obj.optString("description")

                )

            )

        }

        return list

    }

    private fun parseCertifications(

        array: JSONArray?

    ): List<Certification> {

        if (array == null) return emptyList()

        val list = mutableListOf<Certification>()

        for (i in 0 until array.length()) {

            val obj = array.optJSONObject(i)
                ?: continue

            list.add(

                Certification(

                    name = obj.optString("name"),

                    issuer = obj.optString("issuer"),

                    year = obj.optString("year")

                )

            )

        }

        return list

    }

}