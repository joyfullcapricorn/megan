package com.example.megan.data.database.dao

import androidx.room.*
import com.example.megan.data.database.entities.NutritionEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface NutritionDao {
    @Insert
    suspend fun insertNutrition(nutrition: NutritionEntity): Long

    @Update
    suspend fun updateNutrition(nutrition: NutritionEntity)

    @Delete
    suspend fun deleteNutrition(nutrition: NutritionEntity)

    @Query("SELECT * FROM nutrition ORDER BY date DESC")
    fun getAllNutrition(): Flow<List<NutritionEntity>>

    @Query("SELECT * FROM nutrition WHERE id = :id")
    suspend fun getNutritionById(id: Long): NutritionEntity?

    @Query("SELECT SUM(calories) FROM nutrition WHERE date >= :startDate AND date <= :endDate")
    fun getCaloriesBetweenDates(startDate: Long, endDate: Long): Flow<Int?>

    @Query("SELECT AVG(calories) FROM nutrition WHERE date >= :startDate AND date <= :endDate")
    fun getAverageCaloriesBetweenDates(startDate: Long, endDate: Long): Flow<Double?>
}