package com.clarity.app.ui.tasks

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.clarity.app.R
import com.clarity.app.data.entities.TaskEntity
import com.google.android.material.chip.Chip
import com.google.android.material.chip.ChipGroup
import java.util.Locale

/**
 * RecyclerView Adapter for showing tasks on the Tasks screen.
 *
 * It takes a list of TaskEntity objects from Room and displays:
 *  - title
 *  - subtitle (due date)
 *  - tags (converted from a CSV string -> Chips)
 *
 * updateData() is used to refresh the list after DB changes.
 */
class TaskAdapter(
    private var items: List<TaskEntity>
) : RecyclerView.Adapter<TaskAdapter.TaskViewHolder>() {

    /**
     * Holds references to the views inside each task card layout (item_task.xml).
     */
    class TaskViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val title: TextView = itemView.findViewById(R.id.textTaskTitle)
        val subtitle: TextView = itemView.findViewById(R.id.textTaskSubtitle)
        val chipGroup: ChipGroup = itemView.findViewById(R.id.tagChipGroup)
    }

    /**
     * Called when RecyclerView needs a new ViewHolder.
     * Inflates the task card layout.
     */
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): TaskViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_task, parent, false)
        return TaskViewHolder(view)
    }

    /**
     * Binds data from TaskEntity to the UI components in each card.
     */
    override fun onBindViewHolder(holder: TaskViewHolder, position: Int) {
        val task = items[position]

        // Set title + subtitle from Room DB
        holder.title.text = task.title
        holder.subtitle.text = task.subtitle

        // Clear old chip tags (important when RecyclerView recycles views)
        holder.chipGroup.removeAllViews()

        // Convert CSV -> List of tag strings
        val tags = task.tagsCsv
            .split(",")
            .map { it.trim() }
            .filter { it.isNotEmpty() }

        // Create Chip UI elements dynamically
        val context = holder.itemView.context
        for (tag in tags) {
            val chip = Chip(context).apply {
                text = tag.replaceFirstChar { it.titlecase(Locale.getDefault()) }
                isClickable = false
                isCheckable = false
            }
            holder.chipGroup.addView(chip)
        }
    }

    /**
     * How many items the RecyclerView should show.
     */
    override fun getItemCount(): Int = items.size

    /**
     * Called from TasksFragment after adding/deleting tasks.
     */
    fun updateData(newItems: List<TaskEntity>) {
        items = newItems
        notifyDataSetChanged()
    }
}