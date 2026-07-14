package com.ankita.careerpilot.repository

import android.content.Context
import android.net.Uri
import com.ankita.careerpilot.firebase.FirebaseStorageManager
import com.ankita.careerpilot.model.ResumeAnalysis
import com.ankita.careerpilot.model.ResumeData
import com.ankita.careerpilot.ui.resume.analyzer.ATSCalculator
import com.ankita.careerpilot.utils.PdfTextExtractor

class ResumeRepository {

    private val geminiRepository = GeminiRepository()

    private val firebaseManager = FirebaseStorageManager()

    suspend fun analyzeResume(
        context: Context,
        uri: Uri
    ): Result<ResumeAnalysis> {

        return try {

            // -----------------------------
            // Extract Resume Text
            // -----------------------------

            val resumeText = PdfTextExtractor.extractText(
                context = context,
                uri = uri
            )

            if (resumeText.isBlank()) {

                return Result.failure(
                    Exception("Unable to read the selected resume.")
                )

            }

            // -----------------------------
            // Gemini Analysis
            // -----------------------------

            val geminiResult =
                geminiRepository.analyzeResume(resumeText)

            if (geminiResult.isFailure) {

                return Result.failure(

                    geminiResult.exceptionOrNull()
                        ?: Exception("Resume analysis failed.")

                )

            }

            val aiAnalysis =
                geminiResult.getOrThrow()

            // -----------------------------
            // Local ATS Calculation
            // -----------------------------

            val resumeData = ResumeData(

                name = aiAnalysis.name,

                email = aiAnalysis.email,

                phone = aiAnalysis.phone,

                github = aiAnalysis.github,

                linkedin = aiAnalysis.linkedin,

                summary = aiAnalysis.summary,

                skills = aiAnalysis.skills,

                education = aiAnalysis.education,

                experience = aiAnalysis.experience,

                projects = aiAnalysis.projects,

                certifications = aiAnalysis.certifications,

                rawText = resumeText

            )

            val (localScore, localSuggestions) =

                ATSCalculator.calculate(resumeData)

            val finalScore =

                if (aiAnalysis.atsScore > 0) {

                    ((aiAnalysis.atsScore * 0.6) +
                            (localScore * 0.4))
                        .toInt()
                        .coerceIn(0, 100)

                } else {

                    localScore

                }

            val finalAnalysis = aiAnalysis.copy(

                atsScore = finalScore,

                rawText = resumeText,

                analyzedAt = System.currentTimeMillis(),

                suggestions = (
                        aiAnalysis.suggestions +
                                localSuggestions
                        ).distinct()

            )
            // -----------------------------
            // Upload Resume PDF
            // -----------------------------

            val fileName =
                "resume_${System.currentTimeMillis()}.pdf"

            val downloadUrl = firebaseManager.uploadResume(

                fileUri = uri,

                fileName = fileName

            )

            // -----------------------------
            // Save Analysis
            // -----------------------------

            val analysisToSave = finalAnalysis.copy(

                resumeName = fileName,

                resumeUrl = downloadUrl

            )

            firebaseManager.saveResumeAnalysis(

                analysis = analysisToSave,

                resumeUrl = downloadUrl,

                resumeName = fileName

            )

            // -----------------------------
            // Update User Document
            // -----------------------------

            firebaseManager.updateUser(

                atsScore = analysisToSave.atsScore,

                resumeUrl = downloadUrl,

                resumeName = fileName,

                analyzedAt = analysisToSave.analyzedAt

            )

            Result.success(
                analysisToSave
            )

        } catch (e: Exception) {

            Result.failure(e)

        }

    }

}