package com.ankita.careerpilot.model

data class Job(
    val jobId: String = "",
    val companyName: String = "",
    val role: String = "",
    val jobLink: String = "",
    val location: String = "",
    val salary: String = "",
    val notes: String = "",
    val applicationDate: Long = System.currentTimeMillis(),
    val deadline: Long? = null,
    val status: JobStatus = JobStatus.SAVED,
    val createdAt: Long = System.currentTimeMillis(),
    val updatedAt: Long = System.currentTimeMillis()
)