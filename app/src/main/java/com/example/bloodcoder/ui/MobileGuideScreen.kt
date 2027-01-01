package com.example.bloodcoder.ui

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

data class GuideStep(
    val stepNumber: Int,
    val title: String,
    val description: String,
    val icon: ImageVector,
    val commandSnippet: String? = null
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MobileGuideScreen() {
    val steps = listOf(
        GuideStep(
            stepNumber = 1,
            title = "Create Repository on GitHub",
            description = "Access github.com (or anomalyco/blood repository) via your mobile browser. Create a new public repository named 'vampire-game' with a README and HTML/JS game template.",
            icon = Icons.Default.FolderOpen
        ),
        GuideStep(
            stepNumber = 2,
            title = "Install Mobile Code Editor",
            description = "Download a mobile IDE on Android such as Spck Editor or Acode, or use the GitHub mobile app to edit files directly in your repository.",
            icon = Icons.Default.Code
        ),
        GuideStep(
            stepNumber = 3,
            title = "Write Your Blood Game Code",
            description = "Create index.html and script.js. Implement your game mechanics (e.g. vampire survival, blood drop collector) using HTML5 Canvas and JavaScript.",
            icon = Icons.Default.VideogameAsset,
            commandSnippet = "<canvas id='gameCanvas'></canvas>\n<script src='script.js'></script>"
        ),
        GuideStep(
            stepNumber = 4,
            title = "Commit & Push from Phone",
            description = "Save your changes in your mobile editor, write a commit message ('Add blood particle effects'), and push directly to your GitHub repository.",
            icon = Icons.Default.CloudUpload,
            commandSnippet = "git add .\ngit commit -m 'Update game'\ngit push origin main"
        ),
        GuideStep(
            stepNumber = 5,
            title = "Publish with GitHub Pages",
            description = "Go to your GitHub repository Settings > Pages, select the main branch, and publish your game URL so anyone can play your blood game on mobile!",
            icon = Icons.Default.Public,
            commandSnippet = "https://your-username.github.io/vampire-game"
        )
    )

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("GitHub Mobile Game Dev Guide", fontWeight = FontWeight.Bold) },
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
            item {
                Card(
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primary),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier.padding(20.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Text(
                            text = "Make Games on GitHub via Cellphone",
                            style = MaterialTheme.typography.titleLarge,
                            color = MaterialTheme.colorScheme.onPrimary,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = "Step-by-step tutorial inspired by anomalyco/blood. Learn how to write, commit, and publish games directly from your Android device.",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onPrimary.copy(alpha = 0.9f)
                        )
                    }
                }
            }

            items(steps) { guide ->
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            Surface(
                                color = MaterialTheme.colorScheme.primaryContainer,
                                shape = MaterialTheme.shapes.medium
                            ) {
                                Text(
                                    text = "Step ${guide.stepNumber}",
                                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
                                    style = MaterialTheme.typography.labelLarge,
                                    fontWeight = FontWeight.Bold,
                                    color = MaterialTheme.colorScheme.onPrimaryContainer
                                )
                            }
                            Text(
                                text = guide.title,
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Bold
                            )
                        }

                        Text(
                            text = guide.description,
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )

                        if (guide.commandSnippet != null) {
                            Surface(
                                color = MaterialTheme.colorScheme.surfaceVariant,
                                shape = MaterialTheme.shapes.small,
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Text(
                                    text = guide.commandSnippet,
                                    modifier = Modifier.padding(12.dp),
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}
