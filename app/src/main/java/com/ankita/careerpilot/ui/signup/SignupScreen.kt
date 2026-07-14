package com.ankita.careerpilot.ui.signup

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
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.ankita.careerpilot.ui.components.CPLogo
import com.ankita.careerpilot.ui.components.CPPasswordField
import com.ankita.careerpilot.ui.components.CPTextField
import com.ankita.careerpilot.ui.components.GlassCard
import com.ankita.careerpilot.ui.components.LoadingButton
import com.ankita.careerpilot.ui.components.CPCheckBox
import com.ankita.careerpilot.ui.theme.PrimaryBlue
import kotlinx.coroutines.delay
import android.widget.Toast
import androidx.compose.ui.platform.LocalContext
import com.ankita.careerpilot.firebase.FirebaseAuthManager

@Composable
fun SignupScreen(
    navController: NavController
) {

    val focusManager = LocalFocusManager.current
    val context = LocalContext.current

    var fullName by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var mobile by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var confirmPassword by remember { mutableStateOf("") }

    var fullNameError by remember { mutableStateOf("") }
    var emailError by remember { mutableStateOf("") }
    var mobileError by remember { mutableStateOf("") }
    var passwordError by remember { mutableStateOf("") }
    var confirmPasswordError by remember { mutableStateOf("") }

    var loading by remember { mutableStateOf(false) }
    var message by remember { mutableStateOf("") }
    var isError by remember { mutableStateOf(false) }

    val firebaseAuthManager = remember {
        FirebaseAuthManager()
    }
    var acceptTerms by remember { mutableStateOf(false) }

    var visible by remember {
        mutableStateOf(false)
    }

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
                    .verticalScroll(
                        rememberScrollState()
                    )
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
                        text = "Create Account 🚀",
                        style = MaterialTheme.typography.headlineMedium,
                        fontWeight = FontWeight.Bold
                    )

                    Spacer(modifier = Modifier.height(6.dp))

                    Text(
                        text = "Let's start your career journey.",
                        color = Color.Gray
                    )

                    Spacer(modifier = Modifier.height(24.dp))

                    CPTextField(
                        value = fullName,
                        onValueChange = {
                            fullName = it
                            fullNameError = ""
                        },
                        label = "Full Name",
                        leadingIcon = Icons.Default.Person,
                        isError = fullNameError.isNotEmpty(),
                        errorMessage = fullNameError
                    )

                    Spacer(modifier = Modifier.height(16.dp))

                    CPTextField(
                        value = email,
                        onValueChange = {
                            email = it
                            emailError = ""
                        },
                        label = "Email Address",
                        leadingIcon = Icons.Default.Email,
                        keyboardType = KeyboardType.Email,
                        imeAction = ImeAction.Next,
                        isError = emailError.isNotEmpty(),
                        errorMessage = emailError
                    )

                    Spacer(modifier = Modifier.height(16.dp))

                    CPTextField(
                        value = mobile,
                        onValueChange = {
                            mobile = it
                            mobileError = ""
                        },
                        label = "Mobile Number",
                        leadingIcon = Icons.Default.Phone,
                        keyboardType = KeyboardType.Phone,
                        imeAction = ImeAction.Next,
                        isError = mobileError.isNotEmpty(),
                        errorMessage = mobileError
                    )

                    Spacer(modifier = Modifier.height(16.dp))

                    CPPasswordField(
                        value = password,
                        onValueChange = {
                            password = it
                            passwordError = ""
                        },
                        label = "Password",
                        isError = passwordError.isNotEmpty(),
                        errorMessage = passwordError
                    )

                    Spacer(modifier = Modifier.height(8.dp))
                    // Password Strength

                    val strength = when {
                        password.length >= 8 &&
                                password.any { it.isUpperCase() } &&
                                password.any { it.isDigit() } -> "Strong 💪"

                        password.length >= 6 -> "Medium 🙂"

                        password.isNotEmpty() -> "Weak 😕"

                        else -> ""
                    }

                    if (strength.isNotEmpty()) {

                        Text(
                            text = "Password Strength: $strength",
                            color = when {
                                strength.startsWith("Strong") -> Color(0xFF16A34A)
                                strength.startsWith("Medium") -> Color(0xFFD97706)
                                else -> Color.Red
                            },
                            style = MaterialTheme.typography.bodyMedium
                        )

                        Spacer(modifier = Modifier.height(16.dp))
                    }

                    CPPasswordField(
                        value = confirmPassword,
                        onValueChange = {
                            confirmPassword = it
                            confirmPasswordError = ""
                        },
                        label = "Confirm Password",
                        isError = confirmPasswordError.isNotEmpty(),
                        errorMessage = confirmPasswordError
                    )

                    Spacer(modifier = Modifier.height(20.dp))

                    CPCheckBox(
                        checked = acceptTerms,
                        text = "I agree to the Terms & Privacy Policy"
                    ) {
                        acceptTerms = it
                    }

                    Spacer(modifier = Modifier.height(24.dp))

                    LoadingButton(
                        text = "CREATE ACCOUNT",
                        loading = loading,
                        loadingText = "Creating account..."
                    ) {

                        focusManager.clearFocus()

                        var valid = true

                        if (fullName.isBlank()) {

                            fullNameError = "Enter your full name"

                            valid = false

                        } else if (!fullName.matches(Regex("^[A-Za-z ]+$"))) {

                            fullNameError = "Only alphabets are allowed"

                            valid = false

                        }

                        if (email.isBlank()) {
                            emailError = "Enter email"
                            valid = false
                        } else if (!android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
                            emailError = "Invalid email"
                            valid = false
                        }

                        if (!mobile.matches(Regex("^[6-9][0-9]{9}$"))) {

                            mobileError = "Enter a valid 10-digit mobile number"

                            valid = false

                        }

                        val passwordRegex =
                            Regex("^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)(?=.*[@#\$%^&+=!]).{8,}$")

                        if (!password.matches(passwordRegex)) {

                            passwordError =
                                "Password must contain uppercase, lowercase, number & special character."

                            valid = false

                        }

                        if (confirmPassword != password) {
                            confirmPasswordError = "Passwords do not match"
                            valid = false
                        }

                        if (!acceptTerms) {

                            Toast.makeText(
                                context,
                                "Please accept the Terms & Conditions",
                                Toast.LENGTH_SHORT
                            ).show()

                            valid = false

                        }

                        if (valid) {

                            loading = true

                            firebaseAuthManager.signUp(

                                fullName = fullName.trim(),

                                email = email.trim(),

                                phone = mobile.trim(),

                                password = password,

                                onSuccess = {

                                    loading = false

                                    Toast.makeText(
                                        context,
                                        "Account created successfully.\nPlease verify your email.",
                                        Toast.LENGTH_LONG
                                    ).show()

                                    navController.navigate("login") {
                                        popUpTo("signup") {
                                            inclusive = true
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

                        }

                    }

                    Spacer(modifier = Modifier.height(20.dp))

                    Row(
                        horizontalArrangement = Arrangement.Center,
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier.fillMaxWidth()
                    ) {

                        Text("Already have an account? ")

                        Text(
                            text = "Sign In",
                            color = PrimaryBlue,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.clickable {

                                navController.popBackStack()

                            }
                        )

                    }

                }

                Spacer(modifier = Modifier.height(30.dp))

            }

        }

    }

}