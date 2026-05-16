import androidx.compose.foundation.layout.Column
import androidx.compose.material.Card
import androidx.compose.material.Text
import androidx.compose.runtime.Composable

@Composable
fun CourseCard(title: String, progress: Int) {
    Card {
        Column {
            Text(title)
            Text("Progress: $progress%")
        }
    }
}