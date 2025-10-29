package com.rabapp.mybudget

import android.content.Context
import android.util.Log
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.TypeConverters

// Database
/*
@Database(entities = [TransactionEntity::class,Category::class,Expense::class], version = 1)
@TypeConverters(Converters::class)
abstract class AppDatabase : RoomDatabase() {
    abstract fun transactionDao(): TransactionDao
    abstract fun categoryDao(): CategoryDao  // Added this line
abstract fun expenseDao():ExpenseDao
    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getDatabase(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "app_database"
                ).build()
                INSTANCE = instance
                instance
            }
        }
    }

}*/

@Database(
    entities = [TransactionEntity::class, Category::class, Expense::class],
    version = 1,
    exportSchema = false // Add this to prevent schema export warnings
)
@TypeConverters(Converters::class)
abstract class AppDatabase : RoomDatabase() {
    abstract fun transactionDao(): TransactionDao
    abstract fun categoryDao(): CategoryDao
    abstract fun expenseDao(): ExpenseDao

    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null
        private const val DATABASE_NAME = "app_database"

        fun getDatabase(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = INSTANCE
                if (instance != null) {
                    instance
                } else {
                    buildDatabase(context.applicationContext).also { INSTANCE = it }
                }
            }
        }

        private fun buildDatabase(context: Context): AppDatabase {
            return try {
                Room.databaseBuilder(
                    context,
                    AppDatabase::class.java,
                    DATABASE_NAME
                )
                    .fallbackToDestructiveMigration() // Add this for version conflicts
                    .setJournalMode(RoomDatabase.JournalMode.TRUNCATE) // Better for some devices
                    .build()
            } catch (e: Exception) {
                Log.e("AppDatabase", "Error building database", e)
                throw e
            }
        }

        // Add method to close database safely
        fun closeDatabase() {
            synchronized(this) {
                INSTANCE?.close()
                INSTANCE = null
            }
        }

        // Add method to check if database is initialized
        fun isDatabaseInitialized(): Boolean {
            return INSTANCE != null
        }
    }
}