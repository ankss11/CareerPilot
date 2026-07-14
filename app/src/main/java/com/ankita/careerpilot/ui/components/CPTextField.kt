package com.ankita.careerpilot.ui.components

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.ankita.careerpilot.ui.theme.ErrorRed
import com.ankita.careerpilot.ui.theme.PrimaryBlue
import com.ankita.careerpilot.ui.theme.TextGray

@Composable
fun CPTextField(

    value: String,

    onValueChange: (String) -> Unit,

    label: String,

    leadingIcon: ImageVector,

    keyboardType: KeyboardType = KeyboardType.Text,

    imeAction: ImeAction = ImeAction.Next,

    isError: Boolean = false,

    errorMessage: String = "",

    onImeAction: () -> Unit = {}

) {

    Column {

        OutlinedTextField(

            value = value,

            onValueChange = onValueChange,

            modifier = Modifier.fillMaxWidth(),

            label = {
                Text(label)
            },

            leadingIcon = {
                Icon(
                    imageVector = leadingIcon,
                    contentDescription = label
                )
            },

            keyboardOptions = KeyboardOptions(
                keyboardType = keyboardType,
                imeAction = imeAction
            ),

            keyboardActions = KeyboardActions(
                onNext = {
                    onImeAction()
                },
                onDone = {
                    onImeAction()
                }
            ),

            singleLine = true,

            isError = isError,

            shape = RoundedCornerShape(18.dp),

            colors = OutlinedTextFieldDefaults.colors(

                focusedBorderColor = PrimaryBlue,

                unfocusedBorderColor = TextGray.copy(alpha = 0.4f),

                errorBorderColor = ErrorRed,

                focusedLabelColor = PrimaryBlue,

                cursorColor = PrimaryBlue

            )

        )

        if (isError) {

            Text(
                text = errorMessage,
                color = ErrorRed,
                style = MaterialTheme.typography.bodySmall
            )

        }

    }

}