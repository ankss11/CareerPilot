package com.ankita.careerpilot.navigation

sealed class Screen(val route: String) {

    object Splash : Screen("splash")

    object Login : Screen("login")

    object Signup : Screen("signup")
    object CompleteProfile : Screen("complete_profile")

    object Home : Screen("home")

    object Resume : Screen("resume")
    object ResumeAnalyzer : Screen("resume_analyzer")
}