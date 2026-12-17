package sa.edu.iau.cshj.studyplanner.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import sa.edu.iau.cshj.studyplanner.ui.theme.StudyPlannerTheme

// P1.3 — UI state: one immutable data class, all val, all with defaults.
data class PlannerUiState(
    val userName: String = "",
    val totalTasks: Int = 0,
    val doneTasks: Int = 0
)

// P1.4 — Stateless screen: data in, event out, modifier last with a default.
@Composable
fun PlannerHomeScreen(
    uiState: PlannerUiState,
    onMarkDoneClick: () -> Unit,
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
            text = "${uiState.doneTasks} of ${uiState.totalTasks} done",
            style = MaterialTheme.typography.bodyLarge
        )
        Button(
            onClick = onMarkDoneClick,
            enabled = uiState.doneTasks < uiState.totalTasks
        ) {
            Text("Mark one done")
        }
    }
}

// P1.6 — The Route owns the state and makes a NEW state with copy.
@Composable
fun PlannerHomeRoute(modifier: Modifier = Modifier) {
    var uiState by remember {
        mutableStateOf(PlannerUiState(userName = "Student", totalTasks = 7, doneTasks = 3))
    }

    PlannerHomeScreen(
        uiState = uiState,                          // state flows DOWN
        onMarkDoneClick = {                         // events flow UP
            uiState = uiState.copy(doneTasks = uiState.doneTasks + 1)
        },
        modifier = modifier
    )
}

// P1.5 — Preview 1: nothing done yet
@Preview(showBackground = true, name = "Nothing done yet")
@Composable
private fun PlannerHomeNothingDonePreview() {
    StudyPlannerTheme {
        PlannerHomeScreen(
            uiState = PlannerUiState(userName = "Student", totalTasks = 7, doneTasks = 0),
            onMarkDoneClick = {}
        )
    }
}

// P1.5 — Preview 2: everything done (button switches off)
@Preview(showBackground = true, name = "Everything done")
@Composable
private fun PlannerHomeAllDonePreview() {
    StudyPlannerTheme {
        PlannerHomeScreen(
            uiState = PlannerUiState(userName = "Student", totalTasks = 7, doneTasks = 7),
            onMarkDoneClick = {}
        )
    }
}
