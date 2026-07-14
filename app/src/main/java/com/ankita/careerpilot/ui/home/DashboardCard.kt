package com.ankita.careerpilot.ui.home

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore

@Composable
fun DashboardCard() {

    val firestore = remember {
        FirebaseFirestore.getInstance()
    }

    val user = remember {
        FirebaseAuth.getInstance().currentUser
    }

    var atsScore by remember {
        mutableIntStateOf(0)
    }

    var resumeUploaded by remember {
        mutableStateOf(false)
    }

    LaunchedEffect(Unit) {

        if (user == null) return@LaunchedEffect

        firestore
            .collection("resumeAnalysis")
            .document(user.uid)
            .get()
            .addOnSuccessListener { document ->

                if (document.exists()) {

                    resumeUploaded = true

                    atsScore =
                        document.getLong("atsScore")
                            ?.toInt()
                            ?: 0

                }

            }

    }

    Card(

        modifier = Modifier.fillMaxWidth(),

        shape = RoundedCornerShape(22.dp),

        elevation = CardDefaults.cardElevation(8.dp)

    ) {

        Column(

            modifier = Modifier
                .background(Color(0xFF2563EB))
                .padding(20.dp)

        ) {

            Text(

                text = "Resume Score",

                color = Color.White,

                style = MaterialTheme.typography.titleMedium

            )

            Spacer(modifier = Modifier.height(12.dp))

            Text(

                text = if (resumeUploaded)
                    "$atsScore%"
                else
                    "--",

                style = MaterialTheme.typography.displaySmall,

                fontWeight = FontWeight.Bold,

                color = Color.White

            )

            Spacer(modifier = Modifier.height(12.dp))

            LinearProgressIndicator(

                progress = {

                    atsScore / 100f

                },

                modifier = Modifier.fillMaxWidth()

            )

            Spacer(modifier = Modifier.height(12.dp))

            Text(

                text = if (resumeUploaded)

                    "Your resume has been analyzed."

                else

                    "Upload your resume to begin analysis.",

                color = Color.White

            )

        }

    }

}