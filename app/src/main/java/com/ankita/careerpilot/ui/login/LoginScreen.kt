package com.ankita.careerpilot.ui.login

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Email
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.ankita.careerpilot.ui.components.CPLogo
import com.ankita.careerpilot.ui.components.CPPasswordField
import com.ankita.careerpilot.ui.components.CPTextField
import com.ankita.careerpilot.ui.components.GlassCard
import com.ankita.careerpilot.ui.components.LoadingButton
import com.ankita.careerpilot.ui.theme.PrimaryBlue
import kotlinx.coroutines.delay
import android.widget.Toast
import androidx.compose.ui.platform.LocalContext
import com.ankita.careerpilot.firebase.FirebaseAuthManager
import com.ankita.careerpilot.navigation.Screen

@Composable
fun LoginScreen(
    navController: NavController
) {

    val focusManager = LocalFocusManager.current
    val context = LocalContext.current

    val firebaseAuthManager = remember {
        FirebaseAuthManager()
    }

    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }

    var emailError by remember { mutableStateOf("") }
    var passwordError by remember { mutableStateOf("") }

    var loading by remember { mutableStateOf(false) }

    var visible by remember { mutableStateOf(false) }

    LaunchedEffect(Unit) {
        delay(250)
        visible = true
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {

        AnimatedVisibility(
            visible = visible,
            enter = fadeIn(
                animationSpec = tween(700)
            ) + slideInVertically(
                initialOffsetY = { it / 2 },
                animationSpec = tween(700)
            )
        ) {

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .verticalScroll(rememberScrollState())
                    .padding(horizontal = 24.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {

                Spacer(modifier = Modifier.height(90.dp))

                CPLogo(
                    size = 100
                )

                Spacer(modifier = Modifier.height(24.dp))

                GlassCard {

                    Text(
                        text = "Welcome Back 👋",
                        style = MaterialTheme.typography.headlineMedium,
                        fontWeight = FontWeight.Bold
                    )

                    Spacer(modifier = Modifier.height(8.dp))

                    Text(
                        text = "Sign in to continue your career journey.",
                        color = Color.Gray
                    )

                    Spacer(modifier = Modifier.height(24.dp))

                    CPTextField(
                        value = email,
                        onValueChange = {
                            email = it
                            emailError = ""
                        },
                        label = "Email Address",
                        leadingIcon = Icons.Default.Email,
                        keyboardType = KeyboardType.Email,
                        isError = emailError.isNotEmpty(),
                        errorMessage = emailError
                    )

                    Spacer(modifier = Modifier.height(18.dp))

                    CPPasswordField(
                        value = password,
                        onValueChange = {
                            password = it
                            passwordError = ""
                        },
                        isError = passwordError.isNotEmpty(),
                        errorMessage = passwordError,
                        onDone = {
                            focusManager.clearFocus()
                        }
                    )

                    Spacer(modifier = Modifier.height(10.dp))
                    Text(
                        text = "Forgot Password?",
                        modifier = Modifier
                            .align(Alignment.End)
                            .clickable {
                                // TODO: Navigate to Forgot Password
                            },
                        color = PrimaryBlue,
                        style = MaterialTheme.typography.bodyMedium,
                        fontWeight = FontWeight.Medium
                    )

                    Spacer(modifier = Modifier.height(28.dp))

                    LoadingButton(
                        text = "LOGIN",
                        loading = loading,
                        enabled = email.isNotBlank() && password.isNotBlank(),
                        loadingText = "Logging in..."
                    ) {

                        focusManager.clearFocus()

                        var valid = true

                        if (email.isBlank()) {
                            emailError = "Email cannot be empty"
                            valid = false
                        } else if (!android.util.Patterns.EMAIL_ADDRESS.matcher(email.trim()).matches()) {
                            emailError = "Enter a valid email address"
                            valid = false
                        }

                        if (password.isBlank()) {
                            passwordError = "Password cannot be empty"
                            valid = false
                        } else if (password.length < 6) {
                            passwordError = "Password must be at least 6 characters"
                            valid = false
                        }

                        if (valid) {

                            loading = true

                            firebaseAuthManager.login(

                                email = email.trim(),

                                password = password,

                                onSuccess = {

                                    firebaseAuthManager.isProfileCompleted(

                                        onResult = { completed ->

                                            loading = false

                                            if (completed) {

                                                navController.navigate(Screen.Home.route) {
                                                    popUpTo(Screen.Login.route) {
                                                        inclusive = true
                                                    }
                                                }

                                            } else {

                                                navController.navigate(Screen.CompleteProfile.route) {
                                                    popUpTo(Screen.Login.route) {
                                                        inclusive = true
                                                    }
                                                }

                                            }

                                        },

                                        onFailure = { error ->

                                            loading = false

                                            Toast.makeText(
                                                context,
                                                error,
                                                Toast.LENGTH_LONG
                                            ).show()

                                        }

                                    )

                                },

                                onFailure = { error ->

                                    loading = false

                                    Toast.makeText(
                                        context,
                                        error,
                                        Toast.LENGTH_LONG
                                    ).show()

                                }

                            )

                        }

                    }

                    Spacer(modifier = Modifier.height(26.dp))

                    Row(
                        horizontalArrangement = Arrangement.Center,
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier.fillMaxWidth()
                    ) {

                        Text(
                            text = "Don't have an account?"
                        )

                        Spacer(modifier = Modifier.width(4.dp))

                        Text(
                            text = "Create Account",
                            color = PrimaryBlue,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.clickable {

                                navController.navigate(Screen.Signup.route)

                            }
                        )

                    }

                }

                Spacer(modifier = Modifier.height(30.dp))

            }

        }

    }

}