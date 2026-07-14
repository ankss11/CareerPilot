package com.ankita.careerpilot.ui.profile

import android.widget.Toast
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.ankita.careerpilot.firebase.FirebaseAuthManager
import com.ankita.careerpilot.navigation.Screen
import com.ankita.careerpilot.ui.components.LoadingButton

@Composable
fun CompleteProfileScreen(
    navController: NavController
) {

    val context = LocalContext.current
    val firebaseAuthManager = remember { FirebaseAuthManager() }

    var college by remember { mutableStateOf("") }
    var graduationYear by remember { mutableStateOf("") }
    var branch by remember { mutableStateOf("") }
    var city by remember { mutableStateOf("") }
    var interestedRole by remember { mutableStateOf("") }

    var loading by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(20.dp)
    ) {

        Spacer(modifier = Modifier.height(20.dp))

        Text(
            text = "Complete Your Profile 🎓",
            style = MaterialTheme.typography.headlineMedium
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = "Just a few more details before we continue."
        )

        Spacer(modifier = Modifier.height(24.dp))

        OutlinedTextField(
            value = college,
            onValueChange = { college = it },
            label = { Text("College") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(16.dp))

        OutlinedTextField(
            value = graduationYear,
            onValueChange = { graduationYear = it },
            label = { Text("Graduation Year") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(16.dp))

        OutlinedTextField(
            value = branch,
            onValueChange = { branch = it },
            label = { Text("Branch") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(16.dp))

        OutlinedTextField(
            value = city,
            onValueChange = { city = it },
            label = { Text("City") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(16.dp))

        OutlinedTextField(
            value = interestedRole,
            onValueChange = { interestedRole = it },
            label = { Text("Interested Role") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(32.dp))

        LoadingButton(
            text = "SAVE PROFILE",
            loading = loading
        ) {

            if (
                college.isBlank() ||
                graduationYear.isBlank() ||
                branch.isBlank() ||
                city.isBlank() ||
                interestedRole.isBlank()
            ) {

                Toast.makeText(
                    context,
                    "Please fill all fields.",
                    Toast.LENGTH_SHORT
                ).show()

                return@LoadingButton
            }

            loading = true

            firebaseAuthManager.updateProfile(

                college = college,

                graduationYear = graduationYear,

                branch = branch,

                city = city,

                interestedRole = interestedRole,

                onSuccess = {

                    loading = false

                    Toast.makeText(
                        context,
                        "Profile Updated Successfully",
                        Toast.LENGTH_SHORT
                    ).show()

                    navController.navigate(Screen.Home.route) {

                        popUpTo(Screen.CompleteProfile.route) {
                            inclusive = true
                        }

                    }

                },

                onFailure = {

                    loading = false

                    Toast.makeText(
                        context,
                        it,
                        Toast.LENGTH_LONG
                    ).show()

                }

            )

        }

    }

}