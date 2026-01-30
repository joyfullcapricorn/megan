package com.example.megan.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
    onWorkoutClick: () -> Unit,
    onNutritionClick: () -> Unit,
    onStatsClick: () -> Unit
) {
    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text("Megan - Fitness Tracker") }
            )
        }
    ) { paddingValues ->
        LazyColumn(
            modifier = Modifier
                .padding(paddingValues)
                .fillMaxSize(),
            verticalArrangement = Arrangement.spacedBy(16.dp),
            contentPadding = PaddingValues(16.dp)
        ) {
            item {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.primaryContainer
                    )
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(
                            "Suivez votre fitness",
                            style = MaterialTheme.typography.headlineSmall
                        )
                        Text(
                            "Enregistrez vos séances et votre nutrition",
                            style = MaterialTheme.typography.bodyMedium
                        )
                    }
                }
            }

            item {
                FeatureCard(
                    title = "Séances de Sport",
                    description = "Ajoutez et consultez vos entraînements",
                    icon = Icons.Default.AddCircle,
                    onClick = onWorkoutClick
                )
            }

            item {
                FeatureCard(
                    title = "Nutrition",
                    description = "Suivez vos calories et macros",
                    icon = Icons.Default.Add,
                    onClick = onNutritionClick
                )
            }

            item {
                FeatureCard(
                    title = "Statistiques",
                    description = "Visualisez vos progrès",
                    icon = Icons.Default.Home,
                    onClick = onStatsClick
                )
            }
        }
    }
}

@Composable
fun FeatureCard(
    title: String,
    description: String,
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    onClick: () -> Unit
) {
    Card(
        onClick = onClick,
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(
            modifier = Modifier
                .padding(16.dp)
                .fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Icon(
                icon,
                contentDescription = title,
                modifier = Modifier.size(48.dp)
            )
            Column {
                Text(
                    title,
                    style = MaterialTheme.typography.titleLarge
                )
                Text(
                    description,
                    style = MaterialTheme.typography.bodyMedium
                )
            }
        }
    }
}