package com.clarity.app.data.entities

import androidx.room.Entity
import androidx.room.PrimaryKey

/**
 * TaskEntity
 * ----------
 * Represents a single task stored in the Room database.
 *
 * Fields:
 *  - id: Auto-generated unique identifier for each task
 *  - title: The task name (e.g., "Do homework")
 *  - subtitle: Optional description or due date text
 *  - tagsCsv: Tags stored as a comma-separated string ("SCHOOL,IMPORTANT")
 *
 * This table is stored in Room as "tasks".
 */
@Entity(tableName = "tasks")
data class TaskEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,

    val title: String,
    val subtitle: String,
    val tagsCsv: String
)