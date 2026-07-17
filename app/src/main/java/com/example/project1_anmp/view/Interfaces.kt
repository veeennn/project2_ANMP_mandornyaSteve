package com.example.project1_anmp.view

import android.view.View
import com.example.project1_anmp.model.Habit

interface HabitListListener{
    fun onClick(v: View)
    fun onAdd(v: View)
    fun onSub(v: View)
}
