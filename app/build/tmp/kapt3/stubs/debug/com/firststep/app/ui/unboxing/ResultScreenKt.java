package com.firststep.app.ui.unboxing;

import android.content.Intent;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.runtime.Composable;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Brush;
import androidx.core.content.FileProvider;
import com.firststep.app.data.unboxing.Role;
import com.firststep.app.data.unboxing.TaskEvaluation;
import kotlinx.coroutines.Dispatchers;
import java.io.File;
import java.io.FileOutputStream;
import java.util.Locale;

@kotlin.Metadata(mv = {2, 2, 0}, k = 2, xi = 48, d1 = {"\u0000>\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0002\u001a(\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007H\u0007\u001a\u0018\u0010\b\u001a\u00020\u00012\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0003\u001a\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0002\u001a&\u0010\u0011\u001a\u00020\u00012\u0006\u0010\u0012\u001a\u00020\u000e2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00142\u0006\u0010\u0015\u001a\u00020\u000eH\u0003\u00a8\u0006\u0016"}, d2 = {"ResultScreen", "", "viewModel", "Lcom/firststep/app/ui/unboxing/UnboxingViewModel;", "onTryAnotherRole", "Lkotlin/Function0;", "modifier", "Landroidx/compose/ui/Modifier;", "ShareResultCard", "role", "Lcom/firststep/app/data/unboxing/Role;", "evaluation", "Lcom/firststep/app/data/unboxing/TaskEvaluation;", "formatScore", "", "score", "", "FeedbackSection", "title", "items", "", "emptyMessage", "app_debug"})
public final class ResultScreenKt {
    
    @androidx.compose.runtime.Composable()
    public static final void ResultScreen(@org.jetbrains.annotations.NotNull()
    com.firststep.app.ui.unboxing.UnboxingViewModel viewModel, @org.jetbrains.annotations.NotNull()
    kotlin.jvm.functions.Function0<kotlin.Unit> onTryAnotherRole, @org.jetbrains.annotations.NotNull()
    androidx.compose.ui.Modifier modifier) {
    }
    
    @androidx.compose.runtime.Composable()
    private static final void ShareResultCard(com.firststep.app.data.unboxing.Role role, com.firststep.app.data.unboxing.TaskEvaluation evaluation) {
    }
    
    private static final java.lang.String formatScore(double score) {
        return null;
    }
    
    @androidx.compose.runtime.Composable()
    private static final void FeedbackSection(java.lang.String title, java.util.List<java.lang.String> items, java.lang.String emptyMessage) {
    }
}