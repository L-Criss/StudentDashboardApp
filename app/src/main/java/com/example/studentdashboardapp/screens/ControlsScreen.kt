package com.example.studentdashboardapp.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.studentdashboardapp.MainScreenHolder

@Composable
fun ControlsScreen() {

    var checked by remember { mutableStateOf(false) }
    var sliderValue by remember { mutableStateOf(0f) }
    var switchState by remember { mutableStateOf(false) }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {

        // CONTENIDO PRINCIPAL
        Column {

            Text("Controls Demo")

            Spacer(modifier = Modifier.height(16.dp))

            Checkbox(
                checked = checked,
                onCheckedChange = { checked = it }
            )

            Spacer(modifier = Modifier.height(8.dp))

            Switch(
                checked = switchState,
                onCheckedChange = { switchState = it }
            )

            Spacer(modifier = Modifier.height(8.dp))

            Slider(
                value = sliderValue,
                onValueChange = { sliderValue = it },
                valueRange = 0f..100f
            )

            Text("Progress: ${sliderValue.toInt()}%")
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