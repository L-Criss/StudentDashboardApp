package com.example.studentdashboardapp.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.material.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.studentdashboardapp.MainScreenHolder

@Composable
fun ContainersScreen() {

    Box(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {

        Column(
            modifier = Modifier.fillMaxSize()
        ) {

            Text(
                text = "My Courses Dashboard",
                style = MaterialTheme.typography.h6
            )

            Spacer(modifier = Modifier.height(16.dp))

            // 🔹 CURSOS DESTACADOS (LazyRow)
            Text("Featured Courses")

            LazyRow {

                items(5) { index ->

                    Card(
                        modifier = Modifier
                            .padding(8.dp)
                            .size(width = 140.dp, height = 100.dp)
                    ) {

                        Column(
                            modifier = Modifier.padding(8.dp)
                        ) {
                            Text("Course ${index + 1}")
                            Text("Progress: ${(50 + index * 10)}%")
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // LISTA DE CURSOS (LazyColumn)
            Text("All Courses")

            LazyColumn(
                modifier = Modifier.height(250.dp)
            ) {

                items(8) { index ->

                    Card(
                        modifier = Modifier
                            .padding(6.dp)
                            .fillMaxWidth()
                    ) {

                        Column(
                            modifier = Modifier.padding(12.dp)
                        ) {

                            Text("Course ${index + 1}")
                            Text("Teacher: Prof. Smith")
                            Text("Status: Active")
                        }
                    }
                }
            }
        }

        // BACK MENU
        Button(
            onClick = { MainScreenHolder.current = "menu" },
            modifier = Modifier
                .align(Alignment.BottomStart)
                .padding(16.dp)
        ) {
            Text("Back to Dashboard")
        }
    }
}