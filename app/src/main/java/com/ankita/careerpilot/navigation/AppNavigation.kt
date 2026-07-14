package com.ankita.careerpilot.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.ankita.careerpilot.ui.login.LoginScreen
import com.ankita.careerpilot.ui.splash.SplashScreen
import com.ankita.careerpilot.ui.signup.SignupScreen
import com.ankita.careerpilot.ui.home.HomeScreen
import com.ankita.careerpilot.ui.profile.CompleteProfileScreen
import com.ankita.careerpilot.ui.resume.ResumeScreen
import com.ankita.careerpilot.ui.resume.analyzer.ResumeAnalyzerScreen

@Composable
fun AppNavigation() {

    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = Screen.Splash.route
    ) {

        composable(Screen.Splash.route) {
            SplashScreen(navController)
        }

        composable(Screen.Login.route) {
            LoginScreen(navController)
        }
        composable(Screen.Signup.route) {
            SignupScreen(navController)
        }
        composable(Screen.Home.route) {
            HomeScreen(navController)
        }
        composable(Screen.CompleteProfile.route) {
            CompleteProfileScreen(navController)
        }
        composable(Screen.Resume.route) {
            ResumeScreen(navController)
        }
        composable(Screen.ResumeAnalyzer.route) {
            ResumeAnalyzerScreen()
        }

    }

}