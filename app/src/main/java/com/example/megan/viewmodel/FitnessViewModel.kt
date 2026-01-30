package com.example.megan.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.megan.data.database.AppDatabase
import com.example.megan.data.database.entities.NutritionEntity
import com.example.megan.data.database.entities.WorkoutEntity
import com.example.megan.data.repository.FitnessRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.launch
import java.util.Date

class FitnessViewModel(application: Application) : AndroidViewModel(application) {
    private val repository: FitnessRepository

    init {
        val database = AppDatabase.getDatabase(application)
        repository = FitnessRepository(
            workoutDao = database.workoutDao(),
            nutritionDao = database.nutritionDao()
        )
    }

    // Workout functions
    fun getAllWorkouts(): Flow<List<WorkoutEntity>> = repository.getAllWorkouts()

    fun addWorkout(type: String, duration: Int, calories: Int, notes: String = "") {
        viewModelScope.launch {
            val workout = WorkoutEntity(
                type = type,
                duration = duration,
                calories = calories,
                notes = notes
            )
            repository.insertWorkout(workout)
        }
    }

    fun updateWorkout(workout: WorkoutEntity) {
        viewModelScope.launch {
            repository.updateWorkout(workout)
        }
    }

    fun deleteWorkout(workout: WorkoutEntity) {
        viewModelScope.launch {
            repository.deleteWorkout(workout)
        }
    }

    // Nutrition functions
    fun getAllNutrition(): Flow<List<NutritionEntity>> = repository.getAllNutrition()

    fun addNutrition(mealType: String, foodName: String, calories: Int, protein: Double = 0.0, carbs: Double = 0.0, fats: Double = 0.0) {
        viewModelScope.launch {
            val nutrition = NutritionEntity(
                mealType = mealType,
                foodName = foodName,
                calories = calories,
                protein = protein,
                carbs = carbs,
                fats = fats
            )
            repository.insertNutrition(nutrition)
        }
    }

    fun updateNutrition(nutrition: NutritionEntity) {
        viewModelScope.launch {
            repository.updateNutrition(nutrition)
        }
    }

    fun deleteNutrition(nutrition: NutritionEntity) {
        viewModelScope.launch {
            repository.deleteNutrition(nutrition)
        }
    }

    // Statistics
    fun getWeeklyWorkoutCalories() = repository.getWeeklyWorkoutCalories()
    fun getWeeklyNutritionCalories() = repository.getWeeklyNutritionCalories()
    fun getAverageWorkoutDuration() = repository.getAverageWorkoutDuration()
    fun getAverageNutritionCalories() = repository.getAverageNutritionCalories()
}