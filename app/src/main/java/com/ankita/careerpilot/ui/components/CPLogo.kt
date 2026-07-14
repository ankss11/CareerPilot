package com.ankita.careerpilot.ui.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.ankita.careerpilot.R

@Composable
fun CPLogo(
    modifier: Modifier = Modifier,
    showTitle: Boolean = true,
    size: Int = 150
) {

    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = modifier
    ) {

        Image(
            painter = painterResource(id = R.drawable.careerpilot_logo),
            contentDescription = "CareerPilot Logo",
            modifier = Modifier.size(size.dp),
            contentScale = ContentScale.Fit
        )

        if (showTitle) {

            Spacer(modifier = Modifier.height(8.dp))



            Spacer(modifier = Modifier.height(4.dp))

            Text(
                text = "Navigate Your Career",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )

        }

    }

}