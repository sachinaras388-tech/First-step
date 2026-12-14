package com.firststep.app.ui.reviews;

import android.net.Uri;
import androidx.lifecycle.ViewModel;
import com.firststep.app.data.reviews.ReviewPost;
import com.firststep.app.data.reviews.ReviewRepository;
import com.firststep.app.data.reviews.Roast;
import dagger.hilt.android.lifecycle.HiltViewModel;
import kotlinx.coroutines.flow.StateFlow;
import javax.inject.Inject;

@kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u0000 $2\u00020\u0001:\u0001$B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0010\u001a\u00020\u00112\b\b\u0002\u0010\u0012\u001a\u00020\u0013J\u0006\u0010\u0014\u001a\u00020\u0011J\u0006\u0010\u0015\u001a\u00020\u0011J\u000e\u0010\u0016\u001a\u00020\u00112\u0006\u0010\u0017\u001a\u00020\u0018J \u0010\u0019\u001a\u00020\u00112\u0006\u0010\u001a\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u00182\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dJ\u0006\u0010\u001e\u001a\u00020\u0011J\u0016\u0010\u001f\u001a\u00020\u00112\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010 \u001a\u00020\u0018J\u000e\u0010!\u001a\u00020\u00112\u0006\u0010\u0017\u001a\u00020\u0018J\u000e\u0010\"\u001a\u00020\u00112\u0006\u0010\u0017\u001a\u00020\u0018J\u0006\u0010#\u001a\u00020\u0011R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\n\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u000eX\u0082\u000e\u00a2\u0006\u0002\n\u0000\u00a8\u0006%"}, d2 = {"Lcom/firststep/app/ui/reviews/ReviewViewModel;", "Landroidx/lifecycle/ViewModel;", "repository", "Lcom/firststep/app/data/reviews/ReviewRepository;", "<init>", "(Lcom/firststep/app/data/reviews/ReviewRepository;)V", "_uiState", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/firststep/app/ui/reviews/ReviewUiState;", "uiState", "Lkotlinx/coroutines/flow/StateFlow;", "getUiState", "()Lkotlinx/coroutines/flow/StateFlow;", "postsJob", "Lkotlinx/coroutines/Job;", "roastsJob", "startObservingReviews", "", "forceRefresh", "", "retryLoading", "stopObservingReviews", "loadReview", "postId", "", "createPost", "contentText", "reviewRequest", "imageUri", "Landroid/net/Uri;", "clearCreatedPostId", "addRoast", "message", "upvote", "markHelpful", "clearError", "Companion", "app_debug"})
@dagger.hilt.android.lifecycle.HiltViewModel()
public final class ReviewViewModel extends androidx.lifecycle.ViewModel {
    @org.jetbrains.annotations.NotNull()
    private final com.firststep.app.data.reviews.ReviewRepository repository = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.MutableStateFlow<com.firststep.app.ui.reviews.ReviewUiState> _uiState = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<com.firststep.app.ui.reviews.ReviewUiState> uiState = null;
    @org.jetbrains.annotations.Nullable()
    private kotlinx.coroutines.Job postsJob;
    @org.jetbrains.annotations.Nullable()
    private kotlinx.coroutines.Job roastsJob;
    @java.lang.Deprecated()
    public static final int MIN_ROAST_LENGTH = 5;
    @java.lang.Deprecated()
    public static final int MAX_ROAST_LENGTH = 280;
    @java.lang.Deprecated()
    public static final int MAX_CONTENT_LENGTH = 2000;
    @java.lang.Deprecated()
    public static final int MAX_REQUEST_LENGTH = 240;
    @org.jetbrains.annotations.NotNull()
    private static final com.firststep.app.ui.reviews.ReviewViewModel.Companion Companion = null;
    
    @javax.inject.Inject()
    public ReviewViewModel(@org.jetbrains.annotations.NotNull()
    com.firststep.app.data.reviews.ReviewRepository repository) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<com.firststep.app.ui.reviews.ReviewUiState> getUiState() {
        return null;
    }
    
    public final void startObservingReviews(boolean forceRefresh) {
    }
    
    public final void retryLoading() {
    }
    
    public final void stopObservingReviews() {
    }
    
    public final void loadReview(@org.jetbrains.annotations.NotNull()
    java.lang.String postId) {
    }
    
    public final void createPost(@org.jetbrains.annotations.NotNull()
    java.lang.String contentText, @org.jetbrains.annotations.NotNull()
    java.lang.String reviewRequest, @org.jetbrains.annotations.Nullable()
    android.net.Uri imageUri) {
    }
    
    public final void clearCreatedPostId() {
    }
    
    public final void addRoast(@org.jetbrains.annotations.NotNull()
    java.lang.String postId, @org.jetbrains.annotations.NotNull()
    java.lang.String message) {
    }
    
    public final void upvote(@org.jetbrains.annotations.NotNull()
    java.lang.String postId) {
    }
    
    public final void markHelpful(@org.jetbrains.annotations.NotNull()
    java.lang.String postId) {
    }
    
    public final void clearError() {
    }
    
    @kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\t"}, d2 = {"Lcom/firststep/app/ui/reviews/ReviewViewModel$Companion;", "", "<init>", "()V", "MIN_ROAST_LENGTH", "", "MAX_ROAST_LENGTH", "MAX_CONTENT_LENGTH", "MAX_REQUEST_LENGTH", "app_debug"})
    static final class Companion {
        
        private Companion() {
            super();
        }
    }
}