package com.example.megan.data.database.dao

import androidx.room.*
import com.example.megan.data.database.entities.WorkoutEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface WorkoutDao {
    @Insert
    suspend fun insertWorkout(workout: WorkoutEntity): Long

    @Update
    suspend fun updateWorkout(workout: WorkoutEntity)

    @Delete
    suspend fun deleteWorkout(workout: WorkoutEntity)

    @Query("SELECT * FROM workouts ORDER BY date DESC")
    fun getAllWorkouts(): Flow<List<WorkoutEntity>>

    @Query("SELECT * FROM workouts WHERE id = :id")
    suspend fun getWorkoutById(id: Long): WorkoutEntity?

    @Query("SELECT SUM(calories) FROM workouts WHERE date >= :startDate AND date <= :endDate")
    fun getCaloriesBetweenDates(startDate: Long, endDate: Long): Flow<Int?>

    @Query("SELECT AVG(duration) FROM workouts WHERE date >= :startDate AND date <= :endDate")
    fun getAverageDurationBetweenDates(startDate: Long, endDate: Long): Flow<Double?>
}