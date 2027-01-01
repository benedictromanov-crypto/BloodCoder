package com.example.bloodcoder.ui

import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Close
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.bloodcoder.BloodCompatibility
import com.example.bloodcoder.BloodGroup

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CoderScreen() {
    var selectedDonor by remember { mutableStateOf(BloodGroup.O_NEG) }
    var selectedRecipient by remember { mutableStateOf(BloodGroup.A_POS) }

    val canDonateRbc = BloodCompatibility.canDonateRbc(selectedDonor, selectedRecipient)
    val canDonatePlasma = BloodCompatibility.canDonatePlasma(selectedDonor, selectedRecipient)

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Blood Coder & Compatibility Matrix", fontWeight = FontWeight.Bold) },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer,
                    titleContentColor = MaterialTheme.colorScheme.onPrimaryContainer
                )
            )
        }
    ) { paddingValues ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Interactive Calculator Card
            item {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(16.dp)
                    ) {
                        Text(
                            text = "Transfusion Compatibility Calculator",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold
                        )

                        // Donor selector
                        Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                            Text("Select Donor Blood Group:", style = MaterialTheme.typography.bodyMedium)
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .horizontalScroll(rememberScrollState()),
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                BloodGroup.values().forEach { bg ->
                                    FilterChip(
                                        selected = selectedDonor == bg,
                                        onClick = { selectedDonor = bg },
                                        label = { Text(bg.label) }
                                    )
                                }
                            }
                        }

                        // Recipient selector
                        Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                            Text("Select Recipient Blood Group:", style = MaterialTheme.typography.bodyMedium)
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .horizontalScroll(rememberScrollState()),
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                BloodGroup.values().forEach { bg ->
                                    FilterChip(
                                        selected = selectedRecipient == bg,
                                        onClick = { selectedRecipient = bg },
                                        label = { Text(bg.label) }
                                    )
                                }
                            }
                        }

                        HorizontalDivider()

                        // Compatibility Results
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceAround
                        ) {
                            CompatibilityResultBadge(
                                title = "Red Blood Cells",
                                isCompatible = canDonateRbc
                            )
                            CompatibilityResultBadge(
                                title = "Plasma",
                                isCompatible = canDonatePlasma
                            )
                        }
                    }
                }
            }

            // Reference Matrix Table Info
            item {
                Card(modifier = Modifier.fillMaxWidth()) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Text(
                            text = "Quick Reference Guide",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = "• O- Negative is the universal Red Blood Cell donor.\n" +
                                    "• AB Positive is the universal Red Blood Cell recipient.\n" +
                                    "• AB Plasma donors can donate plasma to any blood type.\n" +
                                    "• Always verify cross-matching laboratory results before clinical transfusion.",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun CompatibilityResultBadge(title: String, isCompatible: Boolean) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(4.dp)
    ) {
        Text(text = title, style = MaterialTheme.typography.bodySmall, fontWeight = FontWeight.Bold)
        Surface(
            color = if (isCompatible) MaterialStatusGreen else MaterialStatusRed,
            shape = MaterialTheme.shapes.medium
        ) {
            Row(
                modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                Icon(
                    imageVector = if (isCompatible) Icons.Default.CheckCircle else Icons.Default.Close,
                    contentDescription = null,
                    tint = Color.White
                )
                Text(
                    text = if (isCompatible) "Compatible" else "Incompatible",
                    color = Color.White,
                    fontWeight = FontWeight.Bold,
                    style = MaterialTheme.typography.labelMedium
                )
            }
        }
    }
}

val MaterialStatusGreen = Color(0xFF2E7D32)
val MaterialStatusRed = Color(0xFFC62828)
