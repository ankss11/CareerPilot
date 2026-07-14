package com.ankita.careerpilot.model

data class ResumeData(

    val name: String = "",

    val email: String = "",

    val phone: String = "",

    val github: String = "",

    val linkedin: String = "",

    val summary: String = "",

    val skills: List<String> = emptyList(),

    val education: List<Education> = emptyList(),

    val experience: List<Experience> = emptyList(),

    val projects: List<Project> = emptyList(),

    val certifications: List<Certification> = emptyList(),

    val atsScore: Int = 0,

    val suggestions: List<String> = emptyList(),

    val rawText: String = "",

    val resumeName: String = "",

    val resumeUrl: String = "",

    val analyzedAt: Long = 0

)