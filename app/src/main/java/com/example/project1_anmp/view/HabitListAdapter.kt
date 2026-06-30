package com.example.project1_anmp.view

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.lifecycle.ViewModelProvider
import androidx.navigation.Navigation
import androidx.navigation.findNavController
import androidx.recyclerview.widget.RecyclerView
import com.example.project1_anmp.R
import com.example.project1_anmp.viewmodel.HabitViewModel
import com.example.project1_anmp.databinding.HabitCardBinding
import com.example.project1_anmp.model.Habit
import com.example.project1_anmp.viewmodel.DetailHabitViewModel
import kotlin.text.get

class HabitListAdapter(
    val habits: ArrayList<Habit>,
    private val viewModel: HabitViewModel) : RecyclerView.Adapter<HabitListAdapter.HabitViewHolder>(), HabitListListener {
    class HabitViewHolder(var binding: HabitCardBinding) :
        RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): HabitViewHolder {
        val binding = HabitCardBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return HabitViewHolder(binding)
    }

    override fun onBindViewHolder(holder: HabitViewHolder, position: Int) {
        holder.binding.habit = habits[position]
        holder.binding.listener = this


//        holder.binding.txtName.text = habit.name
//        holder.binding.txtDesc.text = habit.description
//
//        if (habit.unit == "") {
//            holder.binding.txtProgress.text = habit.progress.toString() + " / " + habit.goal.toString()
//        } else {
//            holder.binding.txtProgress.text = habit.progress.toString() + " / " + habit.goal.toString() + " " + habit.unit
//        }
//
//        holder.binding.progressBar.max = habit.goal
//        holder.binding.progressBar.progress = habit.progress
//
//        if (habit.progress >= habit.goal) {
//            holder.binding.txtStatus.text = "Completed"
//            holder.binding.btnPlus.isEnabled = false
//        } else {
//            holder.binding.txtStatus.text = "In Progress"
//            holder.binding.btnPlus.isEnabled = true
//        }
//
//        if (habit.progress > 0) {
//            holder.binding.btnMinus.isEnabled = true
//        } else {
//            holder.binding.btnMinus.isEnabled = false
//        }
//
//        val iconRes = getIconRes(habit.iconName)
//        holder.binding.imageView3.setImageResource(iconRes)

//        holder.binding.btnPlus.setOnClickListener {
//            viewModel.incrementProgress(habit.id)
//        }
//
//        holder.binding.btnMinus.setOnClickListener {
//            viewModel.decrementProgress(habit.id)
//        }
//        holder.binding.txtName.setOnClickListener {
//            val action = DashboardFragmentDirections.actionEditTodoFragment(habits[position].uuid)
//                    it.findNavController().navigate(action)
//        }



    }
    override fun onClick(v: View) {
        val uuid = v.tag.toString().toInt()
        val action = DashboardFragmentDirections.actionEditTodoFragment(uuid)
        Navigation.findNavController(v).navigate(action)
    }

    override fun onAdd(v: View) {
        val uuid = v.tag.toString().toInt()
        viewModel.Add(uuid)
    }

    override fun onSub(v: View) {
        val uuid = v.tag.toString().toInt()
        viewModel.Sub(uuid)
    }

    override fun getItemCount(): Int {return habits.size}

    fun updateHabitList(newHabits: List<Habit>) {
        habits.clear()
        habits.addAll(habits)
        notifyDataSetChanged()
    }




}

