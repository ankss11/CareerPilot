package com.ankita.careerpilot.model

data class ResumeAnalysis(

    // Resume Info
    val resumeName: String = "",
    val resumeUrl: String = "",

    // Candidate Information
    val name: String = "",
    val email: String = "",
    val phone: String = "",
    val github: String = "",
    val linkedin: String = "",

    // Professional Summary
    val summary: String = "",

    // Skills
    val skills: List<String> = emptyList(),

    // Structured Sections
    val education: List<Education> = emptyList(),
    val experience: List<Experience> = emptyList(),
    val projects: List<Project> = emptyList(),
    val certifications: List<Certification> = emptyList(),

    // AI Analysis
    val atsScore: Int = 0,
    val strengths: List<String> = emptyList(),
    val weaknesses: List<String> = emptyList(),
    val missingSkills: List<String> = emptyList(),
    val suggestions: List<String> = emptyList(),

    // Original Resume Text
    val rawText: String = "",

    // Metadata
    val analyzedAt: Long = System.currentTimeMillis()
)