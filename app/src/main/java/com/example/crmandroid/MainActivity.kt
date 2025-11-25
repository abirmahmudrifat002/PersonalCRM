package com.example.crm



import androidx.navigation.compose.rememberNavController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable


import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.Text
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            val nav = rememberNavController()
            NavHost(navController = nav, startDestination = "login") {
                composable("login") {
                    LoginScreen(onLogin = {
                        nav.navigate("tickets") { popUpTo("login") { inclusive = true } }
                    })
                }
                composable("tickets") { TicketsScreen() }
            }
        }


    }
}

@Composable
fun Greeting(text: String) {
    Text(text = text)
}