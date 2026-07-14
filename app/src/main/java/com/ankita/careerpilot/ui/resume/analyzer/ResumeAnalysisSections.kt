package com.ankita.careerpilot.ui.resume.analyzer

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Badge
import androidx.compose.material.icons.filled.MenuBook
import androidx.compose.material.icons.filled.School
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.ankita.careerpilot.model.Certification
import com.ankita.careerpilot.model.Education
import com.ankita.careerpilot.model.Experience
import com.ankita.careerpilot.model.Project
import com.ankita.careerpilot.ui.components.GlassCard
import com.ankita.careerpilot.ui.components.SkillChip
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow

@Composable
fun EducationSection(

    education: List<Education>

) {

    if (education.isEmpty()) return

    GlassCard {

        Text(

            text = "🎓 Education",

            style = MaterialTheme.typography.titleLarge,

            fontWeight = FontWeight.Bold

        )

        Spacer(Modifier.height(16.dp))

        education.forEach { item ->

            DetailCard(

                title = item.degree,

                subtitle = item.college

            ) {

                if (item.cgpa.isNotBlank()) {

                    LabelValue(

                        "CGPA",

                        item.cgpa

                    )

                }

                if (item.duration.isNotBlank()) {

                    LabelValue(

                        "Duration",

                        item.duration

                    )

                }

            }

            Spacer(

                Modifier.height(12.dp)

            )

        }

    }

}

@Composable
fun ExperienceSection(

    experience: List<Experience>

) {

    if (experience.isEmpty()) return

    GlassCard {

        Text(

            text = "💼 Experience",

            style = MaterialTheme.typography.titleLarge,

            fontWeight = FontWeight.Bold

        )

        Spacer(Modifier.height(16.dp))

        experience.forEach { item ->

            DetailCard(

                title = item.role,

                subtitle = item.company

            ) {

                if (item.duration.isNotBlank()) {

                    LabelValue(

                        "Duration",

                        item.duration

                    )

                }

                if (item.description.isNotBlank()) {

                    Spacer(

                        Modifier.height(6.dp)

                    )

                    Text(

                        item.description,

                        style = MaterialTheme.typography.bodyMedium

                    )

                }

            }

            Spacer(

                Modifier.height(12.dp)

            )

        }

    }

}

@Composable
private fun DetailCard(

    title: String,

    subtitle: String,

    content: @Composable () -> Unit

) {

    Card(

        modifier = Modifier.fillMaxWidth(),

        shape = RoundedCornerShape(18.dp),

        elevation = CardDefaults.cardElevation(4.dp)

    ) {

        Column(

            modifier = Modifier
                .fillMaxWidth()
                .background(
                    MaterialTheme.colorScheme.surfaceVariant.copy(alpha = .30f)
                )
                .padding(18.dp),

            verticalArrangement = Arrangement.spacedBy(6.dp)

        ) {

            Text(

                text = title,

                style = MaterialTheme.typography.titleMedium,

                fontWeight = FontWeight.Bold

            )

            if (subtitle.isNotBlank()) {

                Text(

                    text = subtitle,

                    style = MaterialTheme.typography.bodyMedium

                )

            }

            HorizontalDivider(

                modifier = Modifier.padding(vertical = 6.dp)

            )

            content()

        }

    }

}

@Composable
private fun LabelValue(

    label: String,

    value: String

) {

    Column {

        Text(

            text = label,

            style = MaterialTheme.typography.labelMedium,

            fontWeight = FontWeight.SemiBold

        )

        Spacer(

            Modifier.height(2.dp)

        )

        Text(

            text = value,

            style = MaterialTheme.typography.bodyMedium

        )

    }

}
@OptIn(ExperimentalLayoutApi::class)
@Composable
fun ProjectsSection(

    projects: List<Project>

) {

    if (projects.isEmpty()) return

    GlassCard {

        Text(

            text = "📱 Projects",

            style = MaterialTheme.typography.titleLarge,

            fontWeight = FontWeight.Bold

        )

        Spacer(Modifier.height(16.dp))

        projects.forEach { project ->

            DetailCard(

                title = project.title,

                subtitle = ""

            ) {

                if (project.description.isNotBlank()) {

                    Text(

                        text = project.description,

                        style = MaterialTheme.typography.bodyMedium

                    )

                }

                if (project.technologies.isNotEmpty()) {

                    Spacer(

                        Modifier.height(12.dp)

                    )

                    Text(

                        text = "Technologies",

                        style = MaterialTheme.typography.labelLarge,

                        fontWeight = FontWeight.SemiBold

                    )

                    Spacer(

                        Modifier.height(8.dp)

                    )

                    FlowRow(

                        horizontalArrangement = Arrangement.spacedBy(8.dp),

                        verticalArrangement = Arrangement.spacedBy(8.dp)

                    ) {

                        project.technologies.forEach {

                            SkillChip(

                                skill = it

                            )

                        }

                    }

                }

            }

            Spacer(

                Modifier.height(12.dp)

            )

        }

    }

}

@Composable
fun CertificationSection(

    certifications: List<Certification>

) {

    if (certifications.isEmpty()) return

    GlassCard {

        Text(

            text = "🏆 Certifications",

            style = MaterialTheme.typography.titleLarge,

            fontWeight = FontWeight.Bold

        )

        Spacer(

            Modifier.height(16.dp)

        )

        certifications.forEach { certificate ->

            DetailCard(

                title = certificate.name,

                subtitle = certificate.issuer

            ) {

                if (certificate.year.isNotBlank()) {

                    LabelValue(

                        "Year",

                        certificate.year

                    )

                }

            }

            Spacer(

                Modifier.height(12.dp)

            )

        }

    }

}