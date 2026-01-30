package com.example.megan.data.database.entities

import androidx.room.Entity
import androidx.room.PrimaryKey
import java.util.Date

@Entity(tableName = "nutrition")
data class NutritionEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val date: Long = Date().time,
    val mealType: String,
    val foodName: String,
    val calories: Int,
    val protein: Double = 0.0,
    val carbs: Double = 0.0,
    val fats: Double = 0.0
)