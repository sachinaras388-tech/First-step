package com.firststep.app.ui.reviews

import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import android.net.Uri
import coil3.compose.AsyncImage

@Composable
fun PostReviewScreen(
    viewModel: ReviewViewModel,
    onReviewPosted: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    val state by viewModel.uiState.collectAsState()
    var contentText by rememberSaveable { mutableStateOf("") }
    var reviewRequest by rememberSaveable { mutableStateOf("") }
    var imageUri by remember { mutableStateOf<Uri?>(null) }
    val imagePicker = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.GetContent()
    ) { selectedUri ->
        imageUri = selectedUri
    }

    LaunchedEffect(state.createdPostId) {
        state.createdPostId?.let { postId ->
            viewModel.clearCreatedPostId()
            onReviewPosted(postId)
        }
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        Text("Put your work on the street 🥊", style = MaterialTheme.typography.headlineLarge)
        Text(
            "Share a resume snippet or portfolio piece. Ask for the feedback you actually need.",
            style = MaterialTheme.typography.bodyLarge
        )
        OutlinedTextField(
            value = reviewRequest,
            onValueChange = { reviewRequest = it },
            label = { Text("What should reviewers focus on?") },
            placeholder = { Text("e.g. Is my opening section clear and memorable?") },
            supportingText = { Text("${reviewRequest.length}/240") },
            minLines = 2,
            modifier = Modifier.fillMaxWidth()
        )
        OutlinedTextField(
            value = contentText,
            onValueChange = { contentText = it },
            label = { Text("Paste a snippet (optional if you add an image)") },
            placeholder = { Text("Resume bullets, portfolio copy, case study…") },
            supportingText = { Text("${contentText.length}/2000") },
            minLines = 5,
            modifier = Modifier.fillMaxWidth()
        )

        OutlinedButton(
            onClick = { imagePicker.launch("image/*") },
            enabled = !state.isSaving,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(if (imageUri == null) "Add an image" else "Choose a different image")
        }
        imageUri?.let { uri ->
            AsyncImage(
                model = uri,
                contentDescription = "Selected work preview",
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .fillMaxWidth()
                    .aspectRatio(1.6f)
            )
            OutlinedButton(
                onClick = { imageUri = null },
                enabled = !state.isSaving,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Remove image")
            }
        }

        Text(
            "Roasts should be direct about the work and useful about what to improve. " +
                "No personal attacks.",
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            style = MaterialTheme.typography.bodySmall
        )

        state.errorMessage?.let { message ->
            Text(message, color = MaterialTheme.colorScheme.error)
        }
        Button(
            onClick = {
                viewModel.createPost(
                    contentText = contentText,
                    reviewRequest = reviewRequest,
                    imageUri = imageUri
                )
            },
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
                Text("Post for review")
            }
        }
    }
}
