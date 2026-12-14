package com.firststep.app.ui.tasks

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.FilterChip
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.firststep.app.data.tasks.Task
import com.firststep.app.data.tasks.TaskStatus

@Composable
fun TaskDetailScreen(
    taskId: String,
    viewModel: TaskViewModel,
    onOpenMyTasks: () -> Unit,
    modifier: Modifier = Modifier
) {
    val state by viewModel.uiState.collectAsState()
    val task = state.selectedTask?.takeIf { it.id == taskId }
    val isMyAcceptedTask = task?.acceptedBy != null && task.acceptedBy == state.currentUserId
    var answer by rememberSaveable(taskId) { mutableStateOf("") }

    LaunchedEffect(taskId) {
        viewModel.loadTask(taskId)
    }

    val qualityWarningReason = state.qualityWarningReason
    if (qualityWarningReason != null) {
        AlertDialog(
            onDismissRequest = viewModel::cancelLowQualitySubmission,
            title = { Text("Quick quality check ⚠️") },
            text = {
                Text(
                    "$qualityWarningReason You can still submit as-is."
                )
            },
            confirmButton = {
                TextButton(onClick = viewModel::confirmLowQualitySubmission) {
                    Text("Submit anyway")
                }
            },
            dismissButton = {
                TextButton(onClick = viewModel::cancelLowQualitySubmission) {
                    Text("Keep editing")
                }
            }
        )
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        when {
            task == null && state.isSaving -> {
                CircularProgressIndicator()
            }
            task == null -> {
                Text(
                    state.errorMessage ?: "Task details aren't available.",
                    color = MaterialTheme.colorScheme.error
                )
                TextButton(onClick = { viewModel.loadTask(taskId) }) {
                    Text("Try again")
                }
            }
            else -> {
                Text("Task details 👀", style = MaterialTheme.typography.headlineLarge)
                Text(task.title, style = MaterialTheme.typography.headlineMedium)
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    FilterChip(
                        selected = false,
                        onClick = {},
                        label = { Text(task.category) }
                    )
                    FundsHeldBadge()
                }

                Card(
                    shape = RoundedCornerShape(22.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier.padding(18.dp),
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Text("The brief", style = MaterialTheme.typography.titleLarge)
                        Text(task.description, style = MaterialTheme.typography.bodyLarge)
                        Text("Budget  ·  ${formatBudget(task)}")
                        Text("Time  ·  ${formatTime(task.timeEstimateMinutes)}")
                        Text("Deadline  ·  ${task.deadline}")
                        Text(
                            "Posted by ${task.postedByName.ifBlank { "FirstStep member" }}",
                            style = MaterialTheme.typography.bodySmall
                        )
                    }
                }

                TaskStatusMessage(
                    task = task,
                    isMyAcceptedTask = isMyAcceptedTask,
                    isMyListing = task.postedBy == state.currentUserId
                )

                when {
                    task.status == TaskStatus.OPEN && task.postedBy != state.currentUserId -> {
                        Button(
                            onClick = viewModel::acceptSelectedTask,
                            enabled = !state.isSaving,
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            if (state.isSaving) {
                                CircularProgressIndicator(
                                    modifier = Modifier.padding(vertical = 2.dp),
                                    color = MaterialTheme.colorScheme.onPrimary,
                                    strokeWidth = 2.dp
                                )
                            } else {
                                Text("Accept task ✨")
                            }
                        }
                    }
                    task.status == TaskStatus.ACCEPTED && isMyAcceptedTask -> {
                        TextButton(onClick = onOpenMyTasks) {
                            Text("Open My Tasks")
                        }
                        Text("Your submission ✍️", style = MaterialTheme.typography.titleLarge)
                        OutlinedTextField(
                            value = answer,
                            onValueChange = { answer = it },
                            modifier = Modifier
                                .fillMaxWidth()
                                .heightIn(min = 180.dp),
                            label = { Text("What did you make or learn?") },
                            supportingText = {
                                Text("An AI quality check runs before your submission is sent.")
                            }
                        )
                        Button(
                            onClick = { viewModel.submitAnswer(answer) },
                            enabled = answer.isNotBlank() && !state.isSaving,
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            if (state.isSaving) {
                                CircularProgressIndicator(
                                    modifier = Modifier.padding(vertical = 2.dp),
                                    color = MaterialTheme.colorScheme.onPrimary,
                                    strokeWidth = 2.dp
                                )
                            } else {
                                Text("Check and submit")
                            }
                        }
                    }
                    task.status == TaskStatus.SUBMITTED && isMyAcceptedTask -> {
                        Text("Your submitted work", style = MaterialTheme.typography.titleLarge)
                        Card(modifier = Modifier.fillMaxWidth()) {
                            Text(
                                task.submittedAnswer.orEmpty(),
                                modifier = Modifier.padding(16.dp)
                            )
                        }
                        Button(
                            onClick = viewModel::markTaskCompleted,
                            enabled = !state.isSaving,
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text("Mark completed")
                        }
                    }
                }

                state.errorMessage?.let { message ->
                    Text(message, color = MaterialTheme.colorScheme.error)
                }
            }
        }
    }
}

@Composable
fun TaskAcceptScreen(
    taskId: String,
    viewModel: TaskViewModel,
    onOpenMyTasks: () -> Unit,
    modifier: Modifier = Modifier
) {
    TaskDetailScreen(
        taskId = taskId,
        viewModel = viewModel,
        onOpenMyTasks = onOpenMyTasks,
        modifier = modifier
    )
}

@Composable
private fun TaskStatusMessage(
    task: Task,
    isMyAcceptedTask: Boolean,
    isMyListing: Boolean
) {
    val message = when (task.status) {
        TaskStatus.OPEN -> if (isMyListing) "Your task listing" else null
        TaskStatus.ACCEPTED -> if (isMyAcceptedTask) "You're on it! 🔥" else "This task has been accepted."
        TaskStatus.SUBMITTED -> "Submission received 📬"
        TaskStatus.COMPLETED -> "Task completed 🎉"
        else -> task.status
    }
    if (message != null) {
        Surface(
            color = MaterialTheme.colorScheme.secondaryContainer,
            shape = RoundedCornerShape(14.dp)
        ) {
            Text(message, modifier = Modifier.padding(horizontal = 14.dp, vertical = 9.dp))
        }
    }
}

@Composable
internal fun FundsHeldBadge() {
    Surface(
        color = MaterialTheme.colorScheme.tertiaryContainer,
        shape = RoundedCornerShape(50)
    ) {
        Text(
            "🔒 Funds held",
            modifier = Modifier.padding(horizontal = 12.dp, vertical = 7.dp),
            style = MaterialTheme.typography.labelMedium
        )
    }
}

private fun formatTime(minutes: Int): String =
    if (minutes < 60) "$minutes min"
    else "${minutes / 60} hr${if (minutes >= 120) "s" else ""}" +
        if (minutes % 60 == 0) "" else " ${minutes % 60} min"

