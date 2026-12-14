package com.firststep.app;

import android.os.Bundle;
import androidx.activity.ComponentActivity;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.runtime.Composable;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.navigation.NavType;
import com.firststep.app.ui.auth.AuthState;
import com.firststep.app.ui.auth.AuthViewModel;
import com.firststep.app.ui.settings.SettingsViewModel;
import com.firststep.app.ui.unboxing.UnboxingViewModel;
import com.firststep.app.ui.tasks.TaskViewModel;
import com.firststep.app.ui.reviews.ReviewViewModel;
import dagger.hilt.android.AndroidEntryPoint;

@kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0010\b\u00c2\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0015"}, d2 = {"Lcom/firststep/app/FirstStepRoutes;", "", "<init>", "()V", "Splash", "", "Login", "Onboarding", "Home", "TaskBoard", "Profile", "Settings", "JobUnboxing", "UnboxingTaskDetail", "Result", "PostTask", "MyTasks", "MarketplaceTaskDetail", "StreetReviewFeed", "PostReview", "ReviewDetail", "app_debug"})
final class FirstStepRoutes {
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String Splash = "splash";
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String Login = "login";
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String Onboarding = "onboarding";
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String Home = "home";
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String TaskBoard = "task-board";
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String Profile = "profile";
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String Settings = "settings";
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String JobUnboxing = "job-unboxing";
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String UnboxingTaskDetail = "unboxing-task-detail";
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String Result = "unboxing-result";
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String PostTask = "post-task";
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String MyTasks = "my-tasks";
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String MarketplaceTaskDetail = "marketplace-task-detail/{taskId}";
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String StreetReviewFeed = "street-review-feed";
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String PostReview = "post-review";
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String ReviewDetail = "review-detail/{postId}";
    @org.jetbrains.annotations.NotNull()
    public static final com.firststep.app.FirstStepRoutes INSTANCE = null;
    
    private FirstStepRoutes() {
        super();
    }
}