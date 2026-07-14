package com.ankita.careerpilot.ui.applications

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Work
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.ankita.careerpilot.viewmodel.JobViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun JobListScreen(

    onAddJobClick: () -> Unit,

    onJobClick: (String) -> Unit,

    viewModel: JobViewModel = viewModel()

) {

    val jobs by viewModel.jobs.collectAsState()

    Scaffold(

        topBar = {

            CenterAlignedTopAppBar(

                title = {

                    Text("Job Tracker")

                }

            )

        },

        floatingActionButton = {

            FloatingActionButton(

                onClick = onAddJobClick

            ) {

                Icon(

                    imageVector = Icons.Default.Add,

                    contentDescription = "Add Job"

                )

            }

        }

    ) { padding ->

        if (jobs.isEmpty()) {

            Box(

                modifier = Modifier

                    .fillMaxSize()

                    .padding(padding),

                contentAlignment = Alignment.Center

            ) {

                Column(

                    horizontalAlignment = Alignment.CenterHorizontally

                ) {

                    Icon(

                        imageVector = Icons.Default.Work,

                        contentDescription = null,

                        tint = MaterialTheme.colorScheme.primary

                    )

                    Text(

                        text = "No jobs added yet",

                        style = MaterialTheme.typography.titleMedium

                    )

                    Text(

                        text = "Tap + to add your first application.",

                        style = MaterialTheme.typography.bodyMedium

                    )

                }

            }

        } else {

            LazyColumn(

                modifier = Modifier

                    .fillMaxSize()

                    .padding(padding),

                contentPadding = PaddingValues(16.dp),

                verticalArrangement = Arrangement.spacedBy(12.dp)

            ) {

                items(

                    items = jobs,

                    key = { it.jobId }

                ) { job ->

                    JobCard(

                        job = job,

                        onClick = {

                            onJobClick(job.jobId)

                        }

                    )

                }

            }

        }

    }

}