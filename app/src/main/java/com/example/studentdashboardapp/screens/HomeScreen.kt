package com.example.studentdashboardapp.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.studentdashboardapp.MainScreenHolder

@Composable
fun HomeScreen() {

    Scaffold(

        topBar = {
            TopAppBar(
                title = { Text("Student Dashboard") }
            )
        },

        floatingActionButton = {
            FloatingActionButton(onClick = { }) {
                Icon(
                    imageVector = Icons.Default.Add,
                    contentDescription = "Add"
                )
            }
        }

    ) { paddingValues ->

        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
        ) {

            // CONTENIDO PRINCIPAL
            Column(
                modifier = Modifier
                    .padding(16.dp)
            ) {

                Text("Welcome Student!")

                Spacer(modifier = Modifier.height(16.dp))

                Card(elevation = 8.dp) {

                    Column(modifier = Modifier.padding(16.dp)) {
                        Text("Current Course")
                        Text("Mobile Development")
                    }
                }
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
}