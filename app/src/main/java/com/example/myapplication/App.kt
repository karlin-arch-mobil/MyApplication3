package com.example.myapplication

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import com.example.myapplication.navigation.AppNavigation

@Composable
fun App() {
    MaterialTheme {
        Surface {
            AppNavigation()
        }
    }
}