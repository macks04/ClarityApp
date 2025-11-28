package com.clarity.app.data.local   //

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Delete
import com.clarity.app.data.entities.TaskEntity

/**
 * TaskDao
 * --------
 * DAO = Data Access Object for the `tasks` table.
 * Defines all database operations (CRUD).
 */
@Dao
interface TaskDao {

    /**
     * Read: Get all tasks from the database.
     * ORDER BY id DESC → newest tasks appear at the top.
     */
    @Query("SELECT * FROM tasks ORDER BY id DESC")
    fun getAll(): List<TaskEntity>

    /**
     * Create: Insert a list of tasks.
     * - Used when pre-populating the database.
     * - REPLACE means if a duplicate ID exists, it overwrites.
     */
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    fun insertAll(tasks: List<TaskEntity>)

    /**
     * Create: Insert a single task.
     */
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    fun insert(task: TaskEntity)

    /**
     * Delete: Remove a specific task.
     */
    @Delete
    fun delete(task: TaskEntity)
}