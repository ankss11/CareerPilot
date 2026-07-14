package com.ankita.careerpilot.ui.resume.analyzer

import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Description
import androidx.compose.material.icons.filled.UploadFile
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel

import com.ankita.careerpilot.model.ResumeAnalysis
import com.ankita.careerpilot.ui.components.ExpandableSection
import com.ankita.careerpilot.ui.components.GlassCard
import com.ankita.careerpilot.ui.components.LoadingButton
import com.ankita.careerpilot.ui.components.ScoreCard
import com.ankita.careerpilot.ui.components.SkillChip
import com.ankita.careerpilot.ui.components.SuggestionCard
import com.ankita.careerpilot.ui.resume.analyzer.EducationSection
import com.ankita.careerpilot.ui.resume.analyzer.ExperienceSection
import com.ankita.careerpilot.ui.resume.analyzer.ProjectsSection
import com.ankita.careerpilot.ui.resume.analyzer.CertificationSection


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ResumeAnalyzerScreen(
    viewModel: ResumeAnalyzerViewModel = viewModel()
) {

    val context = LocalContext.current

    val snackbarHostState = remember {
        SnackbarHostState()
    }

    var selectedUri by remember {
        mutableStateOf<Uri?>(null)
    }

    val launcher =
        rememberLauncherForActivityResult(
            contract = ActivityResultContracts.OpenDocument()
        ) { uri ->

            uri?.let {

                selectedUri = it
                viewModel.setSelectedResume(it)

            }

        }

    LaunchedEffect(viewModel.errorMessage) {

        viewModel.errorMessage?.let {

            snackbarHostState.showSnackbar(it)

        }

    }

    Scaffold(

        snackbarHost = {
            SnackbarHost(snackbarHostState)
        },

        topBar = {

            TopAppBar(

                title = {

                    Text("Resume Analyzer")

                }

            )

        }

    ) { padding ->

        Column(

            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp)
                .verticalScroll(rememberScrollState()),

            verticalArrangement = Arrangement.spacedBy(18.dp)

        ) {

            GlassCard {

                Text(

                    text = "AI Powered Resume Analysis",

                    style = MaterialTheme.typography.headlineSmall,

                    fontWeight = FontWeight.Bold

                )

                Spacer(Modifier.height(10.dp))

                Text(

                    "Upload your resume in PDF format. CareerPilot will analyze your resume using AI and generate ATS score, suggestions and improvements."

                )

            }

            OutlinedButton(

                modifier = Modifier.fillMaxWidth(),

                onClick = {

                    launcher.launch(

                        arrayOf("application/pdf")

                    )

                }

            ) {

                Icon(

                    Icons.Default.UploadFile,

                    contentDescription = null

                )

                Spacer(Modifier.height(4.dp))

                Text("Select Resume")

            }

            if (selectedUri != null) {

                Card(

                    modifier = Modifier.fillMaxWidth(),

                    elevation = CardDefaults.cardElevation(5.dp)

                ) {

                    Column(

                        modifier = Modifier.padding(16.dp)

                    ) {

                        Icon(

                            Icons.Default.Description,

                            contentDescription = null

                        )

                        Spacer(Modifier.height(8.dp))

                        Text(

                            "Resume Selected",

                            fontWeight = FontWeight.Bold

                        )

                        Spacer(Modifier.height(4.dp))

                        Text(

                            selectedUri.toString(),

                            style = MaterialTheme.typography.bodySmall

                        )

                    }

                }

            }

            LoadingButton(

                text = "Analyze Resume",

                loading = viewModel.isLoading,

                loadingText = "Analyzing Resume..."

            ) {

                selectedUri?.let {

                    viewModel.analyzeResume(

                        context,
                        it

                    )

                }

            }

            if (viewModel.analysisCompleted) {

                HorizontalDivider()

                Spacer(Modifier.height(12.dp))

                ScoreCard(

                    score = viewModel.resumeAnalysis.atsScore

                )

                Spacer(Modifier.height(12.dp))

                ResumeAnalysisContent(

                    analysis = viewModel.resumeAnalysis

                )

            }

        }

    }
}
@Composable
private fun ResumeAnalysisContent(
    analysis: ResumeAnalysis
) {

    Column(
        verticalArrangement = Arrangement.spacedBy(18.dp)
    ) {

        // Candidate Information
        GlassCard {

            Text(
                text = "Candidate Information",
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold
            )

            Spacer(Modifier.height(16.dp))

            DetailRow("Name", analysis.name)
            DetailRow("Email", analysis.email)
            DetailRow("Phone", analysis.phone)
            DetailRow("GitHub", analysis.github)
            DetailRow("LinkedIn", analysis.linkedin)

        }

        // Summary
        if (analysis.summary.isNotBlank()) {

            GlassCard {

                Text(
                    text = "Professional Summary",
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold
                )

                Spacer(Modifier.height(12.dp))

                Text(
                    text = analysis.summary,
                    style = MaterialTheme.typography.bodyMedium
                )

            }

        }

        // Skills
        if (analysis.skills.isNotEmpty()) {

            GlassCard {

                Text(
                    text = "Technical Skills",
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold
                )

                Spacer(Modifier.height(12.dp))

                Column {

                    analysis.skills.forEach { skill ->

                        SkillChip(skill = skill)

                        Spacer(
                            modifier = Modifier.height(6.dp)
                        )

                    }

                }

            }

        }
        EducationSection(
            analysis.education
        )

        ExperienceSection(
            analysis.experience
        )

        ProjectsSection(
            analysis.projects
        )

        CertificationSection(
            analysis.certifications
        )

        // Missing Skills
        if (analysis.missingSkills.isNotEmpty()) {

            GlassCard {

                Text(
                    text = "Missing Skills",
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold
                )

                Spacer(Modifier.height(12.dp))

                Column {

                    analysis.missingSkills.forEach { skill ->

                        SkillChip(skill = skill)

                        Spacer(
                            modifier = Modifier.height(6.dp)
                        )

                    }

                }

            }

        }

        // Strengths
        if (analysis.strengths.isNotEmpty()) {

            ExpandableSection(
                title = "Strengths",
                items = analysis.strengths
            )

        }

        // Weaknesses
        if (analysis.weaknesses.isNotEmpty()) {

            ExpandableSection(
                title = "Weaknesses",
                items = analysis.weaknesses
            )

        }

        // Suggestions
        SuggestionCard(
            suggestions = analysis.suggestions
        )

        Spacer(
            modifier = Modifier.height(20.dp)
        )

    }
}
@Composable
private fun DetailRow(
    title: String,
    value: String
) {

    if (value.isBlank()) return

    Column {

        Text(
            text = title,
            style = MaterialTheme.typography.labelLarge,
            fontWeight = FontWeight.SemiBold
        )

        Spacer(
            modifier = Modifier.height(4.dp)
        )

        Text(
            text = value,
            style = MaterialTheme.typography.bodyMedium
        )

        Spacer(
            modifier = Modifier.height(14.dp)
        )

    }
}


