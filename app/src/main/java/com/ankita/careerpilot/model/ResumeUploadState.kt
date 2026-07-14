package com.ankita.careerpilot.model

import android.net.Uri

data class ResumeUploadState(

    val fileUri: Uri? = null,

    val fileName: String = "",

    val isUploading: Boolean = false,

    val isAnalyzing: Boolean = false,

    val uploadProgress: Float = 0f,

    val downloadUrl: String = "",

    val error: String? = null

)