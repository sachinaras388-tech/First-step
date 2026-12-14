package com.firststep.app.ui.reviews;

import android.net.Uri;
import androidx.lifecycle.ViewModel;
import com.firststep.app.data.analytics.AnalyticsTracker;
import com.firststep.app.data.reviews.ReviewPost;
import com.firststep.app.data.reviews.ReviewRepository;
import com.firststep.app.data.reviews.Roast;
import dagger.hilt.android.lifecycle.HiltViewModel;
import kotlinx.coroutines.flow.StateFlow;
import javax.inject.Inject;

@kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b!\b\u0086\b\u0018\u00002\u00020\u0001B\u0089\u0001\u0012\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00070\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b\u0012\b\b\u0002\u0010\r\u001a\u00020\u000b\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u000b\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\t\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0012\u00a2\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u00c6\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u0004H\u00c6\u0003J\u000f\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00070\u0003H\u00c6\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\tH\u00c6\u0003J\t\u0010'\u001a\u00020\u000bH\u00c6\u0003J\t\u0010(\u001a\u00020\u000bH\u00c6\u0003J\t\u0010)\u001a\u00020\u000bH\u00c6\u0003J\t\u0010*\u001a\u00020\u000bH\u00c6\u0003J\u000b\u0010+\u001a\u0004\u0018\u00010\tH\u00c6\u0003J\u000b\u0010,\u001a\u0004\u0018\u00010\tH\u00c6\u0003J\t\u0010-\u001a\u00020\u0012H\u00c6\u0003J\u008b\u0001\u0010.\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00070\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\r\u001a\u00020\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\u000b2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\u0011\u001a\u00020\u0012H\u00c6\u0001J\u0013\u0010/\u001a\u00020\u000b2\b\u00100\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u00101\u001a\u00020\u0012H\u00d6\u0001J\t\u00102\u001a\u00020\tH\u00d6\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00070\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0016R\u0013\u0010\b\u001a\u0004\u0018\u00010\t\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\n\u001a\u00020\u000b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0011\u0010\f\u001a\u00020\u000b\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u001dR\u0011\u0010\r\u001a\u00020\u000b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001dR\u0011\u0010\u000e\u001a\u00020\u000b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u001dR\u0013\u0010\u000f\u001a\u0004\u0018\u00010\t\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001bR\u0013\u0010\u0010\u001a\u0004\u0018\u00010\t\u00a2\u0006\b\n\u0000\u001a\u0004\b \u0010\u001bR\u0011\u0010\u0011\u001a\u00020\u0012\u00a2\u0006\b\n\u0000\u001a\u0004\b!\u0010\"\u00a8\u00063"}, d2 = {"Lcom/firststep/app/ui/reviews/ReviewUiState;", "", "posts", "", "Lcom/firststep/app/data/reviews/ReviewPost;", "selectedPost", "roasts", "Lcom/firststep/app/data/reviews/Roast;", "currentUserId", "", "hasUpvoted", "", "isPostLoading", "areRoastsLoading", "isSaving", "errorMessage", "createdPostId", "roastSubmissionCount", "", "<init>", "(Ljava/util/List;Lcom/firststep/app/data/reviews/ReviewPost;Ljava/util/List;Ljava/lang/String;ZZZZLjava/lang/String;Ljava/lang/String;I)V", "getPosts", "()Ljava/util/List;", "getSelectedPost", "()Lcom/firststep/app/data/reviews/ReviewPost;", "getRoasts", "getCurrentUserId", "()Ljava/lang/String;", "getHasUpvoted", "()Z", "getAreRoastsLoading", "getErrorMessage", "getCreatedPostId", "getRoastSubmissionCount", "()I", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "copy", "equals", "other", "hashCode", "toString", "app_debug"})
public final class ReviewUiState {
    @org.jetbrains.annotations.NotNull()
    private final java.util.List<com.firststep.app.data.reviews.ReviewPost> posts = null;
    @org.jetbrains.annotations.Nullable()
    private final com.firststep.app.data.reviews.ReviewPost selectedPost = null;
    @org.jetbrains.annotations.NotNull()
    private final java.util.List<com.firststep.app.data.reviews.Roast> roasts = null;
    @org.jetbrains.annotations.Nullable()
    private final java.lang.String currentUserId = null;
    private final boolean hasUpvoted = false;
    private final boolean isPostLoading = false;
    private final boolean areRoastsLoading = false;
    private final boolean isSaving = false;
    @org.jetbrains.annotations.Nullable()
    private final java.lang.String errorMessage = null;
    @org.jetbrains.annotations.Nullable()
    private final java.lang.String createdPostId = null;
    private final int roastSubmissionCount = 0;
    
    public ReviewUiState(@org.jetbrains.annotations.NotNull()
    java.util.List<com.firststep.app.data.reviews.ReviewPost> posts, @org.jetbrains.annotations.Nullable()
    com.firststep.app.data.reviews.ReviewPost selectedPost, @org.jetbrains.annotations.NotNull()
    java.util.List<com.firststep.app.data.reviews.Roast> roasts, @org.jetbrains.annotations.Nullable()
    java.lang.String currentUserId, boolean hasUpvoted, boolean isPostLoading, boolean areRoastsLoading, boolean isSaving, @org.jetbrains.annotations.Nullable()
    java.lang.String errorMessage, @org.jetbrains.annotations.Nullable()
    java.lang.String createdPostId, int roastSubmissionCount) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<com.firststep.app.data.reviews.ReviewPost> getPosts() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final com.firststep.app.data.reviews.ReviewPost getSelectedPost() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<com.firststep.app.data.reviews.Roast> getRoasts() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String getCurrentUserId() {
        return null;
    }
    
    public final boolean getHasUpvoted() {
        return false;
    }
    
    public final boolean isPostLoading() {
        return false;
    }
    
    public final boolean getAreRoastsLoading() {
        return false;
    }
    
    public final boolean isSaving() {
        return false;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String getErrorMessage() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String getCreatedPostId() {
        return null;
    }
    
    public final int getRoastSubmissionCount() {
        return 0;
    }
    
    public ReviewUiState() {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<com.firststep.app.data.reviews.ReviewPost> component1() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String component10() {
        return null;
    }
    
    public final int component11() {
        return 0;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final com.firststep.app.data.reviews.ReviewPost component2() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<com.firststep.app.data.reviews.Roast> component3() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String component4() {
        return null;
    }
    
    public final boolean component5() {
        return false;
    }
    
    public final boolean component6() {
        return false;
    }
    
    public final boolean component7() {
        return false;
    }
    
    public final boolean component8() {
        return false;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String component9() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.firststep.app.ui.reviews.ReviewUiState copy(@org.jetbrains.annotations.NotNull()
    java.util.List<com.firststep.app.data.reviews.ReviewPost> posts, @org.jetbrains.annotations.Nullable()
    com.firststep.app.data.reviews.ReviewPost selectedPost, @org.jetbrains.annotations.NotNull()
    java.util.List<com.firststep.app.data.reviews.Roast> roasts, @org.jetbrains.annotations.Nullable()
    java.lang.String currentUserId, boolean hasUpvoted, boolean isPostLoading, boolean areRoastsLoading, boolean isSaving, @org.jetbrains.annotations.Nullable()
    java.lang.String errorMessage, @org.jetbrains.annotations.Nullable()
    java.lang.String createdPostId, int roastSubmissionCount) {
        return null;
    }
    
    @java.lang.Override()
    public boolean equals(@org.jetbrains.annotations.Nullable()
    java.lang.Object other) {
        return false;
    }
    
    @java.lang.Override()
    public int hashCode() {
        return 0;
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.NotNull()
    public java.lang.String toString() {
        return null;
    }
}