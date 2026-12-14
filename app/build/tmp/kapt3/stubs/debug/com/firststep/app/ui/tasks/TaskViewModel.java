package com.firststep.app.ui.tasks;

import androidx.lifecycle.ViewModel;
import com.firststep.app.data.tasks.Task;
import com.firststep.app.data.tasks.TaskCategories;
import com.firststep.app.data.tasks.TaskRepository;
import com.firststep.app.data.tasks.TaskStatus;
import com.firststep.app.data.analytics.AnalyticsTracker;
import dagger.hilt.android.lifecycle.HiltViewModel;
import java.time.LocalDate;
import kotlinx.coroutines.flow.StateFlow;
import javax.inject.Inject;

@kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\f\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\u0013\u001a\u00020\u00142\b\b\u0002\u0010\u0015\u001a\u00020\u0016J\u0006\u0010\u0017\u001a\u00020\u0014J\u0006\u0010\u0018\u001a\u00020\u0014J\u000e\u0010\u0019\u001a\u00020\u00142\u0006\u0010\u001a\u001a\u00020\u001bJ>\u0010\u001c\u001a\u00020\u00142\u0006\u0010\u001d\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\u001b2\u0006\u0010\u001f\u001a\u00020\u001b2\u0006\u0010 \u001a\u00020\u001b2\u0006\u0010!\u001a\u00020\u001b2\u0006\u0010\"\u001a\u00020\u001b2\u0006\u0010#\u001a\u00020\u001bJ\u0006\u0010$\u001a\u00020\u0014J\u000e\u0010%\u001a\u00020\u00142\u0006\u0010&\u001a\u00020'J\u0006\u0010(\u001a\u00020\u0014J\u000e\u0010)\u001a\u00020\u00142\u0006\u0010*\u001a\u00020\u001bJ\u0006\u0010+\u001a\u00020\u0014J\u0006\u0010,\u001a\u00020\u0014J\u0006\u0010-\u001a\u00020\u0014J\u0006\u0010.\u001a\u00020\u0014J.\u0010/\u001a\u00020\u00142\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u00100\u001a\u00020\u001b2\u0006\u0010*\u001a\u00020\u001b2\u0006\u00101\u001a\u00020\u0016H\u0082@\u00a2\u0006\u0002\u00102R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\f\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0010X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0010X\u0082\u000e\u00a2\u0006\u0002\n\u0000\u00a8\u00063"}, d2 = {"Lcom/firststep/app/ui/tasks/TaskViewModel;", "Landroidx/lifecycle/ViewModel;", "repository", "Lcom/firststep/app/data/tasks/TaskRepository;", "analyticsTracker", "Lcom/firststep/app/data/analytics/AnalyticsTracker;", "<init>", "(Lcom/firststep/app/data/tasks/TaskRepository;Lcom/firststep/app/data/analytics/AnalyticsTracker;)V", "_uiState", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/firststep/app/ui/tasks/TaskUiState;", "uiState", "Lkotlinx/coroutines/flow/StateFlow;", "getUiState", "()Lkotlinx/coroutines/flow/StateFlow;", "openTasksJob", "Lkotlinx/coroutines/Job;", "cachedTasksJob", "myTasksJob", "startObservingTasks", "", "forceRefresh", "", "retryLoading", "stopObservingTasks", "loadTask", "taskId", "", "createTask", "title", "description", "budgetText", "currency", "timeEstimateText", "deadline", "category", "clearPostedTaskId", "loadTaskForDetails", "task", "Lcom/firststep/app/data/tasks/Task;", "acceptSelectedTask", "submitAnswer", "answer", "confirmLowQualitySubmission", "cancelLowQualitySubmission", "markTaskCompleted", "clearError", "persistSubmission", "uid", "qualityCheckPassed", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_debug"})
@dagger.hilt.android.lifecycle.HiltViewModel()
public final class TaskViewModel extends androidx.lifecycle.ViewModel {
    @org.jetbrains.annotations.NotNull()
    private final com.firststep.app.data.tasks.TaskRepository repository = null;
    @org.jetbrains.annotations.NotNull()
    private final com.firststep.app.data.analytics.AnalyticsTracker analyticsTracker = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.MutableStateFlow<com.firststep.app.ui.tasks.TaskUiState> _uiState = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<com.firststep.app.ui.tasks.TaskUiState> uiState = null;
    @org.jetbrains.annotations.Nullable()
    private kotlinx.coroutines.Job openTasksJob;
    @org.jetbrains.annotations.Nullable()
    private kotlinx.coroutines.Job cachedTasksJob;
    @org.jetbrains.annotations.Nullable()
    private kotlinx.coroutines.Job myTasksJob;
    
    @javax.inject.Inject()
    public TaskViewModel(@org.jetbrains.annotations.NotNull()
    com.firststep.app.data.tasks.TaskRepository repository, @org.jetbrains.annotations.NotNull()
    com.firststep.app.data.analytics.AnalyticsTracker analyticsTracker) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<com.firststep.app.ui.tasks.TaskUiState> getUiState() {
        return null;
    }
    
    public final void startObservingTasks(boolean forceRefresh) {
    }
    
    public final void retryLoading() {
    }
    
    public final void stopObservingTasks() {
    }
    
    public final void loadTask(@org.jetbrains.annotations.NotNull()
    java.lang.String taskId) {
    }
    
    public final void createTask(@org.jetbrains.annotations.NotNull()
    java.lang.String title, @org.jetbrains.annotations.NotNull()
    java.lang.String description, @org.jetbrains.annotations.NotNull()
    java.lang.String budgetText, @org.jetbrains.annotations.NotNull()
    java.lang.String currency, @org.jetbrains.annotations.NotNull()
    java.lang.String timeEstimateText, @org.jetbrains.annotations.NotNull()
    java.lang.String deadline, @org.jetbrains.annotations.NotNull()
    java.lang.String category) {
    }
    
    public final void clearPostedTaskId() {
    }
    
    public final void loadTaskForDetails(@org.jetbrains.annotations.NotNull()
    com.firststep.app.data.tasks.Task task) {
    }
    
    public final void acceptSelectedTask() {
    }
    
    public final void submitAnswer(@org.jetbrains.annotations.NotNull()
    java.lang.String answer) {
    }
    
    public final void confirmLowQualitySubmission() {
    }
    
    public final void cancelLowQualitySubmission() {
    }
    
    public final void markTaskCompleted() {
    }
    
    public final void clearError() {
    }
    
    private final java.lang.Object persistSubmission(java.lang.String taskId, java.lang.String uid, java.lang.String answer, boolean qualityCheckPassed, kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
        return null;
    }
}