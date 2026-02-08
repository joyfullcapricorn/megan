package com.example.megan.data.database

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.megan.data.database.dao.ExerciseDao
import com.example.megan.data.database.dao.NutritionDao
import com.example.megan.data.database.dao.WorkoutDao
import com.example.megan.data.database.entities.ExerciseEntity
import com.example.megan.data.database.entities.NutritionEntity
import com.example.megan.data.database.entities.WorkoutEntity

@Database(
    entities = [WorkoutEntity::class, NutritionEntity::class, ExerciseEntity::class],
    version = 2,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun workoutDao(): WorkoutDao
    abstract fun nutritionDao(): NutritionDao
    abstract fun exerciseDao(): ExerciseDao

    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getDatabase(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "fitness_database"
                )
                    .fallbackToDestructiveMigration(true)
                    .build()
                INSTANCE = instance
                instance
            }
        }
    }
}