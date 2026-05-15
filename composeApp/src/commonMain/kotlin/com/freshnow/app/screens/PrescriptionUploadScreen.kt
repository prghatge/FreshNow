package com.freshnow.app.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.freshnow.app.components.FreshNowButton
import com.freshnow.app.theme.*

@Composable
fun PrescriptionUploadScreen(
    onUploadSuccess: () -> Unit,
    onBack: () -> Unit
) {
    var uploaded by remember { mutableStateOf(false) }

    Box(modifier = Modifier.fillMaxSize().background(Background)) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 24.dp)
        ) {
            Spacer(Modifier.height(16.dp))
            IconButton(onClick = onBack) {
                Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back", tint = TextPrimary)
            }
            Spacer(Modifier.height(12.dp))

            Text("Upload Prescription", style = MaterialTheme.typography.headlineLarge)
            Text(
                "A valid prescription from a registered medical practitioner is required for all Rx medicines.",
                style = MaterialTheme.typography.bodyMedium,
                modifier = Modifier.padding(top = 6.dp)
            )

            Spacer(Modifier.height(28.dp))

            // Info card
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(14.dp))
                    .background(PrimaryContainer)
                    .padding(16.dp)
            ) {
                Column {
                    Text("Valid prescriptions must include:", style = MaterialTheme.typography.labelLarge, color = Primary)
                    Spacer(Modifier.height(8.dp))
                    listOf(
                        "Doctor's name, registration number & signature",
                        "Patient's full name and date of birth",
                        "Medicine name, dosage & duration",
                        "Date of issue (within 6 months)"
                    ).forEach { point ->
                        Row(modifier = Modifier.padding(vertical = 3.dp)) {
                            Text("•", style = MaterialTheme.typography.bodySmall, color = Primary, modifier = Modifier.width(16.dp))
                            Text(point, style = MaterialTheme.typography.bodySmall, color = TextPrimary)
                        }
                    }
                }
            }

            Spacer(Modifier.height(24.dp))

            // Upload box
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(180.dp)
                    .clip(RoundedCornerShape(16.dp))
                    .background(if (uploaded) SurfaceAlt else Surface)
                    .border(
                        2.dp,
                        if (uploaded) Primary else Border,
                        RoundedCornerShape(16.dp)
                    )
                    .clickable { uploaded = !uploaded },
                contentAlignment = Alignment.Center
            ) {
                if (uploaded) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text("✅", style = MaterialTheme.typography.displayMedium)
                        Spacer(Modifier.height(8.dp))
                        Text("prescription_doc.pdf", style = MaterialTheme.typography.labelLarge, color = Primary)
                        Text("Tap to replace", style = MaterialTheme.typography.labelSmall)
                    }
                } else {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text("📄", style = MaterialTheme.typography.displayMedium)
                        Spacer(Modifier.height(8.dp))
                        Text("Tap to upload prescription", style = MaterialTheme.typography.labelLarge)
                        Text(
                            "JPG, PNG or PDF · Max 5 MB",
                            style = MaterialTheme.typography.labelSmall,
                            textAlign = TextAlign.Center
                        )
                    }
                }
            }

            Spacer(Modifier.height(16.dp))

            // Or options
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                HorizontalDivider(modifier = Modifier.weight(1f), color = Divider)
                Text("  or  ", style = MaterialTheme.typography.labelSmall, color = TextSecondary)
                HorizontalDivider(modifier = Modifier.weight(1f), color = Divider)
            }

            Spacer(Modifier.height(16.dp))

            Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                UploadOptionChip(emoji = "📷", label = "Take Photo", modifier = Modifier.weight(1f))
                UploadOptionChip(emoji = "🗂", label = "From Gallery", modifier = Modifier.weight(1f))
            }

            Spacer(Modifier.height(32.dp))

            FreshNowButton(
                text = "Submit Prescription",
                onClick = onUploadSuccess,
                enabled = uploaded
            )

            Spacer(Modifier.height(16.dp))

            Text(
                "Your prescription is stored securely and shared only with our licensed pharmacist.",
                style = MaterialTheme.typography.labelSmall,
                color = TextSecondary,
                textAlign = TextAlign.Center,
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(Modifier.height(32.dp))
        }
    }
}

@Composable
fun UploadOptionChip(emoji: String, label: String, modifier: Modifier = Modifier) {
    Box(
        modifier = modifier
            .clip(RoundedCornerShape(12.dp))
            .background(Surface)
            .border(1.dp, Border, RoundedCornerShape(12.dp))
            .clickable {}
            .padding(vertical = 14.dp),
        contentAlignment = Alignment.Center
    ) {
        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(6.dp)) {
            Text(emoji, style = MaterialTheme.typography.bodyMedium)
            Text(label, style = MaterialTheme.typography.labelMedium)
        }
    }
}
