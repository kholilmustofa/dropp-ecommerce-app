package com.university.dropp.ui.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.google.firebase.auth.FirebaseUser
import com.university.dropp.data.repository.AuthRepository
import kotlinx.coroutines.launch

class AuthViewModel : ViewModel() {
    private val repository = AuthRepository()

    private val _loginState = MutableLiveData<Result<FirebaseUser>>()
    val loginState: LiveData<Result<FirebaseUser>> = _loginState

    private val _registerState = MutableLiveData<Result<FirebaseUser>>()
    val registerState: LiveData<Result<FirebaseUser>> = _registerState

    fun login(email: String, password: String) {
        viewModelScope.launch {
            _loginState.value = repository.login(email, password)
        }
    }

    fun register(email: String, password: String, name: String) {
        viewModelScope.launch {
            _registerState.value = repository.register(email, password, name)
        }
    }

    fun getCurrentUser() = repository.getCurrentUser()

    fun logout() = repository.logout()
}