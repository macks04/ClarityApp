package com.clarity.app.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.clarity.app.data.entities.TaskEntity

/**
 * TaskDatabase
 * -------------
 * Room database for storing all TaskEntity rows.
 * Contains:
 *  - Entities: Tables used in the DB (TaskEntity)
 *  - Version: Required schema version
 *  - exportSchema = false avoids schema export warnings
 */
@Database(
    entities = [TaskEntity::class],
    version = 1,
    exportSchema = false
)
abstract class TaskDatabase : RoomDatabase() {

    // DAO reference — Room generates the implementation automatically
    abstract fun taskDao(): TaskDao

    companion object {
        @Volatile
        private var INSTANCE: TaskDatabase? = null

        /**
         * Returns a singleton instance of the database.
         * Ensures:
         *  - Only ONE database exists (prevents crashes / conflict)
         *  - Thread-safe with synchronized block
         */
        fun getInstance(context: Context): TaskDatabase {
            return INSTANCE ?: synchronized(this) {

                // Build the DB instance
                val db = Room.databaseBuilder(
                    context.applicationContext,
                    TaskDatabase::class.java,
                    "clarity_tasks.db"
                )

                    // Allows DB queries on the main thread.
                    .allowMainThreadQueries()
                    .build()

                INSTANCE = db
                db
            }
        }
    }
}