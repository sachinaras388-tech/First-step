package com.firststep.app.ui.reviews

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import coil3.compose.AsyncImage
import com.firststep.app.data.reviews.ReviewPost
import com.firststep.app.data.reviews.Roast

@Composable
fun ReviewDetailScreen(
    postId: String,
    viewModel: ReviewViewModel,
    modifier: Modifier = Modifier
) {
    val state by viewModel.uiState.collectAsState()
    val post = state.selectedPost?.takeIf { it.id == postId }
    val isOwnPost = post?.authorUid == state.currentUserId
    var roastText by rememberSaveable(postId) { mutableStateOf("") }

    LaunchedEffect(postId) {
        viewModel.loadReview(postId)
    }
    LaunchedEffect(state.roastSubmissionCount) {
        if (state.roastSubmissionCount > 0) roastText = ""
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        when {
            post == null && state.isSaving -> {
                CircularProgressIndicator()
            }
            post == null -> {
                Text(
                    state.errorMessage ?: "This review post is unavailable.",
                    color = MaterialTheme.colorScheme.error
                )
                Button(onClick = { viewModel.loadReview(postId) }) {
                    Text("Retry")
                }
            }
            else -> {
                Text("The work 🧾", style = MaterialTheme.typography.headlineLarge)
                Text(post.reviewRequest, style = MaterialTheme.typography.titleLarge)
                if (post.contentText.isNotBlank()) {
                    Card(modifier = Modifier.fillMaxWidth()) {
                        Text(
                            post.contentText,
                            modifier = Modifier.padding(16.dp),
                            style = MaterialTheme.typography.bodyLarge
                        )
                    }
                }
                post.imageUrl?.let { imageUrl ->
                    AsyncImage(
                        model = imageUrl,
                        contentDescription = "Work shared for review",
                        contentScale = ContentScale.Fit,
                        modifier = Modifier
                            .fillMaxWidth()
                            .aspectRatio(1.25f)
                    )
                }

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Button(
                        onClick = { viewModel.upvote(postId) },
                        enabled = !state.isSaving && !state.hasUpvoted && !isOwnPost
                    ) {
                        Text(if (state.hasUpvoted) "⬆ Upvoted ${post.upvotes}" else "⬆ Upvote ${post.upvotes}")
                    }
                    Text("💬 ${post.roastCount} roasts")
                    if (post.helpful) {
                        HelpfulBadge()
                    }
                }

                if (isOwnPost && post.roastCount > 0 && !post.helpful) {
                    Button(
                        onClick = { viewModel.markHelpful(postId) },
                        enabled = !state.isSaving
                    ) {
                        Text("Mark the feedback helpful")
                    }
                }

                Text("The roasts 🌶️", style = MaterialTheme.typography.headlineSmall)
                if (state.areRoastsLoading && state.roasts.isEmpty()) {
                    CircularProgressIndicator()
                } else if (state.roasts.isEmpty()) {
                    Text("No roasts yet. The first one can be kind and still be honest.")
                } else {
                    state.roasts.forEach { roast ->
                        RoastCard(roast)
                    }
                }

                if (!isOwnPost) {
                    Text("Drop a roast", style = MaterialTheme.typography.titleLarge)
                    Text(
                        "Keep it short, specific, and useful. Roast the work—not the person.",
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        style = MaterialTheme.typography.bodySmall
                    )
                    OutlinedTextField(
                        value = roastText,
                        onValueChange = { roastText = it.take(280) },
                        label = { Text("Anonymous feedback") },
                        placeholder = { Text("What's not working, and how could they improve it?") },
                        supportingText = { Text("${roastText.length}/280") },
                        minLines = 3,
                        modifier = Modifier.fillMaxWidth()
                    )
                    Button(
                        onClick = {
                            viewModel.addRoast(postId, roastText)
                        },
                        enabled = roastText.isNotBlank() && !state.isSaving,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text("Post anonymously")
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
private fun RoastCard(roast: Roast) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(18.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text("Anonymous", style = MaterialTheme.typography.titleMedium)
                if (roast.isVeteran) VeteranBadge()
            }
            Text(roast.message, style = MaterialTheme.typography.bodyLarge)
        }
    }
}

@Composable
private fun VeteranBadge() {
    Surface(
        color = MaterialTheme.colorScheme.tertiaryContainer,
        shape = CircleShape
    ) {
        Text(
            "🛡 Verified Veteran",
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp),
            style = MaterialTheme.typography.labelSmall
        )
    }
}

@Composable
private fun HelpfulBadge() {
    Surface(
        color = MaterialTheme.colorScheme.tertiaryContainer,
        shape = CircleShape
    ) {
        Text(
            "✓ Helpful",
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
            style = MaterialTheme.typography.labelMedium
        )
    }
}
