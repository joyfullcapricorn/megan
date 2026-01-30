package com.example.megan.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.megan.viewmodel.FitnessViewModel
import java.text.SimpleDateFormat
import java.util.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun NutritionListScreen(
    viewModel: FitnessViewModel,
    onAddNutritionClick: () -> Unit,
    onBackClick: () -> Unit
) {
    val nutritionList by viewModel.getAllNutrition().collectAsState(initial = emptyList())

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text("Nutrition") },
                navigationIcon = {
                    IconButton(onClick = onBackClick) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Retour")
                    }
                },
                actions = {
                    IconButton(onClick = onAddNutritionClick) {
                        Icon(Icons.Default.Add, contentDescription = "Ajouter")
                    }
                }
            )
        },
        floatingActionButton = {
            ExtendedFloatingActionButton(
                onClick = onAddNutritionClick,
                icon = { Icon(Icons.Default.Add, contentDescription = "Ajouter") },
                text = { Text("Nouveau repas") }
            )
        }
    ) { paddingValues ->
        if (nutritionList.isEmpty()) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(paddingValues),
                contentAlignment = Alignment.Center
            ) {
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    Text(
                        "Aucun repas enregistré",
                        style = MaterialTheme.typography.titleMedium
                    )
                    Text(
                        "Ajoutez votre premier repas !",
                        style = MaterialTheme.typography.bodyMedium
                    )
                }
            }
        } else {
            LazyColumn(
                modifier = Modifier
                    .padding(paddingValues)
                    .fillMaxSize(),
                verticalArrangement = Arrangement.spacedBy(8.dp),
                contentPadding = PaddingValues(16.dp)
            ) {
                items(nutritionList) { nutrition ->
                    NutritionCard(nutrition = nutrition)
                }
            }
        }
    }
}

@Composable
fun NutritionCard(nutrition: com.example.megan.data.database.entities.NutritionEntity) {
    val dateFormat = SimpleDateFormat("dd/MM/yyyy HH:mm", Locale.getDefault())
    val dateStr = dateFormat.format(Date(nutrition.date))

    Card(
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    nutrition.mealType,
                    style = MaterialTheme.typography.titleLarge
                )
                Text(
                    "${nutrition.calories} kcal",
                    style = MaterialTheme.typography.bodyLarge,
                    color = MaterialTheme.colorScheme.primary
                )
            }

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                nutrition.foodName,
                style = MaterialTheme.typography.bodyLarge
            )

            Spacer(modifier = Modifier.height(8.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {
                MacroItem(value = nutrition.protein, label = "Protéines")
                MacroItem(value = nutrition.carbs, label = "Glucides")
                MacroItem(value = nutrition.fats, label = "Lipides")
            }

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                dateStr,
                style = MaterialTheme.typography.labelSmall
            )
        }
    }
}

@Composable
fun MacroItem(value: Double, label: String) {
    Column(
        horizontalAlignment = androidx.compose.ui.Alignment.CenterHorizontally
    ) {
        Text(
            "${value}g",
            style = MaterialTheme.typography.bodyMedium
        )
        Text(
            label,
            style = MaterialTheme.typography.labelSmall
        )
    }
}