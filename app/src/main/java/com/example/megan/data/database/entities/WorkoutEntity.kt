package com.example.megan.data.database.entities

import androidx.room.Entity
import androidx.room.PrimaryKey
import java.util.Date

@Entity(tableName = "workouts")
data class WorkoutEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val date: Long = Date().time,
    val type: String,
    val duration: Int, // en minutes
    val calories: Int,
    val notes: String = ""
)