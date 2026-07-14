package com.ankita.careerpilot.ui.resume.analyzer

import com.ankita.careerpilot.model.ResumeData

object ATSCalculator {

    fun calculate(resume: ResumeData): Pair<Int, List<String>> {

        var score = 0

        val suggestions = mutableListOf<String>()

        // --------------------------
        // Contact Information (20)
        // --------------------------

        if (resume.name.isNotBlank()) {

            score += 5

        } else {

            suggestions.add("Add your full name.")

        }

        if (resume.email.isNotBlank()) {

            score += 5

        } else {

            suggestions.add("Add a professional email address.")

        }

        if (resume.phone.isNotBlank()) {

            score += 5

        } else {

            suggestions.add("Add your phone number.")

        }

        if (resume.linkedin.isNotBlank()) {

            score += 5

        } else {

            suggestions.add("Add your LinkedIn profile.")

        }

        // --------------------------
        // Summary (5)
        // --------------------------

        if (resume.summary.isNotBlank()) {

            score += 5

        } else {

            suggestions.add("Add a professional summary.")

        }

        // --------------------------
        // Skills (20)
        // --------------------------

        when {

            resume.skills.size >= 12 -> score += 20

            resume.skills.size >= 10 -> score += 18

            resume.skills.size >= 8 -> score += 16

            resume.skills.size >= 6 -> score += 14

            resume.skills.size >= 4 -> score += 10

            else -> {

                score += 5

                suggestions.add("Include more technical skills.")

            }

        }

        // --------------------------
        // Education (10)
        // --------------------------

        if (resume.education.isNotEmpty()) {

            score += 10

        } else {

            suggestions.add("Add your education details.")

        }

        // --------------------------
        // Experience (15)
        // --------------------------

        when {

            resume.experience.size >= 3 -> score += 15

            resume.experience.size >= 2 -> score += 12

            resume.experience.size == 1 -> score += 8

            else -> {

                suggestions.add("Include internship or work experience.")

            }

        }

        // --------------------------
        // Projects (15)
        // --------------------------

        when {

            resume.projects.size >= 3 -> score += 15

            resume.projects.size >= 2 -> score += 12

            resume.projects.size == 1 -> score += 8

            else -> {

                suggestions.add("Add at least two projects.")

            }

        }

        // --------------------------
        // Certifications (5)
        // --------------------------

        if (resume.certifications.isNotEmpty()) {

            score += 5

        } else {

            suggestions.add("Add certifications.")

        }

        // --------------------------
        // GitHub (5)
        // --------------------------

        if (resume.github.isNotBlank()) {

            score += 5

        } else {

            suggestions.add("Add your GitHub profile.")

        }

        // --------------------------
        // Resume Length (5)
        // --------------------------

        val words = resume.rawText

            .split("\\s+".toRegex())

            .filter {

                it.isNotBlank()

            }

            .size

        when {

            words in 350..700 -> {

                score += 5

            }

            words < 250 -> {

                suggestions.add("Resume is too short.")

            }

            words > 800 -> {

                suggestions.add("Resume is too long. Keep it concise.")

            }

        }

        // --------------------------
        // Extra Checks
        // --------------------------

        if (!resume.rawText.contains("%")) {

            suggestions.add(

                "Use measurable achievements (%, numbers, impact)."

            )

        }

        if (!resume.rawText.contains("achievement", true)) {

            suggestions.add(

                "Add achievements or awards."

            )

        }

        if (!resume.rawText.contains("leadership", true)) {

            suggestions.add(

                "Mention leadership or team activities."

            )

        }

        if (score > 100) {

            score = 100

        }

        return Pair(

            score,

            suggestions.distinct()

        )

    }

}