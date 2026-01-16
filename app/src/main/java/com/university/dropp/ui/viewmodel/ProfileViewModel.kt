package com.university.dropp.ui.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.university.dropp.data.model.User
import com.university.dropp.data.repository.AuthRepository
import kotlinx.coroutines.launch

class ProfileViewModel : ViewModel() {
    private val repository = AuthRepository()

    private val _user = MutableLiveData<User?>()
    val user: LiveData<User?> = _user

    private val _loading = MutableLiveData<Boolean>()
    val loading: LiveData<Boolean> = _loading

    fun loadUserData() {
        viewModelScope.launch {
            _loading.value = true
            val currentUser = repository.getCurrentUser()
            if (currentUser != null) {
                val userData = repository.getUserData(currentUser.uid)
                if (userData != null) {
                    _user.value = User(
                        name = userData["name"] as? String ?: "",
                        email = userData["email"] as? String ?: ""
                    )
                }
            }
            _loading.value = false
        }
    }

    fun logout() {
        repository.logout()
    }
}