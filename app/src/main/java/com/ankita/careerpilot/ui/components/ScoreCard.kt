package com.ankita.careerpilot.ui.components

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Verified
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

@Composable
fun ScoreCard(
    score: Int,
    modifier: Modifier = Modifier
) {

    val animatedProgress = remember {
        Animatable(0f)
    }

    LaunchedEffect(score) {

        animatedProgress.animateTo(

            targetValue = score / 100f,

            animationSpec = tween(
                durationMillis = 1500,
                easing = FastOutSlowInEasing
            )

        )

    }

    val progressColor = when {

        score >= 80 -> Color(0xFF22C55E)

        score >= 60 -> Color(0xFFF59E0B)

        else -> Color(0xFFEF4444)

    }

    val title = when {

        score >= 80 -> "Excellent Resume"

        score >= 60 -> "Good Resume"

        else -> "Needs Improvement"

    }

    Card(

        modifier = modifier.fillMaxWidth(),

        shape = RoundedCornerShape(24.dp),

        elevation = CardDefaults.cardElevation(8.dp)

    ) {

        Column(

            modifier = Modifier
                .fillMaxWidth()
                .padding(24.dp),

            horizontalAlignment = Alignment.CenterHorizontally

        ) {

            Text(

                text = "ATS SCORE",

                style = MaterialTheme.typography.titleMedium,

                fontWeight = FontWeight.Bold

            )

            Spacer(modifier = Modifier.height(24.dp))

            Box(

                contentAlignment = Alignment.Center,

                modifier = Modifier.size(180.dp)

            ) {

                Canvas(
                    modifier = Modifier.fillMaxSize()
                ) {

                    drawArc(

                        color = Color.LightGray.copy(alpha = 0.3f),

                        startAngle = -90f,

                        sweepAngle = 360f,

                        useCenter = false,

                        style = Stroke(
                            width = 18f,
                            cap = StrokeCap.Round
                        )

                    )

                    drawArc(

                        color = progressColor,

                        startAngle = -90f,

                        sweepAngle = 360 * animatedProgress.value,

                        useCenter = false,

                        style = Stroke(
                            width = 18f,
                            cap = StrokeCap.Round
                        )

                    )

                }

                Column(

                    horizontalAlignment = Alignment.CenterHorizontally

                ) {

                    Text(

                        text = "$score",

                        style = MaterialTheme.typography.displayMedium,

                        fontWeight = FontWeight.Bold,

                        color = progressColor

                    )

                    Text(

                        text = "/100",

                        style = MaterialTheme.typography.bodyMedium

                    )

                }

            }

            Spacer(modifier = Modifier.height(20.dp))

            Row(

                verticalAlignment = Alignment.CenterVertically

            ) {

                Icon(

                    imageVector = Icons.Default.Verified,

                    contentDescription = null,

                    tint = progressColor

                )

                Spacer(modifier = Modifier.width(8.dp))

                Text(

                    text = title,

                    color = progressColor,

                    fontWeight = FontWeight.Bold,

                    style = MaterialTheme.typography.titleMedium

                )

            }

        }

    }

}