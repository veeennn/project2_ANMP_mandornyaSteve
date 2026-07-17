package com.example.project1_anmp.view

import android.util.Log
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.navigation.findNavController
import androidx.recyclerview.widget.RecyclerView
import com.example.project1_anmp.R
import com.example.project1_anmp.viewmodel.HabitViewModel
import com.example.project1_anmp.databinding.HabitCardBinding
import com.example.project1_anmp.model.Habit
import android.view.View
import kotlin.text.get

class HabitListAdapter(
    val habits: ArrayList<Habit>,
    val viewModel: HabitViewModel
) : RecyclerView.Adapter<HabitListAdapter.HabitViewHolder>(), HabitListListener {
    class HabitViewHolder(var binding: HabitCardBinding) :
        RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): HabitViewHolder {
        val binding = HabitCardBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return HabitViewHolder(binding)
    }

    override fun onBindViewHolder(holder: HabitViewHolder, position: Int) {
        val habit = habits[position]
        Log.d("Adapter", "Binding position $position")
        holder.binding.habit = habit
        holder.binding.listener = this
    }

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


    override fun onClick(v: View) {
        val uuid = v.tag as? Int
        uuid?.let {
            val action = DashboardFragmentDirections.actionEditTodoFragment(it)
            v.findNavController().navigate(action)
        }
    }

    override fun onAdd(v: View) {
        val uuid = v.tag as? Int
        val habit = habits.find { it.uuid == uuid }
        habit?.let {
            if (it.progress < it.goal) {
                it.progress += 1
                viewModel.updateHabit(it)
            }
        }
    }

    override fun onSub(v: View) {
        val uuid = v.tag as? Int
        val habit = habits.find { it.uuid == uuid }
        habit?.let {
            if (it.progress > 0) {
                it.progress -= 1
                viewModel.updateHabit(it)
            }
        }
    }

    override fun getItemCount(): Int {return habits.size}

    fun updateHabitList(newHabits: List<Habit>) {
        habits.clear()
        habits.addAll(newHabits)
        notifyDataSetChanged()
    }
}

