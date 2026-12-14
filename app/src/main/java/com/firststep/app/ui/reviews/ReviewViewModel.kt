package com.firststep.app.ui.reviews

import android.net.Uri
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.firststep.app.data.analytics.AnalyticsTracker
import com.firststep.app.data.reviews.ReviewPost
import com.firststep.app.data.reviews.ReviewRepository
import com.firststep.app.data.reviews.Roast
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

data class ReviewUiState(
    val posts: List<ReviewPost> = emptyList(),
    val selectedPost: ReviewPost? = null,
    val roasts: List<Roast> = emptyList(),
    val currentUserId: String? = null,
    val hasUpvoted: Boolean = false,
    val isPostLoading: Boolean = true,
    val areRoastsLoading: Boolean = true,
    val isSaving: Boolean = false,
    val errorMessage: String? = null,
    val createdPostId: String? = null,
    val roastSubmissionCount: Int = 0
)

@HiltViewModel
class ReviewViewModel @Inject constructor(
    private val repository: ReviewRepository,
    private val analyticsTracker: AnalyticsTracker
) : ViewModel() {
    private val _uiState = MutableStateFlow(ReviewUiState())
    val uiState: StateFlow<ReviewUiState> = _uiState.asStateFlow()
    private var postsJob: Job? = null
    private var roastsJob: Job? = null

    fun startObservingReviews(forceRefresh: Boolean = false) {
        if (!forceRefresh && postsJob?.isActive == true) return

        postsJob?.cancel()
        _uiState.update { it.copy(isPostLoading = true, errorMessage = null) }
        postsJob = viewModelScope.launch {
            repository.observeReviews()
                .catch { exception ->
                    _uiState.update {
                        it.copy(
                            isPostLoading = false,
                            errorMessage = exception.message ?: "Couldn't load review posts."
                        )
                    }
                }
                .collect { posts ->
                    _uiState.update {
                        it.copy(posts = posts, isPostLoading = false)
                    }
                }
        }
    }

    fun retryLoading() = startObservingReviews(forceRefresh = true)

    fun stopObservingReviews() {
        postsJob?.cancel()
        roastsJob?.cancel()
        postsJob = null
        roastsJob = null
        _uiState.value = ReviewUiState(
            isPostLoading = false,
            areRoastsLoading = false
        )
    }

    fun loadReview(postId: String) {
        roastsJob?.cancel()
        viewModelScope.launch {
            _uiState.update {
                it.copy(
                    selectedPost = null,
                    roasts = emptyList(),
                    hasUpvoted = false,
                    areRoastsLoading = true,
                    isSaving = true,
                    errorMessage = null
                )
            }
            try {
                val post = repository.getReview(postId)
                    ?: throw IllegalStateException("This review post is no longer available.")
                val uid = repository.currentUserId
                val hasUpvoted = uid != null && repository.hasUpvoted(postId, uid)
                _uiState.update {
                    it.copy(
                        selectedPost = post,
                        currentUserId = uid,
                        hasUpvoted = hasUpvoted,
                        isSaving = false
                    )
                }
                roastsJob = viewModelScope.launch {
                    repository.observeRoasts(postId)
                        .catch { exception ->
                            _uiState.update {
                                it.copy(
                                    areRoastsLoading = false,
                                    errorMessage = exception.message ?: "Couldn't load roasts."
                                )
                            }
                        }
                        .collect { roasts ->
                            _uiState.update {
                                it.copy(
                                    roasts = roasts,
                                    areRoastsLoading = false,
                                    selectedPost = it.selectedPost?.copy(roastCount = roasts.size)
                                )
                            }
                        }
                }
            } catch (exception: CancellationException) {
                throw exception
            } catch (exception: Exception) {
                _uiState.update {
                    it.copy(
                        isSaving = false,
                        areRoastsLoading = false,
                        errorMessage = exception.message ?: "Couldn't load this review."
                    )
                }
            }
        }
    }

    fun createPost(contentText: String, reviewRequest: String, imageUri: Uri?) {
        val trimmedText = contentText.trim()
        val trimmedRequest = reviewRequest.trim()
        val validationError = when {
            trimmedRequest.length < 5 -> "Tell reviewers what kind of feedback you want."
            trimmedRequest.length > MAX_REQUEST_LENGTH ->
                "Keep your review request under $MAX_REQUEST_LENGTH characters."
            trimmedText.length > MAX_CONTENT_LENGTH ->
                "Keep your text snippet under $MAX_CONTENT_LENGTH characters."
            trimmedText.isBlank() && imageUri == null ->
                "Add a text snippet or choose an image to review."
            else -> null
        }
        if (validationError != null) {
            _uiState.update { it.copy(errorMessage = validationError) }
            return
        }

        viewModelScope.launch {
            _uiState.update {
                it.copy(isSaving = true, errorMessage = null, createdPostId = null)
            }
            try {
                val post = repository.createReview(trimmedText, trimmedRequest, imageUri)
                _uiState.update {
                    it.copy(isSaving = false, createdPostId = post.id)
                }
            } catch (exception: CancellationException) {
                throw exception
            } catch (exception: Exception) {
                _uiState.update {
                    it.copy(
                        isSaving = false,
                        errorMessage = exception.message ?: "Couldn't post your review request."
                    )
                }
            }
        }
    }

    fun clearCreatedPostId() {
        _uiState.update { it.copy(createdPostId = null) }
    }

    fun addRoast(postId: String, message: String) {
        val trimmedMessage = message.trim()
        if (trimmedMessage.length !in MIN_ROAST_LENGTH..MAX_ROAST_LENGTH) {
            _uiState.update {
                it.copy(
                    errorMessage = "Keep your roast between $MIN_ROAST_LENGTH and " +
                        "$MAX_ROAST_LENGTH characters."
                )
            }
            return
        }
        val post = _uiState.value.selectedPost
        if (post?.authorUid == repository.currentUserId) {
            _uiState.update { it.copy(errorMessage = "You can't roast your own post.") }
            return
        }

        viewModelScope.launch {
            _uiState.update { it.copy(isSaving = true, errorMessage = null) }
            try {
                repository.addRoast(postId, trimmedMessage)
                analyticsTracker.logEvent("roast_posted")
                _uiState.update {
                    it.copy(
                        isSaving = false,
                        roastSubmissionCount = it.roastSubmissionCount + 1
                    )
                }
            } catch (exception: CancellationException) {
                throw exception
            } catch (exception: Exception) {
                _uiState.update {
                    it.copy(
                        isSaving = false,
                        errorMessage = exception.message ?: "Couldn't add your roast."
                    )
                }
            }
        }
    }

    fun upvote(postId: String) {
        val state = _uiState.value
        val post = state.selectedPost ?: return
        val uid = state.currentUserId ?: repository.currentUserId
        if (uid == null || state.hasUpvoted || post.authorUid == uid || state.isSaving) return

        viewModelScope.launch {
            _uiState.update { it.copy(isSaving = true, errorMessage = null) }
            try {
                val didUpvote = repository.upvote(postId, uid)
                _uiState.update { current ->
                    current.copy(
                        isSaving = false,
                        hasUpvoted = true,
                        selectedPost = current.selectedPost?.let { selected ->
                            selected.copy(upvotes = selected.upvotes + if (didUpvote) 1 else 0)
                        }
                    )
                }
            } catch (exception: CancellationException) {
                throw exception
            } catch (exception: Exception) {
                _uiState.update {
                    it.copy(
                        isSaving = false,
                        errorMessage = exception.message ?: "Couldn't upvote this post."
                    )
                }
            }
        }
    }

    fun markHelpful(postId: String) {
        val state = _uiState.value
        val post = state.selectedPost ?: return
        val uid = state.currentUserId ?: repository.currentUserId
        if (uid == null || post.authorUid != uid || post.helpful || post.roastCount == 0) return

        viewModelScope.launch {
            _uiState.update { it.copy(isSaving = true, errorMessage = null) }
            try {
                repository.markHelpful(postId, uid)
                _uiState.update { current ->
                    current.copy(
                        isSaving = false,
                        selectedPost = current.selectedPost?.copy(helpful = true)
                    )
                }
            } catch (exception: CancellationException) {
                throw exception
            } catch (exception: Exception) {
                _uiState.update {
                    it.copy(
                        isSaving = false,
                        errorMessage = exception.message ?: "Couldn't mark this post helpful."
                    )
                }
            }
        }
    }

    fun clearError() {
        _uiState.update { it.copy(errorMessage = null) }
    }

    private companion object {
        const val MIN_ROAST_LENGTH = 5
        const val MAX_ROAST_LENGTH = 280
        const val MAX_CONTENT_LENGTH = 2_000
        const val MAX_REQUEST_LENGTH = 240
    }
}
