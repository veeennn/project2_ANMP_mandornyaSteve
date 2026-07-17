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
    private val iconOptions = listOf("Water", "Exercise", "Book", "Meditation")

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

        val spinnerAdapter = android.widget.ArrayAdapter(requireContext(), android.R.layout.simple_spinner_item, iconOptions)
        spinnerAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        binding.spinnerIcon.adapter = spinnerAdapter

        binding.btnCreate.setOnClickListener {
            val currentHabit = binding.habit
            if (currentHabit != null) {
                currentHabit.iconName = binding.spinnerIcon.selectedItem?.toString() ?: "Star"
                if (currentHabit.name.isEmpty()) {
                    Toast.makeText(context, "Name is required!", Toast.LENGTH_SHORT).show()
                } else if (currentHabit.description.isEmpty()) {
                    Toast.makeText(context, "Description is required!", Toast.LENGTH_SHORT).show()
                } else if (currentHabit.goal <= 0) {
                    Toast.makeText(context, "Goal must be a positive number!", Toast.LENGTH_SHORT).show()
                } else {
                    viewModel.update(currentHabit)
                    Toast.makeText(context, "Habit Updated!", Toast.LENGTH_SHORT).show()
                    it.findNavController().popBackStack()
                }
            }
        }

    }
    fun observeViewModel() {
        viewModel.habitLD.observe(viewLifecycleOwner, Observer {
            binding.habit = it
            // Set spinner selection to match the habit's iconName
            val iconIndex = iconOptions.indexOf(it.iconName)
            if (iconIndex >= 0) {
                binding.spinnerIcon.setSelection(iconIndex)
            }
        })
    }

}
