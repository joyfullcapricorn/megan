package com.example.megan.data.repository

import com.example.megan.data.database.dao.NutritionDao
import com.example.megan.data.database.dao.WorkoutDao
import com.example.megan.data.database.entities.NutritionEntity
import com.example.megan.data.database.entities.WorkoutEntity
import kotlinx.coroutines.flow.Flow
import java.util.Date

class FitnessRepository(
    private val workoutDao: WorkoutDao,
    private val nutritionDao: NutritionDao
) {
    // Workout operations
    suspend fun insertWorkout(workout: WorkoutEntity) = workoutDao.insertWorkout(workout)

    suspend fun updateWorkout(workout: WorkoutEntity) = workoutDao.updateWorkout(workout)

    suspend fun deleteWorkout(workout: WorkoutEntity) = workoutDao.deleteWorkout(workout)

    fun getAllWorkouts(): Flow<List<WorkoutEntity>> = workoutDao.getAllWorkouts()

    suspend fun getWorkoutById(id: Long) = workoutDao.getWorkoutById(id)

    // Nutrition operations
    suspend fun insertNutrition(nutrition: NutritionEntity) = nutritionDao.insertNutrition(nutrition)

    suspend fun updateNutrition(nutrition: NutritionEntity) = nutritionDao.updateNutrition(nutrition)

    suspend fun deleteNutrition(nutrition: NutritionEntity) = nutritionDao.deleteNutrition(nutrition)

    fun getAllNutrition(): Flow<List<NutritionEntity>> = nutritionDao.getAllNutrition()

    suspend fun getNutritionById(id: Long) = nutritionDao.getNutritionById(id)

    // Statistics
    fun getWeeklyWorkoutCalories(): Flow<Int?> {
        val now = Date().time
        val weekAgo = now - (7 * 24 * 60 * 60 * 1000)
        return workoutDao.getCaloriesBetweenDates(weekAgo, now)
    }

    fun getWeeklyNutritionCalories(): Flow<Int?> {
        val now = Date().time
        val weekAgo = now - (7 * 24 * 60 * 60 * 1000)
        return nutritionDao.getCaloriesBetweenDates(weekAgo, now)
    }

    fun getAverageWorkoutDuration(): Flow<Double?> {
        val now = Date().time
        val weekAgo = now - (7 * 24 * 60 * 60 * 1000)
        return workoutDao.getAverageDurationBetweenDates(weekAgo, now)
    }

    fun getAverageNutritionCalories(): Flow<Double?> {
        val now = Date().time
        val weekAgo = now - (7 * 24 * 60 * 60 * 1000)
        return nutritionDao.getAverageCaloriesBetweenDates(weekAgo, now)
    }
}