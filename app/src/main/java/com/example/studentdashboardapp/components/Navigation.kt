
import androidx.compose.foundation.layout.Column
import androidx.compose.material.Button
import androidx.compose.material.Text
import androidx.compose.runtime.Composable

@Composable
fun NavigationMenu(onSelect: (String) -> Unit) {

    Column {

        Button(onClick = { onSelect("home") }) {
            Text("Home")
        }

        Button(onClick = { onSelect("containers") }) {
            Text("Containers")
        }
    }
}