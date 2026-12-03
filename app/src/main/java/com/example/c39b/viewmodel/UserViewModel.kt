package com.example.c39b.viewmodel

import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.example.c39b.model.UserModel
import com.example.c39b.repo.UserRepo

class UserViewModel(val userRepo: UserRepo) : ViewModel() {

    private val _loading = MutableLiveData<Boolean>()
    val loading: MutableLiveData<Boolean> get() = _loading

    private val _users = MutableLiveData<UserModel?>()
    val users: MutableLiveData<UserModel?> get() = _users

    private val _allUsers = MutableLiveData<List<UserModel>?>()
    val allUsers: MutableLiveData<List<UserModel>?> get() = _allUsers


    fun login(
        email: String, password: String,
        callback: (Boolean, String) -> Unit
    ) {
        _loading.postValue(true)
        try {
            userRepo.login(email, password) { success, msg ->
                callback(success, msg)
            }
        } finally {
            _loading.postValue(false)
        }

    }

    //authentication
    fun register(
        email: String, password: String,
        callback: (Boolean, String, String) -> Unit
    ) {
        _loading.postValue(true)
        try {
            userRepo.register(email, password) {
                success, msg, userID ->
                callback(success, msg, userID)
            }
        } finally {
            _loading.postValue(false)
        }
    }

    //database
    fun addUserToDatabase(
        id: String, model: UserModel,
        callback: (Boolean, String) -> Unit
    ) {
    }

    fun editProfile(
        userId: String, model: UserModel,
        callback: (Boolean, String) -> Unit
    ) {
    }

    fun deleteUser(
        userId: String,
        callback: (Boolean, String) -> Unit
    ) {
    }

    fun getUserById(
        id: String,
        callback: (Boolean, String, UserModel?) -> Unit
    ) {
    }

    fun getAllUser(
        callback: (
            Boolean,
            String, List<UserModel>?
        ) -> Unit
    ) {
    }

    fun logout(callback: (Boolean, String) -> Unit) {

    }


    fun forgetPassword(
        email: String,
        callback: (Boolean, String) -> Unit
    ) {

    }


}