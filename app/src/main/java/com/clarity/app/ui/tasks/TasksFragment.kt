package com.clarity.app.ui.tasks

import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.clarity.app.R
import com.clarity.app.data.local.TaskDatabase
import com.clarity.app.data.entities.TaskEntity
import com.google.android.material.appbar.MaterialToolbar
import com.google.android.material.chip.ChipGroup
import com.google.android.material.floatingactionbutton.FloatingActionButton

/**
 * Fragment that shows the list of tasks.
 *
 * Responsibilities:
 *  - Load tasks from the local Room database
 *  - Pre-populate the DB with 4 sample tasks (first app run)
 *  - Filter tasks using the top chips (All / School / Important / Home)
 *  - Add new “custom” tasks using the + Floating Action Button
 *  - Display tasks in a RecyclerView via TaskAdapter
 */
class TasksFragment : Fragment(R.layout.fragment_tasks) {

    // Adapter for the RecyclerView
    private lateinit var adapter: TaskAdapter

    // In-memory copy of all tasks from the DB.
    // We reuse this list when applying chip filters.
    private lateinit var allTasks: List<TaskEntity>

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // ----- Toolbar search icon -----
        val toolbar = activity?.findViewById<MaterialToolbar>(R.id.taskToolbar)
        toolbar?.setOnMenuItemClickListener { item ->
            if (item.itemId == R.id.action_search) {
                // Search is not implemented – we just show a toast
                Toast.makeText(requireContext(), "Search clicked", Toast.LENGTH_SHORT).show()
                true
            } else {
                false
            }
        }

        // ----- Get DB + DAO -----
        val db = TaskDatabase.getInstance(requireContext())
        val taskDao = db.taskDao()

        // ----- Pre-populate DB if empty -----
        if (taskDao.getAll().isEmpty()) {
            val sampleTasks = listOf(
                TaskEntity(
                    title = "Study for mobile app exam",
                    subtitle = "Due tomorrow",
                    tagsCsv = "SCHOOL,IMPORTANT"
                ),
                TaskEntity(
                    title = "Finish report assignment",
                    subtitle = "Due Friday",
                    tagsCsv = "SCHOOL"
                ),
                TaskEntity(
                    title = "Homework",
                    subtitle = "Due Saturday",
                    tagsCsv = "HOME"
                ),
                TaskEntity(
                    title = "Push Clarity app to GitHub",
                    subtitle = "Due today",
                    tagsCsv = "CODING,USN"
                )
            )
            // One bulk insert of the default tasks
            taskDao.insertAll(sampleTasks)
        }

        // ----- Load tasks from DB -----
        allTasks = taskDao.getAll()

        // ----- RecyclerView setup -----
        val recycler = view.findViewById<RecyclerView>(R.id.taskRecycler)
        recycler.layoutManager = LinearLayoutManager(requireContext())
        adapter = TaskAdapter(items = allTasks)
        recycler.adapter = adapter

        // ----- Filter chips (All / School / Important / Home) -----
        val filterGroup = view.findViewById<ChipGroup>(R.id.filterChipGroup)
        filterGroup.setOnCheckedStateChangeListener { _, checkedIds ->
            val id = checkedIds.firstOrNull()

            // Decide which subset of tasks to show
            val newList = when (id) {
                R.id.chipSchool ->
                    allTasks.filter { it.tagsCsv.contains("SCHOOL") }

                R.id.chipImportant ->
                    allTasks.filter { it.tagsCsv.contains("IMPORTANT") }

                R.id.chipHome ->
                    allTasks.filter { it.tagsCsv.contains("HOME") }

                else ->
                    allTasks // "All" or nothing selected
            }

            // Update the RecyclerView with the filtered list
            adapter.updateData(newList)
        }

        // ----- FAB (Add Task) -----
        // Creates a very simple new task and saves it to the DB.
        val addButton = view.findViewById<FloatingActionButton>(R.id.addTaskButton)
        addButton.setOnClickListener {
            // Create a simple new task
            val newTask = TaskEntity(
                title = "New task ${allTasks.size + 1}",
                subtitle = "Due someday",
                tagsCsv = "CUSTOM"
            )

            // Insert into DB
            taskDao.insert(newTask)

            // Reload tasks from DB
            allTasks = taskDao.getAll()

            // Update RecyclerView
            adapter.updateData(allTasks)

            Toast.makeText(requireContext(), "Task added", Toast.LENGTH_SHORT).show()
        }
    }
}