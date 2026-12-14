package com.firststep.app.ui.unboxing

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.background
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
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.unit.dp
import com.firststep.app.data.unboxing.MiniTask
import java.util.Locale

@Composable
fun TaskDetailScreen(
    viewModel: UnboxingViewModel,
    onBack: () -> Unit,
    modifier: Modifier = Modifier
) {
    val state by viewModel.uiState.collectAsState()
    val task = state.task
    var answer by rememberSaveable(task?.title) { mutableStateOf("") }

    BackHandler(enabled = task != null, onBack = onBack)

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    listOf(
                        MaterialTheme.colorScheme.tertiary.copy(alpha = 0.12f),
                        MaterialTheme.colorScheme.background
                    )
                )
            )
            .verticalScroll(rememberScrollState())
            .padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(18.dp)
    ) {
        val role = state.selectedRole
        Text(
            text = "${role?.emoji ?: "✨"} ${role?.title ?: "Your challenge"}",
            style = MaterialTheme.typography.titleMedium
        )
        if (task == null) {
            if (state.isLoading) {
                CircularProgressIndicator()
            } else {
                Text(
                    state.errorMessage ?: "Choose a role to get your first mini-task.",
                    color = if (state.errorMessage == null) MaterialTheme.colorScheme.onSurface
                    else MaterialTheme.colorScheme.error
                )
            }
            return@Column
        }

        TimerBadge(remainingSeconds = state.remainingSeconds)
        TaskPrompt(task)

        Text("Your take ✍️", style = MaterialTheme.typography.titleLarge)
        OutlinedTextField(
            value = answer,
            onValueChange = { answer = it },
            modifier = Modifier
                .fillMaxWidth()
                .heightIn(min = 180.dp),
            placeholder = { Text("No perfect answers here. Just show us how you think…") },
            supportingText = { Text("${answer.length} characters") }
        )

        state.errorMessage?.let { message ->
            Text(message, color = MaterialTheme.colorScheme.error)
        }

        Button(
            onClick = { viewModel.submitAnswer(answer) },
            enabled = answer.isNotBlank() && !state.isLoading,
            modifier = Modifier.fillMaxWidth()
        ) {
            if (state.isLoading) {
                CircularProgressIndicator(
                    modifier = Modifier.padding(vertical = 2.dp),
                    color = MaterialTheme.colorScheme.onPrimary,
                    strokeWidth = 2.dp
                )
            } else {
                Text("Submit for feedback ✨")
            }
        }
    }
}

@Composable
private fun TimerBadge(remainingSeconds: Int) {
    val minutes = remainingSeconds / 60
    val seconds = remainingSeconds % 60
    val expired = remainingSeconds == 0
    val badgeColor = if (expired) MaterialTheme.colorScheme.errorContainer
    else MaterialTheme.colorScheme.secondaryContainer

    Card(
        shape = RoundedCornerShape(18.dp),
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(
            modifier = Modifier
                .background(badgeColor)
                .padding(16.dp),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(if (expired) "Time's up — submit when you're ready" else "⏱ Your sprint")
            if (!expired) {
                Text(
                    String.format(Locale.getDefault(), "%02d:%02d", minutes, seconds),
                    style = MaterialTheme.typography.titleLarge
                )
            }
        }
    }
}

@Composable
private fun TaskPrompt(task: MiniTask) {
    Card(
        shape = RoundedCornerShape(24.dp),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(
            modifier = Modifier.padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Text(task.title, style = MaterialTheme.typography.headlineSmall)
            Text(task.description, style = MaterialTheme.typography.bodyLarge)
            if (task.evaluationRubric.isNotEmpty()) {
                Text("What we'll look for", style = MaterialTheme.typography.titleMedium)
                task.evaluationRubric.forEach { rubric ->
                    Text("•  $rubric", style = MaterialTheme.typography.bodyMedium)
                }
            }
        }
    }
}
