package com.example.megan.data.database.entities

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "exercises")
data class ExerciseEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val name: String,
    val category: String = "", // ex: "Pectoraux", "Jambes", "Cardio"
    val Sets: Int = 1,
    val Reps: Int = 10,
    val Weight: Int = 0
)