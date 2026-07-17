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

    override fun onClick(v: android.view.View) {
        val uuid = v.tag as? Int
        uuid?.let {
            val action = DashboardFragmentDirections.actionEditTodoFragment(it)
            v.findNavController().navigate(action)
        }
    }

    override fun onAdd(v: android.view.View) {
        val uuid = v.tag as? Int
        val habit = habits.find { it.uuid == uuid }
        habit?.let {
            if (it.progress < it.goal) {
                it.progress += 1
                viewModel.updateHabit(it)
            }
        }
    }

    override fun onSub(v: android.view.View) {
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

    // getIconRes is handled by BindingAdapter now


}

