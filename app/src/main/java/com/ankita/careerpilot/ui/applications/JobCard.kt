package com.ankita.careerpilot.ui.applications

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Business
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Work
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.ankita.careerpilot.model.Job

@Composable
fun JobCard(

    job: Job,

    onClick: () -> Unit

) {

    Card(

        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() },

        elevation = CardDefaults.cardElevation(
            defaultElevation = 4.dp
        )

    ) {

        Column(

            modifier = Modifier.padding(16.dp)

        ) {

            Row(

                verticalAlignment = Alignment.CenterVertically

            ) {

                Icon(

                    imageVector = Icons.Default.Business,

                    contentDescription = null

                )

                Spacer(modifier = Modifier.width(8.dp))

                Text(

                    text = job.companyName,

                    style = MaterialTheme.typography.titleMedium,

                    fontWeight = FontWeight.Bold,

                    maxLines = 1,

                    overflow = TextOverflow.Ellipsis

                )

            }

            Spacer(modifier = Modifier.height(10.dp))

            Row(

                verticalAlignment = Alignment.CenterVertically

            ) {

                Icon(

                    imageVector = Icons.Default.Work,

                    contentDescription = null

                )

                Spacer(modifier = Modifier.width(8.dp))

                Text(

                    text = job.role,

                    style = MaterialTheme.typography.bodyLarge

                )

            }

            Spacer(modifier = Modifier.height(8.dp))

            Row(

                verticalAlignment = Alignment.CenterVertically

            ) {

                Icon(

                    imageVector = Icons.Default.LocationOn,

                    contentDescription = null

                )

                Spacer(modifier = Modifier.width(8.dp))

                Text(

                    text = job.location,

                    style = MaterialTheme.typography.bodyMedium

                )

            }

            Spacer(modifier = Modifier.height(12.dp))

            JobStatusChip(

                status = job.status

            )

        }

    }

}