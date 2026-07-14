package com.ankita.careerpilot.ui.components

import androidx.compose.animation.Crossfade
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.dp
import com.ankita.careerpilot.ui.theme.ErrorRed
import com.ankita.careerpilot.ui.theme.PrimaryBlue
import com.ankita.careerpilot.ui.theme.TextGray

@Composable
fun CPPasswordField(

    value: String,

    onValueChange: (String) -> Unit,

    label: String = "Password",

    isError: Boolean = false,

    errorMessage: String = "",

    onDone: () -> Unit = {}

) {

    var passwordVisible by remember {
        mutableStateOf(false)
    }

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
                    Icons.Default.Lock,
                    contentDescription = null
                )
            },

            trailingIcon = {

                IconButton(
                    onClick = {
                        passwordVisible = !passwordVisible
                    }
                ) {

                    Crossfade(
                        targetState = passwordVisible,
                        label = "PasswordVisibility"
                    ) { visible ->

                        Icon(
                            imageVector =
                            if (visible)
                                Icons.Default.Visibility
                            else
                                Icons.Default.VisibilityOff,

                            contentDescription = null
                        )

                    }

                }

            },

            visualTransformation =
            if (passwordVisible)
                VisualTransformation.None
            else
                PasswordVisualTransformation(),

            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Password,
                imeAction = ImeAction.Done
            ),

            keyboardActions = KeyboardActions(
                onDone = {
                    onDone()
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