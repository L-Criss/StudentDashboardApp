package com.example.studentdashboardapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material.Surface
import androidx.compose.material.MaterialTheme
import com.example.studentdashboardapp.screens.*
import com.example.studentdashboardapp.ui.theme.StudentDashboardAppTheme

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            StudentDashboardAppTheme {

                Surface {

                    when (MainScreenHolder.current) {

                        "menu" -> MenuScreen()
                        "home" -> HomeScreen()
                        "containers" -> ContainersScreen()
                        "controls" -> ControlsScreen()
                        "advanced" -> AdvancedControlsScreen()
                    }
                }
            }
        }
    }
}