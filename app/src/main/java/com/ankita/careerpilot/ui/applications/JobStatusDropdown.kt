package com.ankita.careerpilot.ui.applications

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowDropDown
import androidx.compose.material.icons.filled.WorkHistory
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.TextFieldValue
import com.ankita.careerpilot.model.JobStatus

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun JobStatusDropdown(

    selectedStatus: JobStatus,

    onStatusSelected: (JobStatus) -> Unit

) {

    var expanded by remember {

        mutableStateOf(false)

    }

    ExposedDropdownMenuBox(

        expanded = expanded,

        onExpandedChange = {

            expanded = !expanded

        }

    ) {

        OutlinedTextField(

            value = selectedStatus.displayName,

            onValueChange = {},

            modifier = Modifier
                .fillMaxWidth()
                .menuAnchor(),

            readOnly = true,

            label = {

                Text("Application Status")

            },

            leadingIcon = {

                androidx.compose.material3.Icon(

                    imageVector = Icons.Default.WorkHistory,

                    contentDescription = null

                )

            },

            trailingIcon = {

                ExposedDropdownMenuDefaults.TrailingIcon(

                    expanded = expanded

                )

            }

        )

        ExposedDropdownMenu(

            expanded = expanded,

            onDismissRequest = {

                expanded = false

            }

        ) {

            JobStatus.entries.forEach { status ->

                DropdownMenuItem(

                    text = {

                        Text(status.displayName)

                    },

                    onClick = {

                        onStatusSelected(status)

                        expanded = false

                    }

                )

            }

        }

    }

}