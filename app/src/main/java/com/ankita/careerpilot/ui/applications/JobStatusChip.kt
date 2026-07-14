package com.ankita.careerpilot.ui.applications

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.ankita.careerpilot.model.JobStatus

@Composable
fun JobStatusChip(

    status: JobStatus

) {

    val backgroundColor = when (status) {

        JobStatus.SAVED -> Color(0xFFE5E7EB)

        JobStatus.APPLIED -> Color(0xFFDBEAFE)

        JobStatus.OA -> Color(0xFFFDE68A)

        JobStatus.INTERVIEW -> Color(0xFFE9D5FF)

        JobStatus.HR_ROUND -> Color(0xFFFFEDD5)

        JobStatus.OFFER -> Color(0xFFD1FAE5)

        JobStatus.REJECTED -> Color(0xFFFECACA)

    }

    val textColor = when (status) {

        JobStatus.SAVED -> Color(0xFF374151)

        JobStatus.APPLIED -> Color(0xFF1D4ED8)

        JobStatus.OA -> Color(0xFF92400E)

        JobStatus.INTERVIEW -> Color(0xFF6D28D9)

        JobStatus.HR_ROUND -> Color(0xFFC2410C)

        JobStatus.OFFER -> Color(0xFF047857)

        JobStatus.REJECTED -> Color(0xFFB91C1C)

    }

    Text(

        text = status.displayName,

        color = textColor,

        style = MaterialTheme.typography.labelMedium,

        modifier = Modifier

            .background(

                color = backgroundColor,

                shape = RoundedCornerShape(50)

            )

            .padding(

                horizontal = 12.dp,

                vertical = 6.dp

            )

    )

}