package com.firststep.app.ui.home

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
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

@Composable
fun HomeScreen(
    onOpenUnboxing: () -> Unit,
    onOpenTaskBoard: () -> Unit,
    onOpenMyTasks: () -> Unit,
    onOpenReviews: () -> Unit,
    modifier: Modifier = Modifier
) {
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
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        Text("Your next first step starts here ✨", style = MaterialTheme.typography.headlineLarge)
        Text(
            "Try a role, earn through small real tasks, and get honest feedback on your work.",
            style = MaterialTheme.typography.bodyLarge
        )
        FeatureCard(
            emoji = "🎁",
            title = "Unbox a job",
            description = "Try a role-specific mini-task and get AI feedback.",
            onClick = onOpenUnboxing
        )
        FeatureCard(
            emoji = "💸",
            title = "Explore the task board",
            description = "Find small paid projects or post one for the community.",
            onClick = onOpenTaskBoard
        )
        FeatureCard(
            emoji = "🗂️",
            title = "My tasks",
            description = "Track accepted, submitted, and completed work.",
            onClick = onOpenMyTasks
        )
        FeatureCard(
            emoji = "🥊",
            title = "Brutal Truth",
            description = "Share your work and get direct, useful feedback.",
            onClick = onOpenReviews
        )
    }
}

@Composable
private fun FeatureCard(
    emoji: String,
    title: String,
    description: String,
    onClick: () -> Unit
) {
    Card(
        onClick = onClick,
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(22.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(18.dp),
            horizontalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            Text(emoji, style = MaterialTheme.typography.headlineMedium)
            Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                Text(title, style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
                Text(description, style = MaterialTheme.typography.bodyMedium)
            }
        }
    }
}
