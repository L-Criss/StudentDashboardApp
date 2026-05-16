package com.example.studentdashboardapp.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.studentdashboardapp.MainScreenHolder

@Composable
fun MenuScreen() {

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.Center
    ) {

        Text("Student Dashboard Menu", style = MaterialTheme.typography.h6)

        Spacer(modifier = Modifier.height(20.dp))

        Button(
            onClick = { MainScreenHolder.current = "home" },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Home Screen")
        }

        Spacer(modifier = Modifier.height(10.dp))

        Button(
            onClick = { MainScreenHolder.current = "containers" },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Containers Screen")
        }

        Spacer(modifier = Modifier.height(10.dp))

        Button(
            onClick = { MainScreenHolder.current = "controls" },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Controls Screen")
        }

        Spacer(modifier = Modifier.height(10.dp))

        Button(
            onClick = { MainScreenHolder.current = "advanced" },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Advanced Screen")
        }
    }
}