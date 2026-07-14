package com.ankita.careerpilot.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.ankita.careerpilot.ui.theme.PrimaryBlue

@Composable
fun LoadingButton(

    text: String,

    loading: Boolean,

    enabled: Boolean = true,

    loadingText: String = "Please wait...",

    onClick: () -> Unit

) {

    Button(

        onClick = onClick,

        enabled = enabled && !loading,

        modifier = Modifier
            .fillMaxWidth()
            .height(56.dp),

        shape = RoundedCornerShape(16.dp),

        colors = ButtonDefaults.buttonColors(
            containerColor = PrimaryBlue
        )

    ) {

        if (loading) {

            Row(

                verticalAlignment = Alignment.CenterVertically,

                horizontalArrangement = Arrangement.Center

            ) {

                CircularProgressIndicator(

                    modifier = Modifier.size(20.dp),

                    color = Color.White,

                    strokeWidth = 2.dp

                )

                Text(

                    text = "  $loadingText",

                    color = Color.White,

                    style = MaterialTheme.typography.bodyMedium

                )

            }

        } else {

            Text(

                text = text,

                color = Color.White,

                style = MaterialTheme.typography.titleMedium

            )

        }

    }

}