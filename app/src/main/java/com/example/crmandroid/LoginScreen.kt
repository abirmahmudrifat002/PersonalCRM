package com.example.crmandroid

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel

@Composable
fun LoginScreen(onLogin: () -> Unit, vm: LoginViewModel = viewModel()) {
    var email by remember { mutableStateOf("") }
    var pass by remember { mutableStateOf("") }
    val state by vm.state.collectAsState()

    LaunchedEffect(state) {
        if (state is LoginViewModel.State.Success) onLogin()
    }

    Column(Modifier.padding(24.dp)) {
        Text("Sign in", style = MaterialTheme.typography.headlineMedium)
        Spacer(Modifier.height(12.dp))
        OutlinedTextField(email, { email = it }, label = { Text("Email") }, singleLine = true)
        Spacer(Modifier.height(8.dp))
        OutlinedTextField(pass, { pass = it }, label = { Text("Password") }, singleLine = true)
        Spacer(Modifier.height(16.dp))
        Button(
            onClick = { vm.login(email.trim(), pass) },
            enabled = state !is LoginViewModel.State.Loading
        ) {
            if (state is LoginViewModel.State.Loading)
                CircularProgressIndicator(strokeWidth = 2.dp, modifier = Modifier.size(18.dp))
            else Text("Login")
        }
        if (state is LoginViewModel.State.Error) {
            Spacer(Modifier.height(8.dp))
            Text((state as LoginViewModel.State.Error).msg, color = MaterialTheme.colorScheme.error)
        }
    }
}

