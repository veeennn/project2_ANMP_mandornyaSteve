package com.example.project1_anmp.viewmodel

import android.app.Application
import android.content.Context
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.MutableLiveData
import buildDb
import com.example.project1_anmp.model.Habit
import com.example.project1_anmp.model.HabitDatabase
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.launch
import kotlin.coroutines.CoroutineContext

class HabitViewModel(application: Application) : AndroidViewModel(application), CoroutineScope {
    val habitsLD = MutableLiveData<List<Habit>>()

    private var job = Job()
    override val coroutineContext: CoroutineContext
        get() = job + Dispatchers.IO

    fun refresh() {
        launch{
            val db = buildDb(getApplication())
            habitsLD.postValue(db.habitDao().selectAllHabit())
        }

    }
    fun ClearTask(habit: Habit){
        launch {
            val db = buildDb(getApplication())
            db.habitDao().deleteHabit(habit)
            habitsLD.postValue(db.habitDao().selectAllHabit())
        }
    }
    fun Add(uuid: Int){
        launch {
            val db = buildDb(getApplication())
            val habit = db.habitDao().selectHabit(uuid)
            if(habit.progress < habit.goal){
                habit.progress += 1
            }
            db.habitDao().updateHabit(habit)
            habitsLD.postValue(db.habitDao().selectAllHabit())
        }

    }
    fun Sub(uuid: Int){
        launch {
            val db = buildDb(getApplication())
            val habit = db.habitDao().selectHabit(uuid)
            if(habit.progress > 0)
            {
                habit.progress -= 1
            }
            db.habitDao().updateHabit(habit)
            habitsLD.postValue(db.habitDao().selectAllHabit())
        }

    }

//    private fun getNextId(): Int {
//        val habits = habitsLD.value
//        if (habits == null || habits.isEmpty()) {
//            return 1
//        }
//        return habits.size + 1
//    }
//
//    fun addHabit(habit: Habit) {
//        refresh()
//        var habits = habitsLD.value
//
//        if (habits == null) {
//            habits = arrayListOf()
//        }
//
//        habit.id = getNextId()
//        habits.add(habit)
//
//        saveHabits(habits)
//        refresh()
//    }
//
//    fun incrementProgress(habitId: Int) {
//        val habits = habitsLD.value
//        if (habits != null) {
//            for (habit in habits) {
//                if (habit.id == habitId) {
//                    if (habit.progress < habit.goal) {
//                        habit.progress += 1
//                        saveHabits(habits)
//                        refresh()
//                    }
//                    break
//                }
//            }
//        }
//    }
//
//    fun decrementProgress(habitId: Int) {
//        val habits = habitsLD.value
//        if (habits != null) {
//            for (habit in habits) {
//                if (habit.id == habitId) {
//                    if (habit.progress > 0) {
//                        habit.progress -= 1
//                        saveHabits(habits)
//                        refresh()
//                    }
//                    break
//                }
//            }
//        }
//    }
}
