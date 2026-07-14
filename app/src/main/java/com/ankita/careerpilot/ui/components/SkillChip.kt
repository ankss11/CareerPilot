package com.ankita.careerpilot.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.AssistChip
import androidx.compose.material3.AssistChipDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

@Composable
fun SkillChip(
    skill: String,
    modifier: Modifier = Modifier
) {

    AssistChip(
        onClick = { },

        label = {
            Text(
                text = skill,
                style = MaterialTheme.typography.bodyMedium
            )
        },

        shape = RoundedCornerShape(50.dp),

        colors = AssistChipDefaults.assistChipColors(
            containerColor = Color(0xFFE8F1FF),
            labelColor = Color(0xFF1565C0)
        ),

        modifier = modifier.padding(4.dp)
    )
}