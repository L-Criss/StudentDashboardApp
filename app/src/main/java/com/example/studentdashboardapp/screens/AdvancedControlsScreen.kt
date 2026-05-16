package com.example.studentdashboardapp.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.studentdashboardapp.MainScreenHolder

@Composable
fun AdvancedControlsScreen() {

    var showDialog by remember { mutableStateOf(false) }
    var text by remember { mutableStateOf("") }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {

        Column {

            Text("Advanced Controls")

            Spacer(modifier = Modifier.height(16.dp))

            Button(onClick = { showDialog = true }) {
                Text("Show Dialog")
            }

            Spacer(modifier = Modifier.height(16.dp))

            OutlinedTextField(
                value = text,
                onValueChange = { text = it },
                label = { Text("Enter text") }
            )
        }

        // ALERT DIALOG
        if (showDialog) {

            AlertDialog(
                onDismissRequest = { showDialog = false },
                confirmButton = {
                    Button(onClick = { showDialog = false }) {
                        Text("OK")
                    }
                },
                title = { Text("Dialog") },
                text = { Text("This is an AlertDialog example") }
            )
        }

        // BOTÓN ABAJO IZQUIERDA
        Button(
            onClick = { MainScreenHolder.current = "menu" },
            modifier = Modifier
                .align(Alignment.BottomStart)
                .padding(16.dp)
        ) {
            Text("Back to Menu")
        }
    }
}