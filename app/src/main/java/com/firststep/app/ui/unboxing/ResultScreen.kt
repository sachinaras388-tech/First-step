package com.firststep.app.ui.unboxing

import android.content.Intent
import androidx.activity.compose.BackHandler
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawWithContent
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.rememberGraphicsLayer
import androidx.compose.ui.graphics.asAndroidBitmap
import androidx.compose.ui.graphics.drawscope.drawLayer
import androidx.compose.ui.unit.dp
import androidx.core.content.FileProvider
import com.firststep.app.data.unboxing.Role
import com.firststep.app.data.unboxing.TaskEvaluation
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import java.io.File
import java.io.FileOutputStream
import java.util.Locale

@Composable
fun ResultScreen(
    viewModel: UnboxingViewModel,
    onTryAnotherRole: () -> Unit,
    modifier: Modifier = Modifier
) {
    val state by viewModel.uiState.collectAsState()
    val evaluation = state.evaluation
    val role = state.selectedRole
    val context = androidx.compose.ui.platform.LocalContext.current
    val scope = rememberCoroutineScope()
    val graphicsLayer = rememberGraphicsLayer()

    BackHandler(onBack = onTryAnotherRole)

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    listOf(
                        MaterialTheme.colorScheme.primary.copy(alpha = 0.14f),
                        MaterialTheme.colorScheme.tertiary.copy(alpha = 0.08f),
                        MaterialTheme.colorScheme.background
                    )
                )
            )
            .verticalScroll(rememberScrollState())
            .padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(18.dp)
    ) {
        Text("You did the thing 🎉", style = MaterialTheme.typography.headlineLarge)

        if (evaluation == null || role == null) {
            if (state.isLoading) {
                CircularProgressIndicator()
            } else {
                Text(
                    state.errorMessage ?: "Your feedback will show up here.",
                    color = if (state.errorMessage == null) MaterialTheme.colorScheme.onSurface
                    else MaterialTheme.colorScheme.error
                )
            }
            return@Column
        }

        Box(
            modifier = Modifier.drawWithContent {
                graphicsLayer.record {
                    this@drawWithContent.drawContent()
                }
                drawLayer(graphicsLayer)
            }
        ) {
            ShareResultCard(role = role, evaluation = evaluation)
        }

        FeedbackSection(
            title = "Your strengths 💪",
            items = evaluation.strengths,
            emptyMessage = "Your effort is a solid first step."
        )
        FeedbackSection(
            title = "Level it up 🚀",
            items = evaluation.improvements,
            emptyMessage = "No specific improvements this time — nice work."
        )

        Button(
            onClick = {
                scope.launch {
                    try {
                        val bitmap = graphicsLayer.toImageBitmap().asAndroidBitmap()
                        val imageFile = withContext(Dispatchers.IO) {
                            File(context.cacheDir, "shared").apply { mkdirs() }
                                .resolve("firststep-result-${System.currentTimeMillis()}.png")
                                .also { file ->
                                    FileOutputStream(file).use { output ->
                                        check(bitmap.compress(
                                            android.graphics.Bitmap.CompressFormat.PNG,
                                            100,
                                            output
                                        )) { "Couldn't encode the result image." }
                                    }
                                }
                        }
                        val imageUri = FileProvider.getUriForFile(
                            context,
                            "${context.packageName}.fileprovider",
                            imageFile
                        )
                        val shareIntent = Intent(Intent.ACTION_SEND).apply {
                            type = "image/png"
                            putExtra(Intent.EXTRA_STREAM, imageUri)
                            putExtra(Intent.EXTRA_TEXT, "I tried a ${role.title} task on FirstStep ✨")
                            addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
                        }
                        context.startActivity(Intent.createChooser(shareIntent, "Share your result"))
                    } catch (exception: CancellationException) {
                        throw exception
                    } catch (exception: Exception) {
                        android.widget.Toast.makeText(
                            context,
                            exception.message ?: "Couldn't create your share card.",
                            android.widget.Toast.LENGTH_LONG
                        ).show()
                    }
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Share to social 📲")
        }

        Button(
            onClick = onTryAnotherRole,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Try another role")
        }
    }
}

@Composable
private fun ShareResultCard(
    role: Role,
    evaluation: TaskEvaluation
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(
                Brush.linearGradient(
                    listOf(
                        Color(0xFF7667F5),
                        Color(0xFFB36DE8),
                        Color(0xFFFF9C83)
                    )
                ),
                RoundedCornerShape(28.dp)
            )
            .padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        Text("FIRSTSTEP ✦ JOB UNBOXING", color = Color.White, style = MaterialTheme.typography.labelLarge)
        Text("${role.emoji} ${role.title}", color = Color.White, style = MaterialTheme.typography.titleLarge)
        Text(
            formatScore(evaluation.score),
            color = Color.White,
            style = MaterialTheme.typography.displayLarge
        )
        Text("A first try. A real skill unlocked.", color = Color.White)
        Text(evaluation.verdict, color = Color.White, style = MaterialTheme.typography.titleMedium)
    }
}

private fun formatScore(score: Double): String =
    if (score % 1.0 == 0.0) score.toInt().toString()
    else String.format(Locale.getDefault(), "%.1f", score)

@Composable
private fun FeedbackSection(
    title: String,
    items: List<String>,
    emptyMessage: String
) {
    Card(
        shape = RoundedCornerShape(22.dp),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(
            modifier = Modifier.padding(18.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Text(title, style = MaterialTheme.typography.titleLarge)
            if (items.isEmpty()) {
                Text(emptyMessage, style = MaterialTheme.typography.bodyMedium)
            } else {
                items.forEach { item ->
                    Text("•  $item", style = MaterialTheme.typography.bodyLarge)
                }
            }
        }
    }
}
