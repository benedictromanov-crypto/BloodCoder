package com.example.bloodcoder.ui

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.bloodcoder.BloodGroup
import com.example.bloodcoder.EmergencyRequest

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RequestsScreen(
    requests: List<EmergencyRequest>,
    onAddRequest: (EmergencyRequest) -> Unit,
    onToggleFulfilled: (String) -> Unit
) {
    var showAddDialog by remember { mutableStateOf(false) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Emergency Blood Requests", fontWeight = FontWeight.Bold) },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer,
                    titleContentColor = MaterialTheme.colorScheme.onPrimaryContainer
                )
            )
        },
        floatingActionButton = {
            FloatingActionButton(
                onClick = { showAddDialog = true },
                containerColor = MaterialTheme.colorScheme.primary,
                contentColor = MaterialTheme.colorScheme.onPrimary
            ) {
                Icon(Icons.Default.Add, contentDescription = "New Emergency Request")
            }
        }
    ) { paddingValues ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(requests) { req ->
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(
                        containerColor = if (req.isFulfilled) MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.6f)
                        else MaterialTheme.colorScheme.surface
                    )
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(12.dp)
                            ) {
                                Surface(
                                    color = if (req.isFulfilled) MaterialStatusGreen else MaterialTheme.colorScheme.error,
                                    shape = MaterialTheme.shapes.medium
                                ) {
                                    Text(
                                        text = req.bloodGroup.label,
                                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
                                        style = MaterialTheme.typography.titleMedium,
                                        fontWeight = FontWeight.Bold,
                                        color = MaterialTheme.colorScheme.onError
                                    )
                                }
                                Column {
                                    Text(
                                        text = req.hospitalName,
                                        style = MaterialTheme.typography.titleSmall,
                                        fontWeight = FontWeight.Bold
                                    )
                                    Text(
                                        text = "Patient: ${req.patientName}",
                                        style = MaterialTheme.typography.bodyMedium
                                    )
                                }
                            }

                            Surface(
                                color = if (req.isFulfilled) MaterialStatusGreen.copy(alpha = 0.2f) else MaterialTheme.colorScheme.errorContainer,
                                shape = MaterialTheme.shapes.small
                            ) {
                                Text(
                                    text = if (req.isFulfilled) "Fulfilled" else req.urgency,
                                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                                    style = MaterialTheme.typography.labelSmall,
                                    color = if (req.isFulfilled) MaterialStatusGreen else MaterialTheme.colorScheme.onErrorContainer,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                        }

                        HorizontalDivider()

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                                Text(
                                    text = "Units Needed: ${req.unitsNeeded}",
                                    style = MaterialTheme.typography.bodySmall,
                                    fontWeight = FontWeight.Bold
                                )
                                Text(
                                    text = "Contact: ${req.contactNumber} (${req.timestamp})",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }

                            TextButton(onClick = { onToggleFulfilled(req.id) }) {
                                Text(if (req.isFulfilled) "Reopen" else "Mark Fulfilled")
                            }
                        }
                    }
                }
            }
        }

        if (showAddDialog) {
            var patientStr by remember { mutableStateOf("") }
            var hospitalStr by remember { mutableStateOf("") }
            var unitsStr by remember { mutableStateOf("2") }
            var phoneStr by remember { mutableStateOf("") }
            var selectedGroup by remember { mutableStateOf(BloodGroup.O_NEG) }
            var urgencyStr by remember { mutableStateOf("Critical") }

            AlertDialog(
                onDismissRequest = { showAddDialog = false },
                title = { Text("New Emergency Request") },
                text = {
                    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        OutlinedTextField(
                            value = patientStr,
                            onValueChange = { patientStr = it },
                            label = { Text("Patient Name") },
                            modifier = Modifier.fillMaxWidth()
                        )
                        OutlinedTextField(
                            value = hospitalStr,
                            onValueChange = { hospitalStr = it },
                            label = { Text("Hospital Name") },
                            modifier = Modifier.fillMaxWidth()
                        )
                        OutlinedTextField(
                            value = unitsStr,
                            onValueChange = { unitsStr = it },
                            label = { Text("Units Needed") },
                            modifier = Modifier.fillMaxWidth()
                        )
                        OutlinedTextField(
                            value = phoneStr,
                            onValueChange = { phoneStr = it },
                            label = { Text("Emergency Contact Phone") },
                            modifier = Modifier.fillMaxWidth()
                        )
                    }
                },
                confirmButton = {
                    TextButton(
                        onClick = {
                            if (patientStr.isNotBlank()) {
                                onAddRequest(
                                    EmergencyRequest(
                                        patientName = patientStr,
                                        bloodGroup = selectedGroup,
                                        hospitalName = hospitalStr.ifBlank { "City General Hospital" },
                                        unitsNeeded = unitsStr.toIntOrNull() ?: 2,
                                        urgency = urgencyStr,
                                        contactNumber = phoneStr.ifBlank { "+1 (555) 911-0000" },
                                        timestamp = "Just now",
                                        isFulfilled = false
                                    )
                                )
                                showAddDialog = false
                            }
                        }
                    ) {
                        Text("Broadcast")
                    }
                },
                dismissButton = {
                    TextButton(onClick = { showAddDialog = false }) {
                        Text("Cancel")
                    }
                }
            )
        }
    }
}
