package com.example.crmandroid

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class LoginViewModel(app: Application) : AndroidViewModel(app) {
    private val repo = LoginRepository(Api.service, TokenStore(app))

    sealed interface State {
        data object Idle : State
        data object Loading : State
        data object Success : State
        data class Error(val msg: String) : State
    }

    private val _state = MutableStateFlow<State>(State.Idle)
    val state: StateFlow<State> = _state

    fun login(email: String, password: String) {
        _state.value = State.Loading
        viewModelScope.launch {
            repo.login(email, password)
                .onSuccess { _state.value = State.Success }
                .onFailure { _state.value = State.Error(it.message ?: "Login failed") }
        }
    }
}
