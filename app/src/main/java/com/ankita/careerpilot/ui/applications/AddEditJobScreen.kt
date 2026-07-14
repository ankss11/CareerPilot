package com.ankita.careerpilot.ui.applications

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Apartment
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.AttachMoney
import androidx.compose.material.icons.filled.Description
import androidx.compose.material.icons.filled.Link
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Work
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.ankita.careerpilot.model.Job
import com.ankita.careerpilot.model.JobStatus
import com.ankita.careerpilot.ui.components.CPTextField
import com.ankita.careerpilot.viewmodel.JobViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddEditJobScreen(

    job: Job? = null,

    onBack: () -> Unit,

    onSaved: () -> Unit,

    viewModel: JobViewModel = viewModel()

) {

    val isEditMode = job != null

    var companyName by remember {

        mutableStateOf(job?.companyName ?: "")

    }

    var role by remember {

        mutableStateOf(job?.role ?: "")

    }

    var jobLink by remember {

        mutableStateOf(job?.jobLink ?: "")

    }

    var location by remember {

        mutableStateOf(job?.location ?: "")

    }

    var salary by remember {

        mutableStateOf(job?.salary ?: "")

    }

    var notes by remember {

        mutableStateOf(job?.notes ?: "")

    }

    var applicationDate by remember {

        mutableStateOf(
            job?.applicationDate ?: System.currentTimeMillis()
        )

    }

    var deadline by remember {

        mutableStateOf(job?.deadline)

    }

    var status by remember {

        mutableStateOf(
            job?.status ?: JobStatus.SAVED
        )

    }

    Scaffold(

        topBar = {

            CenterAlignedTopAppBar(

                title = {

                    Text(

                        if (isEditMode)
                            "Edit Job"
                        else
                            "Add Job"

                    )

                },

                navigationIcon = {

                    IconButton(

                        onClick = onBack

                    ) {

                        Icon(

                            imageVector = Icons.Default.ArrowBack,

                            contentDescription = null

                        )

                    }

                }

            )

        }

    ) { padding ->

        Column(

            modifier = Modifier

                .fillMaxSize()

                .padding(padding)

                .padding(horizontal = 16.dp)

                .verticalScroll(
                    rememberScrollState()
                ),

            verticalArrangement = Arrangement.spacedBy(16.dp)

        ) {

            Text(

                text = "Job Information",

                style = MaterialTheme.typography.titleLarge

            )

// PART 2 STARTS HERE
            CPTextField(
                value = companyName,
                onValueChange = {
                    companyName = it
                },
                label = "Company Name",
                leadingIcon = Icons.Default.Apartment
            )

            CPTextField(
                value = role,
                onValueChange = {
                    role = it
                },
                label = "Role",
                leadingIcon = Icons.Default.Work
            )

            CPTextField(
                value = jobLink,
                onValueChange = {
                    jobLink = it
                },
                label = "Job Link",
                leadingIcon = Icons.Default.Link
            )

            CPTextField(
                value = location,
                onValueChange = {
                    location = it
                },
                label = "Location",
                leadingIcon = Icons.Default.LocationOn
            )

            CPTextField(
                value = salary,
                onValueChange = {
                    salary = it
                },
                label = "Salary (Optional)",
                leadingIcon = Icons.Default.AttachMoney
            )

            CPTextField(
                value = notes,
                onValueChange = {
                    notes = it
                },
                label = "Notes",
                leadingIcon = Icons.Default.Description
            )

            Text(
                text = "Application Status",
                style = MaterialTheme.typography.titleMedium
            )

            JobStatusDropdown(
                selectedStatus = status,
                onStatusSelected = {
                    status = it
                }
            )

            Text(
                text = "Application Date",
                style = MaterialTheme.typography.titleMedium
            )

            DateSelector(
                title = "Application Date",
                selectedDate = applicationDate,
                onDateSelected = {
                    applicationDate = it
                }
            )

            Text(
                text = "Application Deadline",
                style = MaterialTheme.typography.titleMedium
            )

            DateSelector(
                title = "Deadline",
                selectedDate = deadline,
                onDateSelected = {
                    deadline = it
                }
            )

// PART 3 STARTS HERE
            androidx.compose.material3.Button(

                onClick = {

                    if (
                        companyName.isBlank() ||
                        role.isBlank()
                    ) {
                        return@Button
                    }

                    val jobData = Job(

                        jobId = job?.jobId ?: "",

                        companyName = companyName.trim(),

                        role = role.trim(),

                        jobLink = jobLink.trim(),

                        location = location.trim(),

                        salary = salary.trim(),

                        notes = notes.trim(),

                        applicationDate = applicationDate,

                        deadline = deadline,

                        status = status,

                        createdAt = job?.createdAt
                            ?: System.currentTimeMillis(),

                        updatedAt = System.currentTimeMillis()

                    )

                    if (isEditMode) {

                        viewModel.updateJob(jobData)

                    } else {

                        viewModel.addJob(jobData)

                    }

                    onSaved()

                },

                modifier = Modifier.fillMaxWidth()

            ) {

                Text(

                    text = if (isEditMode)
                        "Update Job"
                    else
                        "Save Job"

                )

            }

        }

    }

}