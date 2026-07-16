package com.example.project1_anmp.view

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.lifecycle.Observer
import androidx.lifecycle.ViewModelProvider
import androidx.navigation.findNavController
import com.example.project1_anmp.R
import com.example.project1_anmp.databinding.FragmentEditHabitBinding
import com.example.project1_anmp.databinding.FragmentNewHabitBinding
import com.example.project1_anmp.model.Habit
import com.example.project1_anmp.viewmodel.DetailHabitViewModel


class EditHabitFragment : Fragment() {
    private lateinit var binding: FragmentEditHabitBinding
    private lateinit var viewModel: DetailHabitViewModel

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        binding = FragmentEditHabitBinding.inflate(inflater, container, false)
        return binding.root
    }
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {

        super.onViewCreated(view, savedInstanceState)
        viewModel = ViewModelProvider(this).get(DetailHabitViewModel::class.java)
        binding.textView3.text = "Edit habit"
        binding.btnCreate.text = "Save Changes"
        val uuid = EditHabitFragmentArgs.fromBundle(requireArguments()).uuid
        viewModel.fetch(uuid)
        observeViewModel()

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
                    Toast.makeText(context, "Goal must be a positive number!", Toast.LENGTH_SHORT)
                        .show()
                } else {
                    val habit = Habit()
                    habit.name = name
                    habit.description = description
                    habit.goal = goal
                    habit.unit = unit
                    habit.iconName = iconName
                    viewModel.update(habit)
                    Toast.makeText(context, "Habit Updated!", Toast.LENGTH_SHORT).show()
                    it.findNavController().popBackStack()
                }
            }
        }

    }
    fun observeViewModel() {
        viewModel.habitLD.observe(viewLifecycleOwner, Observer {
            binding.habit = it
        })
    }

}
