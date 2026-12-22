package com.example.lab1.db

import android.content.Context
import androidx.room3.Database
import androidx.room3.Room
import androidx.room3.RoomDatabase
import androidx.sqlite.driver.AndroidSQLiteDriver
import com.example.lab1.Dao.AppDao
import com.example.lab1.Entities.AnimalCagesHistory
import com.example.lab1.Entities.AnimalEntity
import com.example.lab1.Entities.CageEntity
import com.example.lab1.Entities.RoomEntity
import com.example.lab1.Entities.externalAPIEntities.CustomerEntity
import com.example.lab1.Entities.externalAPIEntities.JewelEntity
import com.example.lab1.Entities.externalAPIEntities.OrderEntity

@Database(entities = [AnimalEntity::class, CageEntity::class, RoomEntity::class,
    AnimalCagesHistory::class, JewelEntity::class, OrderEntity::class, CustomerEntity::class], version = 2)
abstract class AppDataBase : RoomDatabase() {
    abstract fun appDao(): AppDao

    companion object {
        // Volatile annotation ensures that the INSTANCE variable is always up-to-date
        // and visible to all threads.
        @Volatile
        private var INSTANCE: AppDataBase? = null

        // This method provides a singleton instance of the database.
        fun getDatabase(context: Context): AppDataBase {
            // If INSTANCE is not null, return it; otherwise, create a new database instance.
            return INSTANCE ?: synchronized(this) { // Ensures only one thread creates the database
                val instance = Room.databaseBuilder<AppDataBase>(
                    context.applicationContext,
                    "app_database.db3" // The name of your database file
                )
                    // .addMigrations(MIGRATION_1_2) // For production, implement proper migrations
                    .setDriver(AndroidSQLiteDriver())
                    .build()
                INSTANCE = instance
                // Return instance
                instance
            }
        }
    }
}