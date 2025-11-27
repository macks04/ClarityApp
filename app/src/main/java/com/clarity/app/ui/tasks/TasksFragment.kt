package com.clarity.app.ui.tasks

import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.clarity.app.R
import com.google.android.material.appbar.MaterialToolbar
import com.google.android.material.chip.ChipGroup
import com.google.android.material.floatingactionbutton.FloatingActionButton

class TasksFragment : Fragment(R.layout.fragment_tasks) {

    private lateinit var adapter: TaskAdapter
    private lateinit var sampleTasks: List<Task>

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // Toolbar
        val toolbar = activity?.findViewById<MaterialToolbar>(R.id.taskToolbar)
        toolbar?.setOnMenuItemClickListener { item ->
            if (item.itemId == R.id.action_search) {
                Toast.makeText(requireContext(), "Search clicked", Toast.LENGTH_SHORT).show()
                true
            } else false
        }

        // RecyclerView
        val recycler = view.findViewById<RecyclerView>(R.id.taskRecycler)
        recycler.layoutManager = LinearLayoutManager(requireContext())

        // Tasks (ALL lowercase tags)
        sampleTasks = listOf(
            Task("Study for mobile app exam", "Due tomorrow", listOf("school", "important")),
            Task("Finish report assignment", "Due Friday", listOf("school")),
            Task("Homework", "Due Saturday", listOf("home")),
            Task("Push Clarity app to GitHub", "Due today", listOf("coding", "usn"))
        )

        adapter = TaskAdapter(sampleTasks)
        recycler.adapter = adapter

        // Filtering
        val filterGroup = view.findViewById<ChipGroup>(R.id.filterChipGroup)
        filterGroup.setOnCheckedStateChangeListener { _, checkedIds ->

            val id = checkedIds.firstOrNull()

            val newList = when (id) {
                R.id.chipSchool -> sampleTasks.filter { "school" in it.tags }
                R.id.chipImportant -> sampleTasks.filter { "important" in it.tags }
                R.id.chipHome -> sampleTasks.filter { "home" in it.tags }
                else -> sampleTasks
            }

            adapter.updateData(newList)
        }

        // FAB
        val addButton = view.findViewById<FloatingActionButton>(R.id.addTaskButton)
        addButton.setOnClickListener {
            Toast.makeText(requireContext(), "Add Task clicked", Toast.LENGTH_SHORT).show()
        }
    }
}
