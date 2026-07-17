package com.example.project1_anmp.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.MutableLiveData
import buildDb
import com.example.project1_anmp.model.Habit
import com.example.project1_anmp.model.HabitDatabase
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.launch
import kotlin.coroutines.CoroutineContext

class DetailHabitViewModel (application: Application)
    : AndroidViewModel(application), CoroutineScope {
    private val job = Job()
    val habitLD = MutableLiveData<Habit>()

    fun addHabit(list:List<Habit>){
        launch{
            val db = buildDb(getApplication())
            db.habitDao().insertAll(*list.toTypedArray())

        }

    }
    fun update(habit: Habit) {
        launch {
            val db = buildDb(getApplication())
            db.habitDao().updateHabit(habit)
        }
    }
    override val coroutineContext: CoroutineContext
        get() = job + Dispatchers.IO
    fun fetch(uuid:Int) {
        launch {
            val db = buildDb(getApplication())
            habitLD.postValue(db.habitDao().selectHabit(uuid))
        }
    }

}