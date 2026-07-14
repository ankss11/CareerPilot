package com.ankita.careerpilot.ui.resume

import android.net.Uri
import android.provider.OpenableColumns
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Description
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.ankita.careerpilot.navigation.Screen
import androidx.compose.runtime.Composable

object ResumeHolder {

    var selectedUri by mutableStateOf<Uri?>(null)

    var fileName by mutableStateOf("")
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ResumeScreen(
    navController: NavController
) {

    val context = LocalContext.current

    val launcher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.OpenDocument()
    ) { uri ->

        if (uri == null) return@rememberLauncherForActivityResult

        ResumeHolder.selectedUri = uri

        context.contentResolver.query(
            uri,
            null,
            null,
            null,
            null
        )?.use { cursor ->

            val index =
                cursor.getColumnIndex(OpenableColumns.DISPLAY_NAME)

            if (cursor.moveToFirst() && index != -1) {

                ResumeHolder.fileName =
                    cursor.getString(index)

            }

        }

        navController.navigate(Screen.ResumeAnalyzer.route)

    }

    Scaffold(

        topBar = {

            TopAppBar(

                title = {

                    Text("Resume Analyzer")

                },

                navigationIcon = {

                    IconButton(
                        onClick = {
                            navController.popBackStack()
                        }
                    ) {

                        Icon(
                            imageVector = Icons.Default.ArrowBack,
                            contentDescription = null
                        )

                    }

                }

            )

        }

    ) { paddingValues ->

        Column(

            modifier = Modifier
                .padding(paddingValues)
                .padding(20.dp)
                .fillMaxSize(),

            horizontalAlignment = Alignment.CenterHorizontally,

            verticalArrangement = Arrangement.Center

        ) {

            Card(

                modifier = Modifier.fillMaxWidth(),

                elevation = CardDefaults.cardElevation(6.dp)

            ) {

                Column(

                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(24.dp),

                    horizontalAlignment = Alignment.CenterHorizontally

                ) {

                    Icon(

                        imageVector = Icons.Default.Description,

                        contentDescription = null,

                        modifier = Modifier.size(90.dp)

                    )

                    Spacer(modifier = Modifier.height(16.dp))

                    Text(

                        text = "Upload Resume",

                        style = MaterialTheme.typography.headlineSmall

                    )

                    Spacer(modifier = Modifier.height(8.dp))

                    Text(

                        text = "Select a PDF resume to get AI-powered ATS analysis."

                    )

                    Spacer(modifier = Modifier.height(24.dp))

                    if (ResumeHolder.fileName.isNotBlank()) {

                        Text(

                            text = ResumeHolder.fileName,

                            style = MaterialTheme.typography.bodyMedium

                        )

                        Spacer(modifier = Modifier.height(16.dp))

                    }

                    Button(

                        modifier = Modifier.fillMaxWidth(),

                        onClick = {

                            launcher.launch(
                                arrayOf("application/pdf")
                            )

                        }

                    ) {

                        Text("SELECT PDF")

                    }

                }

            }

        }

    }

}