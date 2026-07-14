
package com.ankita.careerpilot.repository

import com.ankita.careerpilot.model.Job
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.ListenerRegistration
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow
import kotlinx.coroutines.tasks.await
import com.google.firebase.firestore.Query
import com.google.firebase.firestore.SetOptions

class JobRepository(

    private val firestore: FirebaseFirestore = FirebaseFirestore.getInstance(),

    private val auth: FirebaseAuth = FirebaseAuth.getInstance()

) {

    private fun jobsCollection() =

        firestore
            .collection("users")
            .document(
                auth.currentUser?.uid
                    ?: throw IllegalStateException("User not logged in.")
            )
            .collection("jobs")

    suspend fun addJob(job: Job): Result<Unit> {

        return try {

            val document = jobsCollection().document()

            val currentTime = System.currentTimeMillis()

            val newJob = job.copy(

                jobId = document.id,

                createdAt = currentTime,

                updatedAt = currentTime

            )

            document
                .set(newJob)
                .await()

            Result.success(Unit)

        } catch (e: Exception) {

            Result.failure(e)

        }

    }

    fun getJobs(): Flow<List<Job>> = callbackFlow {

        val listener: ListenerRegistration =

            jobsCollection()

                .orderBy(
                    "createdAt",
                    com.google.firebase.firestore.Query.Direction.DESCENDING
                )

                .addSnapshotListener { snapshot, error ->

                    if (error != null) {

                        close(error)

                        return@addSnapshotListener

                    }

                    val jobs = snapshot
                        ?.toObjects(Job::class.java)
                        ?: emptyList()

                    trySend(jobs).isSuccess

                }

        awaitClose {

            listener.remove()

        }

    }

    suspend fun getJob(jobId: String): Result<Job?> {

        return try {

            val document = jobsCollection()

                .document(jobId)

                .get()

                .await()

            Result.success(

                document.toObject(Job::class.java)

            )

        } catch (e: Exception) {

            Result.failure(e)

        }

    }

    suspend fun updateJob(job: Job): Result<Unit> {

        return try {

            val updatedJob = job.copy(

                updatedAt = System.currentTimeMillis()

            )

            jobsCollection()

                .document(job.jobId)

                .set(
                    updatedJob,
                    com.google.firebase.firestore.SetOptions.merge()
                )

                .await()

            Result.success(Unit)

        } catch (e: Exception) {

            Result.failure(e)

        }

    }

    suspend fun deleteJob(jobId: String): Result<Unit> {

        return try {

            jobsCollection()

                .document(jobId)

                .delete()

                .await()

            Result.success(Unit)

        } catch (e: Exception) {

            Result.failure(e)

        }

    }
    suspend fun getTotalJobs(): Int {

        return try {

            jobsCollection()

                .get()

                .await()

                .size()

        } catch (e: Exception) {

            0

        }

    }

}

