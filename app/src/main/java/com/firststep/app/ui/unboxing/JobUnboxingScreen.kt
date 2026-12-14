package com.firststep.app.ui.unboxing

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.FilterChip
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.unit.dp
import com.firststep.app.data.unboxing.Role
import com.firststep.app.data.unboxing.UserSkillLevel

@Composable
fun JobUnboxingScreen(
    viewModel: UnboxingViewModel,
    modifier: Modifier = Modifier
) {
    val state by viewModel.uiState.collectAsState()

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    listOf(
                        MaterialTheme.colorScheme.primary.copy(alpha = 0.12f),
                        MaterialTheme.colorScheme.background
                    )
                )
            )
            .verticalScroll(rememberScrollState())
            .padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text("Job Unboxing 🎁", style = MaterialTheme.typography.headlineLarge)
        Text(
            "Try a tiny real-world task. Find out if the role feels like you.",
            style = MaterialTheme.typography.bodyLarge
        )

        Text("Your experience level", style = MaterialTheme.typography.titleMedium)
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            UserSkillLevel.entries.forEach { level ->
                FilterChip(
                    selected = state.skillLevel == level,
                    onClick = { viewModel.setSkillLevel(level) },
                    label = { Text(level.label) }
                )
            }
        }

        Text("Pick a role to try", style = MaterialTheme.typography.titleMedium)
        Role.entries.forEach { role ->
            Card(
                onClick = { viewModel.generateTask(role) },
                enabled = !state.isLoading,
                shape = RoundedCornerShape(22.dp),
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.surface
                ),
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(18.dp),
                    horizontalArrangement = Arrangement.spacedBy(14.dp)
                ) {
                    Text(role.emoji, style = MaterialTheme.typography.headlineMedium)
                    Column(modifier = Modifier.weight(1f)) {
                        Text(role.title, style = MaterialTheme.typography.titleLarge)
                        Text(role.tagline, style = MaterialTheme.typography.bodyMedium)
                    }
                    Text("Try →", style = MaterialTheme.typography.labelLarge)
                }
            }
        }

        state.errorMessage?.let { message ->
            Text(message, color = MaterialTheme.colorScheme.error)
            Button(
                onClick = { state.selectedRole?.let(viewModel::generateTask) },
                enabled = !state.isLoading && state.selectedRole != null
            ) {
                Text("Try again")
            }
        }
        if (state.isLoading) {
            CircularProgressIndicator(modifier = Modifier.padding(12.dp))
        }
    }
}
