package sa.edu.iau.cshj.studyplanner.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import sa.edu.iau.cshj.studyplanner.StudyTask
import sa.edu.iau.cshj.studyplanner.sampleTasks
import sa.edu.iau.cshj.studyplanner.ui.theme.StudyPlannerTheme

data class PlannerUiState(
    val userName: String = "",
    val tasks: List<StudyTask> = emptyList()
)

@Composable
fun PlannerHomeScreen(
    uiState: PlannerUiState,
    onTaskClick: (Int) -> Unit,
    onDoneChange: (Int, Boolean) -> Unit,
    onAddTaskClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text(
            text = "Hello, ${uiState.userName}",
            style = MaterialTheme.typography.headlineMedium
        )
        Text(
            text = "${uiState.tasks.count { it.isDone }} of ${uiState.tasks.size} done",
            style = MaterialTheme.typography.bodyLarge
        )

        Button(onClick = onAddTaskClick) {
            Text("Add a task")
        }

        LazyColumn {
            items(uiState.tasks, key = { it.id }) { task ->
                TaskItem(
                    task = task,
                    onTaskClick = onTaskClick,
                    onDoneChange = onDoneChange
                )
            }
        }
    }
}

@Composable
fun PlannerHomeRoute(
    onTaskClick: (Int) -> Unit,
    onAddTaskClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val userName by rememberSaveable { mutableStateOf("Student") }
    var tasks by remember { mutableStateOf(sampleTasks) }

    PlannerHomeScreen(
        uiState = PlannerUiState(userName = userName, tasks = tasks),
        onTaskClick = onTaskClick,
        onDoneChange = { id, done ->
            tasks = tasks.map { if (it.id == id) it.copy(isDone = done) else it }
        },
        onAddTaskClick = onAddTaskClick,
        modifier = modifier
    )
}

@Preview(showBackground = true, name = "Home - five tasks")
@Composable
private fun PlannerHomeScreenPreview() {
    StudyPlannerTheme {
        PlannerHomeScreen(
            uiState = PlannerUiState(userName = "Student", tasks = sampleTasks.take(5)),
            onTaskClick = {},
            onDoneChange = { _, _ -> },
            onAddTaskClick = {}
        )
    }
}

