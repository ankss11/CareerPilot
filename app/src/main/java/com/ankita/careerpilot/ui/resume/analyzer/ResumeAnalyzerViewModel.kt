package com.ankita.careerpilot.ui.resume.analyzer

import android.content.Context
import android.net.Uri
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.ankita.careerpilot.model.ResumeAnalysis
import com.ankita.careerpilot.repository.ResumeRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class ResumeAnalyzerViewModel : ViewModel() {

    private val repository = ResumeRepository()

    var isLoading by mutableStateOf(false)
        private set

    var analysisCompleted by mutableStateOf(false)
        private set

    var resumeAnalysis by mutableStateOf(ResumeAnalysis())
        private set

    var selectedResumeUri by mutableStateOf<Uri?>(null)
        private set

    var errorMessage by mutableStateOf<String?>(null)
        private set

    fun setSelectedResume(uri: Uri?) {
        selectedResumeUri = uri
    }

    fun clearAnalysis() {

        isLoading = false

        analysisCompleted = false

        resumeAnalysis = ResumeAnalysis()

        selectedResumeUri = null

        errorMessage = null

    }

    fun analyzeResume(
        context: Context,
        uri: Uri
    ) {

        if (isLoading) return

        selectedResumeUri = uri

        viewModelScope.launch {

            isLoading = true

            analysisCompleted = false

            errorMessage = null

            val result = withContext(Dispatchers.IO) {

                repository.analyzeResume(

                    context = context,

                    uri = uri

                )

            }

            result.fold(

                onSuccess = { analysis ->

                    resumeAnalysis = analysis

                    analysisCompleted = true

                    errorMessage = null

                },

                onFailure = { exception ->

                    analysisCompleted = false

                    errorMessage = exception.message
                        ?: "Failed to analyze resume."

                }

            )

            isLoading = false

        }

    }

    fun resetError() {

        errorMessage = null

    }

    fun hasAnalysis(): Boolean {

        return analysisCompleted

    }

}