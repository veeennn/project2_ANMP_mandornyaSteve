package com.example.project1_anmp.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.MutableLiveData
import com.example.project1_anmp.model.User
import com.example.project1_anmp.model.UserDatabase
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.launch
import kotlin.coroutines.CoroutineContext

class UserViewModel(application: Application)
    : AndroidViewModel(application), CoroutineScope {

    private val job = Job()

    val userLD = MutableLiveData<User?>()

    fun login(username: String, password: String) {
        launch {
            val db = UserDatabase(getApplication())
            userLD.postValue(
                db.userDao().login(username, password)
            )
        }
    }

    fun addUser(user: User) {
        launch {
            val db = UserDatabase(getApplication())
            db.userDao().insertAll(user)
        }
    }
    fun populateUser() {
        launch {
            val db = UserDatabase(getApplication())

            db.userDao().insertAll(
                User("student", "123")
            )
        }
    }

    override val coroutineContext: CoroutineContext
        get() = job + Dispatchers.IO
}