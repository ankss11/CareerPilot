package com.ankita.careerpilot.model

data class User(

    val uid: String = "",

    val fullName: String = "",

    val email: String = "",

    val phone: String = "",

    val college: String = "",

    val graduationYear: String = "",

    val branch: String = "",

    val city: String = "",

    val interestedRole: String = "",

    val profileCompleted: Boolean = false

)