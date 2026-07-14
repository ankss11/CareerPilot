package com.ankita.careerpilot.ui.splash

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.scaleIn
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.ankita.careerpilot.ui.theme.PrimaryBlue
import kotlinx.coroutines.delay
import androidx.navigation.NavController
import com.ankita.careerpilot.navigation.Screen
import androidx.compose.foundation.Image
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.layout.ContentScale
import com.ankita.careerpilot.R

@Composable
fun SplashScreen(
    navController: NavController
) {
    var isVisible by remember {
        mutableStateOf(false)
    }

    LaunchedEffect(Unit) {

        delay(500)

        isVisible = true

        delay(2000)

        navController.navigate(Screen.Login.route) {

            popUpTo(Screen.Splash.route) {
                inclusive = true
            }

        }
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background),
        contentAlignment = Alignment.Center
    ) {

        AnimatedVisibility(
            visible = isVisible,
            enter = fadeIn(
                animationSpec = tween(1000)
            ) + scaleIn(
                initialScale = 0.8f,
                animationSpec = tween(1000)
            )
        ) {

            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {

                Image(
                    painter = painterResource(id = R.drawable.careerpilot_logo),
                    contentDescription = "CareerPilot Logo",
                    modifier = Modifier
                        .size(180.dp)
                        .shadow(10.dp, RoundedCornerShape(24.dp)),
                    contentScale = ContentScale.Fit
                )
                Spacer(modifier = Modifier.height(28.dp))

                Text(
                    text = "CareerPilot",
                    style = MaterialTheme.typography.headlineLarge,
                    fontWeight = FontWeight.ExtraBold,
                    color = MaterialTheme.colorScheme.onBackground
                )

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = "Your AI Career Companion",
                    style = MaterialTheme.typography.bodyLarge,
                    color = Color.Gray
                )

                Spacer(modifier = Modifier.height(40.dp))

                CircularProgressIndicator(
                    color = PrimaryBlue,
                    strokeWidth = 3.dp,
                    modifier = Modifier.size(34.dp)
                )

                Spacer(modifier = Modifier.height(12.dp))

                Text(
                    text = "Preparing your career journey...",
                    style = MaterialTheme.typography.bodySmall,
                    color = Color.Gray
                )
            }

        }

    }
}