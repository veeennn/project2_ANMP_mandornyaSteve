package com.example.project1_anmp.view

import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Toast
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.lifecycle.ViewModelProvider
import androidx.navigation.Navigation
import androidx.navigation.findNavController
import com.example.project1_anmp.R
import com.example.project1_anmp.viewmodel.HabitViewModel
import com.example.project1_anmp.databinding.FragmentNewHabitBinding
import com.example.project1_anmp.model.Habit
import com.example.project1_anmp.viewmodel.DetailHabitViewModel

class NewHabitFragment : Fragment() {
    private lateinit var binding: FragmentNewHabitBinding
    private lateinit var viewModel: DetailHabitViewModel

    private val iconOptions = listOf("Water", "Exercise", "Book", "Meditation")

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        binding = FragmentNewHabitBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        viewModel = ViewModelProvider(this).get(DetailHabitViewModel::class.java)

        val spinnerAdapter = ArrayAdapter(requireContext(), android.R.layout.simple_spinner_item, iconOptions)
        spinnerAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        binding.spinnerIcon.adapter = spinnerAdapter

        binding.btnCreate.setOnClickListener {
            val name = binding.txtHabit.text.toString()
            val description = binding.txtDescription.text.toString()
            val goalStr = binding.txtGoal.text.toString()
            val unit = binding.txtUnit.text.toString()
            val iconName = binding.spinnerIcon.selectedItem.toString()

            if (name == "") {
                Toast.makeText(context, "`Model.kt` name is required!", Toast.LENGTH_SHORT).show()
            } else if (description == "") {
                Toast.makeText(context, "Description is required!", Toast.LENGTH_SHORT).show()
            } else if (goalStr == "") {
                Toast.makeText(context, "Goal is required!", Toast.LENGTH_SHORT).show()
            } else {
                val goal = Integer.parseInt(goalStr)
                if (goal <= 0) {
                    Toast.makeText(context, "Goal must be a positive number!", Toast.LENGTH_SHORT).show()
                } else {
                    val habit = Habit()
                    habit.name = name
                    habit.description = description
                    habit.goal = goal
                    habit.unit = unit
                    habit.iconName = iconName

                    val list = listOf(habit)
                    viewModel.addHabit(list)
                    Toast.makeText(context, "Habit created!", Toast.LENGTH_SHORT).show()
                    it.findNavController().popBackStack()
                }
            }
        }
    }
}