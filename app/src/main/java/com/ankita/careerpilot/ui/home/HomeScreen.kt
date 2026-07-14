package com.ankita.careerpilot.ui.home

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Description
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Psychology
import androidx.compose.material.icons.filled.School
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.Work
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.ankita.careerpilot.firebase.FirebaseAuthManager
import androidx.navigation.NavController
import com.ankita.careerpilot.navigation.Screen

data class HomeFeature(
    val title: String,
    val icon: androidx.compose.ui.graphics.vector.ImageVector,
    val color: Color
)

@Composable
fun HomeScreen(
    navController: NavController
) {

    val firebaseAuthManager = remember {
        FirebaseAuthManager()
    }

    var userName by remember {
        mutableStateOf("User")
    }

    LaunchedEffect(Unit) {

        firebaseAuthManager.getCurrentUser(

            onSuccess = {

                userName = it.fullName

            },

            onFailure = {

                // Keep default name if fetching fails

            }

        )

    }

    val features = listOf(
        HomeFeature("Resume Analyzer", Icons.Default.Psychology, Color(0xFF2563EB)),
        HomeFeature("Job Tracker", Icons.Default.Work, Color(0xFF10B981)),
        HomeFeature("Interview Prep", Icons.Default.Description, Color(0xFFF97316)),
        HomeFeature("Roadmaps", Icons.Default.School, Color(0xFF7C3AED)),
        HomeFeature("Profile", Icons.Default.Person, Color(0xFFEC4899)),
        HomeFeature("Settings", Icons.Default.Settings, Color.Gray)
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF8FAFC))
            .padding(20.dp)
    ) {

        Spacer(modifier = Modifier.height(30.dp))

        Text(
            text = "👋 Hi $userName",
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.onBackground
        )

        Spacer(modifier = Modifier.height(6.dp))

        Text(
            text = "Ready to build your dream career?",
            color = Color.Gray
        )

        Spacer(modifier = Modifier.height(24.dp))

        DashboardCard()

        Spacer(modifier = Modifier.height(24.dp))

        LazyVerticalGrid(
            columns = GridCells.Fixed(2),
            horizontalArrangement = Arrangement.spacedBy(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp),
            modifier = Modifier.fillMaxHeight()
        ) {

            items(features) { feature ->

                FeatureCard(
                    title = feature.title,
                    icon = feature.icon,
                    color = feature.color
                ) {

                    when (feature.title) {

                        "Resume Analyzer" -> {

                            navController.navigate(Screen.Resume.route)

                        }

                        "Job Tracker" -> {
                            // TODO
                        }

                        "Interview Prep" -> {
                            // TODO
                        }

                        "Roadmaps" -> {
                            // TODO
                        }

                        "Profile" -> {
                            // TODO
                        }

                        "Settings" -> {
                            // TODO
                        }

                    }

                }

            }

        }

    }

}