package com.firststep.app.ui.auth

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.FilterChip
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Slider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.firststep.app.data.auth.OnboardingAnswers

private val workInterests = listOf("Design", "Code", "Writing", "Marketing", "Video", "Data")
private val careerGoals = listOf(
    "Explore careers",
    "Earn first income",
    "Build portfolio"
)

@OptIn(androidx.compose.foundation.layout.ExperimentalLayoutApi::class)
@Composable
fun OnboardingScreen(
    viewModel: AuthViewModel,
    modifier: Modifier = Modifier
) {
    val uiState by viewModel.uiState.collectAsState()
    val selectedInterests = remember { mutableStateListOf<String>() }
    var timePerDayMinutes by remember { mutableFloatStateOf(30f) }
    var selectedGoal by remember { mutableStateOf<String?>(null) }

    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(24.dp)
    ) {
        Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
            Text("Your FirstStep", style = MaterialTheme.typography.headlineMedium)
            Text(
                "A few quick questions will help us find the right first experiences for you.",
                style = MaterialTheme.typography.bodyLarge
            )
        }

        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Text("What kind of work excites you?", style = MaterialTheme.typography.titleMedium)
            FlowRow(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                workInterests.forEach { interest ->
                    FilterChip(
                        selected = interest in selectedInterests,
                        onClick = {
                            if (interest in selectedInterests) {
                                selectedInterests.remove(interest)
                            } else {
                                selectedInterests.add(interest)
                            }
                        },
                        label = { Text(interest) }
                    )
                }
            }
        }

        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Text("How much time can you give per day?", style = MaterialTheme.typography.titleMedium)
            Text(formatMinutes(timePerDayMinutes.toInt()), style = MaterialTheme.typography.bodyLarge)
            Slider(
                value = timePerDayMinutes,
                onValueChange = { timePerDayMinutes = it },
                valueRange = 30f..240f,
                steps = 6
            )
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                Text("30 min", style = MaterialTheme.typography.bodySmall)
                Text("4 hrs", style = MaterialTheme.typography.bodySmall)
            }
        }

        Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
            Text("What's your goal?", style = MaterialTheme.typography.titleMedium)
            careerGoals.forEach { goal ->
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    RadioButton(
                        selected = selectedGoal == goal,
                        onClick = { selectedGoal = goal }
                    )
                    Text(goal)
                }
            }
        }

        (uiState.errorMessage)?.let { message ->
            Text(message, color = MaterialTheme.colorScheme.error)
        }

        Button(
            onClick = {
                selectedGoal?.let { goal ->
                    viewModel.saveOnboardingAnswers(
                        OnboardingAnswers(
                            interests = selectedInterests.toList(),
                            timePerDayMinutes = timePerDayMinutes.toInt(),
                            goal = goal
                        )
                    )
                }
            },
            enabled = selectedInterests.isNotEmpty() &&
                selectedGoal != null &&
                !uiState.isLoading,
            modifier = Modifier.fillMaxWidth()
        ) {
            if (uiState.isLoading) {
                CircularProgressIndicator(
                    modifier = Modifier.padding(vertical = 2.dp),
                    color = MaterialTheme.colorScheme.onPrimary,
                    strokeWidth = 2.dp
                )
            } else {
                Text("Save and continue")
            }
        }
    }
}

private fun formatMinutes(minutes: Int): String =
    if (minutes < 60) "$minutes min" else "${minutes / 60} hr${if (minutes >= 120) "s" else ""}" +
        if (minutes % 60 == 0) "" else " ${minutes % 60} min"
