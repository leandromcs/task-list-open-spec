package com.example.todolistopenspec

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.navigation.compose.rememberNavController
import com.example.todolistopenspec.presentation.navigation.NavGraph
import com.example.todolistopenspec.ui.theme.ToDoListOpenSpecTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ToDoListOpenSpecTheme {
                NavGraph(navController = rememberNavController())
            }
        }
    }
}
