package com.ankita.careerpilot.utils

import android.content.Context
import android.net.Uri
import com.tom_roush.pdfbox.android.PDFBoxResourceLoader
import com.tom_roush.pdfbox.pdmodel.PDDocument
import com.tom_roush.pdfbox.text.PDFTextStripper

object PdfTextExtractor {

    @Volatile
    private var initialized = false

    /**
     * Initializes PDFBox only once.
     */
    private fun initialize(context: Context) {
        if (!initialized) {
            synchronized(this) {
                if (!initialized) {
                    PDFBoxResourceLoader.init(context.applicationContext)
                    initialized = true
                }
            }
        }
    }

    /**
     * Extracts plain text from a PDF file.
     *
     * @param context Application context
     * @param uri PDF Uri selected by the user
     * @return Extracted text or empty string if extraction fails
     */
    fun extractText(
        context: Context,
        uri: Uri
    ): String {

        initialize(context)

        return runCatching {

            context.contentResolver.openInputStream(uri)?.use { inputStream ->

                PDDocument.load(inputStream).use { document ->

                    PDFTextStripper().apply {
                        sortByPosition = true
                        startPage = 1
                        endPage = document.numberOfPages
                    }.getText(document)
                        .replace("\u0000", "")
                        .replace(Regex("[ ]{2,}"), " ")
                        .replace(Regex("\\n{3,}"), "\n\n")
                        .trim()
                }

            } ?: ""

        }.getOrElse {
            it.printStackTrace()
            ""
        }
    }

    /**
     * Returns true if text could be extracted successfully.
     */
    fun hasReadableText(
        context: Context,
        uri: Uri
    ): Boolean {
        return extractText(context, uri).isNotBlank()
    }

    /**
     * Returns the number of characters extracted from the PDF.
     */
    fun getCharacterCount(
        context: Context,
        uri: Uri
    ): Int {
        return extractText(context, uri).length
    }
}