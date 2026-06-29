package com.example.project1_anmp.view

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.lifecycle.Observer
import androidx.lifecycle.ViewModelProvider
import com.example.project1_anmp.R
import com.example.project1_anmp.databinding.FragmentNewHabitBinding
import com.example.project1_anmp.viewmodel.DetailHabitViewModel


class EditHabitFragment : Fragment() {
    private lateinit var binding: FragmentNewHabitBinding
    private lateinit var viewModel: DetailHabitViewModel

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
        binding.textView3.text = "Edit habit"
        binding.btnCreate.text = "Save Changes"
        val uuid = EditHabitFragmentArgs.fromBundle(requireArguments()).uuid
        viewModel.fetch(uuid)
        observeViewModel()

    }
    fun observeViewModel() {
        viewModel.habitLD.observe(viewLifecycleOwner, Observer {
            binding.txtHabit.setText(it.name)
            binding.txtGoal.setText(it.goal)
            binding.txtUnit.setText(it.unit)
            binding.txtDescription.setText(it.description)
        })
    }

}