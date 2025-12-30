package com.example.flowhomework

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.flowhomework.presentation.FlowScreen
import com.example.flowhomework.ui.theme.FlowhomeworkTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            FlowhomeworkTheme {
                FlowScreen()
            }
        }
    }
}