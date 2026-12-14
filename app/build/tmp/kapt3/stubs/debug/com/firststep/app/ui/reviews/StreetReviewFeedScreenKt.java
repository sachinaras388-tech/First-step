package com.firststep.app.ui.reviews;

import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.LazyColumn;
import androidx.compose.material3.CardDefaults;
import androidx.compose.runtime.Composable;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.ContentScale;
import com.firststep.app.data.reviews.ReviewPost;

@kotlin.Metadata(mv = {2, 2, 0}, k = 2, xi = 48, d1 = {"\u0000.\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a<\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00010\u00072\b\b\u0002\u0010\t\u001a\u00020\nH\u0007\u001a\u001e\u0010\u000b\u001a\u00020\u00012\u0006\u0010\f\u001a\u00020\r2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005H\u0001\u001a\u0010\u0010\u000f\u001a\u00020\u00012\u0006\u0010\u0010\u001a\u00020\bH\u0003\u00a8\u0006\u0011"}, d2 = {"StreetReviewFeedScreen", "", "viewModel", "Lcom/firststep/app/ui/reviews/ReviewViewModel;", "onPostReview", "Lkotlin/Function0;", "onReviewSelected", "Lkotlin/Function1;", "", "modifier", "Landroidx/compose/ui/Modifier;", "ReviewPostCard", "post", "Lcom/firststep/app/data/reviews/ReviewPost;", "onClick", "ReviewMetric", "label", "app_debug"})
public final class StreetReviewFeedScreenKt {
    
    @androidx.compose.runtime.Composable()
    public static final void StreetReviewFeedScreen(@org.jetbrains.annotations.NotNull()
    com.firststep.app.ui.reviews.ReviewViewModel viewModel, @org.jetbrains.annotations.NotNull()
    kotlin.jvm.functions.Function0<kotlin.Unit> onPostReview, @org.jetbrains.annotations.NotNull()
    kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> onReviewSelected, @org.jetbrains.annotations.NotNull()
    androidx.compose.ui.Modifier modifier) {
    }
    
    @androidx.compose.runtime.Composable()
    public static final void ReviewPostCard(@org.jetbrains.annotations.NotNull()
    com.firststep.app.data.reviews.ReviewPost post, @org.jetbrains.annotations.NotNull()
    kotlin.jvm.functions.Function0<kotlin.Unit> onClick) {
    }
    
    @androidx.compose.runtime.Composable()
    private static final void ReviewMetric(java.lang.String label) {
    }
}