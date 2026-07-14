package com.ankita.careerpilot.ui.resume.analyzer

import android.content.Context
import android.net.Uri
import com.tom_roush.pdfbox.pdmodel.PDDocument
import com.tom_roush.pdfbox.text.PDFTextStripper
import java.util.regex.Pattern

object ResumeParser {

    // ----------------------------
    // Technical Skills Database
    // ----------------------------

    private val skillsDatabase = listOf(

        "Java","Kotlin","Android","Jetpack Compose","XML","MVVM","Room",
        "Firebase","Firestore","SQLite","Retrofit","Volley","REST API",
        "Coroutines","LiveData","Flow","Hilt","Dagger","Koin",

        "Python","C","C++","C#","Go","Rust","Swift","Dart",

        "JavaScript","TypeScript","React","React Native","Angular",
        "Vue","Node.js","Express","Next.js",

        "HTML","CSS","Bootstrap","Tailwind CSS",

        "MySQL","PostgreSQL","MongoDB","Oracle","SQL","Redis",

        "Git","GitHub","GitLab",

        "Docker","Kubernetes","AWS","Azure","GCP",

        "Linux","Unix",

        "Machine Learning","Deep Learning","TensorFlow","PyTorch",

        "Pandas","NumPy","Power BI","Tableau",

        "Data Structures","Algorithms","OOP","DBMS",
        "Operating System","Computer Networks"

    )

    // ----------------------------
    // Read PDF
    // ----------------------------

    fun extractText(
        context: Context,
        uri: Uri
    ): String {

        return try {

            context.contentResolver.openInputStream(uri)?.use { input ->

                val document = PDDocument.load(input)

                val stripper = PDFTextStripper()

                val text = stripper.getText(document)

                document.close()

                text

            } ?: ""

        } catch (e: Exception) {

            ""

        }

    }

    // ----------------------------
    // Email
    // ----------------------------

    fun extractEmail(text: String): String {

        val regex = Pattern.compile(
            "[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+"
        )

        val matcher = regex.matcher(text)

        return if (matcher.find())
            matcher.group()
        else
            ""

    }

    // ----------------------------
    // Phone
    // ----------------------------

    fun extractPhone(text: String): String {

        val regex = Pattern.compile(
            "(\\+91[- ]?)?[6-9]\\d{9}"
        )

        val matcher = regex.matcher(text)

        return if (matcher.find())
            matcher.group()
        else
            ""

    }

    // ----------------------------
    // GitHub
    // ----------------------------

    fun extractGithub(text: String): String {

        val regex = Pattern.compile(
            "(https?://)?(www\\.)?github\\.com/\\S+"
        )

        val matcher = regex.matcher(text)

        return if (matcher.find())
            matcher.group()
        else
            ""

    }

    // ----------------------------
    // LinkedIn
    // ----------------------------

    fun extractLinkedIn(text: String): String {

        val regex = Pattern.compile(
            "(https?://)?(www\\.)?linkedin\\.com/\\S+"
        )

        val matcher = regex.matcher(text)

        return if (matcher.find())
            matcher.group()
        else
            ""

    }

    // ----------------------------
    // Name
    // ----------------------------

    fun extractName(text: String): String {

        val lines = text.lines()

        for (line in lines.take(8)) {

            val value = line.trim()

            if (
                value.length in 5..35 &&
                !value.contains("@") &&
                !value.contains("github", true) &&
                !value.contains("linkedin", true) &&
                !value.contains("resume", true)
            ) {

                return value

            }

        }

        return ""

    }

    // ----------------------------
    // Summary
    // ----------------------------

    fun extractSummary(text: String): String {

        val sections = listOf(
            "summary",
            "profile",
            "objective",
            "about"
        )

        val lines = text.lines()

        var capture = false

        val builder = StringBuilder()

        for (line in lines) {

            val current = line.trim()

            if (
                sections.any {
                    current.contains(it, true)
                }
            ) {

                capture = true

                continue

            }

            if (capture) {

                if (current.isBlank())
                    break

                builder.append(current)
                    .append("\n")

            }

        }

        return builder.toString().trim()

    }

    // ----------------------------
    // Skills
    // ----------------------------

    fun extractSkills(text: String): List<String> {

        val found = mutableSetOf<String>()

        skillsDatabase.forEach {

            if (text.contains(it, true)) {

                found.add(it)

            }

        }

        return found.sorted()

    }
    // ----------------------------
    // Education
    // ----------------------------

    fun extractEducation(text: String): List<String> {

        return extractSection(

            text = text,

            keywords = listOf(

                "education",
                "academic",
                "qualification",
                "qualifications"

            ),

            stopWords = defaultStopWords()

        )

    }

    // ----------------------------
    // Experience
    // ----------------------------

    fun extractExperience(text: String): List<String> {

        return extractSection(

            text = text,

            keywords = listOf(

                "experience",
                "work experience",
                "professional experience",
                "internship",
                "employment"

            ),

            stopWords = defaultStopWords()

        )

    }

    // ----------------------------
    // Projects
    // ----------------------------

    fun extractProjects(text: String): List<String> {

        return extractSection(

            text = text,

            keywords = listOf(

                "projects",
                "academic projects",
                "personal projects"

            ),

            stopWords = defaultStopWords()

        )

    }

    // ----------------------------
    // Certifications
    // ----------------------------

    fun extractCertifications(text: String): List<String> {

        return extractSection(

            text = text,

            keywords = listOf(

                "certifications",
                "certification",
                "certificates",
                "licenses"

            ),

            stopWords = defaultStopWords()

        )

    }

    // ----------------------------
    // Generic Section Extractor
    // ----------------------------

    private fun extractSection(

        text: String,

        keywords: List<String>,

        stopWords: List<String>

    ): List<String> {

        val result = mutableListOf<String>()

        val lines = text.lines()

        var capture = false

        for (line in lines) {

            val current = line.trim()

            if (

                keywords.any {

                    current.equals(it, true)

                }

            ) {

                capture = true

                continue

            }

            if (capture) {

                if (

                    stopWords.any {

                        current.equals(it, true)

                    }

                ) {

                    break

                }

                if (current.isNotBlank()) {

                    result.add(current)

                }

            }

        }

        return result.distinct()

    }

    // ----------------------------
    // Stop Words
    // ----------------------------

    private fun defaultStopWords(): List<String> {

        return listOf(

            "summary",

            "objective",

            "profile",

            "skills",

            "technical skills",

            "projects",

            "experience",

            "work experience",

            "professional experience",

            "education",

            "certifications",

            "certification",

            "achievements",

            "awards",

            "languages",

            "interests",

            "activities",

            "contact",

            "references"

        )

    }

}