package com.ankita.careerpilot.firebase

import android.net.Uri
import com.ankita.careerpilot.model.Certification
import com.ankita.careerpilot.model.Education
import com.ankita.careerpilot.model.Experience
import com.ankita.careerpilot.model.Project
import com.ankita.careerpilot.model.ResumeAnalysis
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.DocumentSnapshot
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.ListenerRegistration
import com.google.firebase.storage.FirebaseStorage
import kotlinx.coroutines.tasks.await

class FirebaseStorageManager {

    private val auth = FirebaseAuth.getInstance()

    private val firestore = FirebaseFirestore.getInstance()

    private val storage = FirebaseStorage.getInstance(
        "gs://careerpilot-b4d99.firebasestorage.app"
    )

    suspend fun uploadResume(

        fileUri: Uri,

        fileName: String

    ): String {

        val user = auth.currentUser
            ?: throw Exception("User not logged in.")

        val storageRef = storage.reference
            .child("resume_pdfs")
            .child(user.uid)
            .child(fileName)

        storageRef.putFile(fileUri).await()

        return storageRef
            .downloadUrl
            .await()
            .toString()

    }

    suspend fun saveResumeAnalysis(

        analysis: ResumeAnalysis,

        resumeUrl: String,

        resumeName: String

    ) {

        val user = auth.currentUser
            ?: throw Exception("User not logged in.")

        val document = hashMapOf(

            "uid" to user.uid,

            "resumeName" to resumeName,

            "resumeUrl" to resumeUrl,

            "name" to analysis.name,

            "email" to analysis.email,

            "phone" to analysis.phone,

            "github" to analysis.github,

            "linkedin" to analysis.linkedin,

            "summary" to analysis.summary,

            "skills" to analysis.skills,

            "education" to analysis.education.map {

                mapOf(

                    "degree" to it.degree,

                    "college" to it.college,

                    "cgpa" to it.cgpa,

                    "duration" to it.duration

                )

            },

            "experience" to analysis.experience.map {

                mapOf(

                    "company" to it.company,

                    "role" to it.role,

                    "duration" to it.duration,

                    "description" to it.description

                )

            },

            "projects" to analysis.projects.map {

                mapOf(

                    "title" to it.title,

                    "technologies" to it.technologies,

                    "description" to it.description

                )

            },

            "certifications" to analysis.certifications.map {

                mapOf(

                    "name" to it.name,

                    "issuer" to it.issuer,

                    "year" to it.year

                )

            },

            "atsScore" to analysis.atsScore,

            "strengths" to analysis.strengths,

            "weaknesses" to analysis.weaknesses,

            "missingSkills" to analysis.missingSkills,

            "suggestions" to analysis.suggestions,

            "rawText" to analysis.rawText,

            "analyzedAt" to analysis.analyzedAt

        )

        firestore

            .collection("resumeAnalysis")

            .document(user.uid)

            .set(document)

            .await()

    }
    suspend fun updateUser(

        atsScore: Int,

        resumeUrl: String,

        resumeName: String,

        analyzedAt: Long

    ) {

        val user = auth.currentUser
            ?: throw Exception("User not logged in.")

        firestore

            .collection("users")

            .document(user.uid)

            .update(

                mapOf(

                    "resumeUploaded" to true,

                    "latestATSScore" to atsScore,

                    "latestResumeUrl" to resumeUrl,

                    "latestResumeName" to resumeName,

                    "lastResumeAnalysis" to analyzedAt

                )

            )

            .await()

    }

    fun observeLatestATS(

        onChanged: (Int) -> Unit,

        onError: (String) -> Unit

    ): ListenerRegistration {

        val user = auth.currentUser
            ?: throw IllegalStateException("User not logged in.")

        return firestore

            .collection("users")

            .document(user.uid)

            .addSnapshotListener { snapshot, error ->

                if (error != null) {

                    onError(
                        error.localizedMessage ?: "Failed to fetch ATS score."
                    )

                    return@addSnapshotListener

                }

                val score = snapshot
                    ?.getLong("latestATSScore")
                    ?.toInt()
                    ?: 0

                onChanged(score)

            }

    }

    suspend fun getLatestAnalysis(): ResumeAnalysis? {

        val user = auth.currentUser
            ?: return null

        val document: DocumentSnapshot = firestore

            .collection("resumeAnalysis")

            .document(user.uid)

            .get()

            .await()

        if (!document.exists()) {

            return null

        }

        return document.toObject(
            ResumeAnalysis::class.java
        )

    }

    suspend fun getLatestATS(): Int {

        val user = auth.currentUser
            ?: return 0

        val document = firestore

            .collection("users")

            .document(user.uid)

            .get()

            .await()

        return document

            .getLong("latestATSScore")

            ?.toInt()

            ?: 0

    }

}