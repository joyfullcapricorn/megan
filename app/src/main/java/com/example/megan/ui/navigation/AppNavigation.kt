package com.example.megan.ui.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.megan.ui.screens.*
import com.example.megan.viewmodel.FitnessViewModel

sealed class Screen(val route: String) {
    object Home : Screen("home")
    object WorkoutList : Screen("workout_list")
    object WorkoutAdd : Screen("workout_add")
    object NutritionList : Screen("nutrition_list")
    object NutritionAdd : Screen("nutrition_add")
    object Stats : Screen("stats")
}

@Composable
fun AppNavigation() {
    val navController = rememberNavController()
    val viewModel: FitnessViewModel = viewModel()

    NavHost(
        navController = navController,
        startDestination = Screen.Home.route
    ) {
        composable(Screen.Home.route) {
            HomeScreen(
                onWorkoutClick = { navController.navigate(Screen.WorkoutList.route) },
                onNutritionClick = { navController.navigate(Screen.NutritionList.route) },
                onStatsClick = { navController.navigate(Screen.Stats.route) }
            )
        }

        composable(Screen.WorkoutList.route) {
            WorkoutListScreen(
                viewModel = viewModel,
                onAddWorkoutClick = { navController.navigate(Screen.WorkoutAdd.route) },
                onBackClick = { navController.popBackStack() }
            )
        }

        composable(Screen.WorkoutAdd.route) {
            WorkoutAddScreen(
                viewModel = viewModel,
                onBackClick = { navController.popBackStack() },
                onSaveClick = { type, duration, calories, notes ->
                    viewModel.addWorkout(type, duration, calories, notes)
                    navController.popBackStack()
                }
            )
        }

        composable(Screen.NutritionList.route) {
            NutritionListScreen(
                viewModel = viewModel,
                onAddNutritionClick = { navController.navigate(Screen.NutritionAdd.route) },
                onBackClick = { navController.popBackStack() }
            )
        }

        composable(Screen.NutritionAdd.route) {
            NutritionAddScreen(
                viewModel = viewModel,
                onBackClick = { navController.popBackStack() },
                onSaveClick = { mealType, foodName, calories, protein, carbs, fats ->
                    viewModel.addNutrition(mealType, foodName, calories, protein, carbs, fats)
                    navController.popBackStack()
                }
            )
        }
    }
}