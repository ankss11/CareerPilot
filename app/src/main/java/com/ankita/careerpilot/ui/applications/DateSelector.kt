package com.ankita.careerpilot.ui.applications

import android.app.DatePickerDialog
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Date
import java.util.Locale

@Composable
fun DateSelector(

    title: String,

    selectedDate: Long?,

    onDateSelected: (Long) -> Unit

) {

    val context = LocalContext.current

    val calendar = remember {

        Calendar.getInstance()

    }

    val formatter = remember {

        SimpleDateFormat(
            "dd MMM yyyy",
            Locale.getDefault()
        )

    }

    val datePickerDialog = remember {

        DatePickerDialog(

            context,

            { _, year, month, dayOfMonth ->

                calendar.set(

                    year,

                    month,

                    dayOfMonth

                )

                onDateSelected(

                    calendar.timeInMillis

                )

            },

            calendar.get(Calendar.YEAR),

            calendar.get(Calendar.MONTH),

            calendar.get(Calendar.DAY_OF_MONTH)

        )

    }

    OutlinedTextField(

        value = selectedDate?.let {

            formatter.format(
                Date(it)
            )

        } ?: "",

        onValueChange = {},

        modifier = Modifier

            .fillMaxWidth()

            .clickable {

                datePickerDialog.show()

            },

        readOnly = true,

        label = {

            Text(title)

        },

        leadingIcon = {

            Icon(

                imageVector = Icons.Default.DateRange,

                contentDescription = null

            )

        }

    )

}