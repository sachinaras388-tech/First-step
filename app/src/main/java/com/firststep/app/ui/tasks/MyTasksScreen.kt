package com.firststep.app.ui.tasks

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRow
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.firststep.app.data.tasks.TaskStatus

private val myTaskTabs = listOf("Active", "Submitted", "Completed")

@Composable
fun MyTasksScreen(
    viewModel: TaskViewModel,
    onTaskSelected: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    val state by viewModel.uiState.collectAsState()
    var selectedTab by rememberSaveable { mutableIntStateOf(0) }

    LaunchedEffect(Unit) {
        viewModel.startObservingTasks()
    }

    val desiredStatus = when (selectedTab) {
        0 -> TaskStatus.ACCEPTED
        1 -> TaskStatus.SUBMITTED
        else -> TaskStatus.COMPLETED
    }
    val tasks = state.myTasks.filter { it.status == desiredStatus }

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp, vertical = 12.dp)
    ) {
        Text("My Tasks 🗂️", style = MaterialTheme.typography.headlineLarge)
        Text(
            "Your task journey, all in one place.",
            modifier = Modifier.padding(top = 4.dp, bottom = 12.dp),
            style = MaterialTheme.typography.bodyMedium
        )
        TabRow(selectedTabIndex = selectedTab) {
            myTaskTabs.forEachIndexed { index, label ->
                Tab(
                    selected = selectedTab == index,
                    onClick = { selectedTab = index },
                    text = { Text(label) }
                )
            }
        }

        state.errorMessage?.let { message ->
            Text(
                message,
                modifier = Modifier.padding(top = 8.dp),
                color = MaterialTheme.colorScheme.error
            )
            Button(
                onClick = viewModel::retryLoading,
                modifier = Modifier.padding(top = 4.dp)
            ) {
                Text("Retry")
            }
        }

        when {
            state.isMyTasksLoading && state.myTasks.isEmpty() -> {
                CircularProgressIndicator(
                    modifier = Modifier
                        .align(Alignment.CenterHorizontally)
                        .padding(top = 28.dp)
                )
            }
            tasks.isEmpty() -> {
                Text(
                    if (state.errorMessage != null) {
                        "Your tasks could not be loaded."
                    } else {
                        when (selectedTab) {
                            0 -> "No active tasks yet. Pick one from the task board!"
                            1 -> "No submissions waiting here."
                            else -> "Your completed tasks will show up here."
                        }
                    },
                    modifier = Modifier.padding(top = 24.dp),
                    style = MaterialTheme.typography.bodyLarge
                )
            }
            else -> {
                LazyColumn(
                    modifier = Modifier
                        .fillMaxWidth()
                        .weight(1f)
                        .padding(top = 14.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    items(tasks, key = { it.id }) { task ->
                        TaskFeedCard(task = task, onClick = { onTaskSelected(task.id) })
                    }
                }
            }
        }
    }
}
