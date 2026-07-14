package com.ankita.careerpilot.model

data class Education(

    val degree: String = "",

    val college: String = "",

    val cgpa: String = "",

    val duration: String = ""

)

data class Experience(

    val company: String = "",

    val role: String = "",

    val duration: String = "",

    val description: String = ""

)

data class Project(

    val title: String = "",

    val technologies: List<String> = emptyList(),

    val description: String = ""

)

data class Certification(

    val name: String = "",

    val issuer: String = "",

    val year: String = ""

)