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

data class PlannerUiState(
    val greeting: String = "Welcome to your Study Planner!",
    val totalTasks: Int = 7,
    val completedTasks: Int = 0
)

@Composable
fun PlannerHomeScreen(
    uiState: PlannerUiState,
    onMarkProgress: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text(
            text = uiState.greeting,
            style = MaterialTheme.typography.headlineSmall
        )
        Text(
            text = "Progress: ${uiState.completedTasks} of ${uiState.totalTasks} done",
            style = MaterialTheme.typography.bodyLarge
        )
        Button(
            onClick = onMarkProgress,
            enabled = uiState.completedTasks < uiState.totalTasks
        ) {
            Text(
                if (uiState.completedTasks < uiState.totalTasks)
                    "Mark one task done"
                else
                    "All tasks completed"
            )
        }
    }
}

@Composable
fun PlannerHomeRoute() {
    var uiState by remember {
        mutableStateOf(PlannerUiState())
    }

    PlannerHomeScreen(
        uiState = uiState,
        onMarkProgress = {
            if (uiState.completedTasks < uiState.totalTasks) {
                uiState = uiState.copy(
                    completedTasks = uiState.completedTasks + 1
                )
            }
        }
    )
}

@Preview(showBackground = true, name = "Nothing completed")
@Composable
private fun PlannerHomePreviewEmpty() {
    MaterialTheme {
        PlannerHomeScreen(
            uiState = PlannerUiState(
                greeting = "Welcome to your Study Planner!",
                totalTasks = 7,
                completedTasks = 0
            ),
            onMarkProgress = {}
        )
    }
}

@Preview(showBackground = true, name = "All tasks completed")
@Composable
private fun PlannerHomePreviewComplete() {
    MaterialTheme {
        PlannerHomeScreen(
            uiState = PlannerUiState(
                greeting = "Welcome to your Study Planner!",
                totalTasks = 7,
                completedTasks = 7
            ),
            onMarkProgress = {}
        )
    }
}
