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

@kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b#\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u008d\u0001\u0012\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\b\u0002\u0010\t\u001a\u00020\n\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n\u0012\b\b\u0002\u0010\f\u001a\u00020\n\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\b\u00a2\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u00c6\u0003J\u000f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u00c6\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u0004H\u00c6\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\bH\u00c6\u0003J\t\u0010#\u001a\u00020\nH\u00c6\u0003J\t\u0010$\u001a\u00020\nH\u00c6\u0003J\t\u0010%\u001a\u00020\nH\u00c6\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\bH\u00c6\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\bH\u00c6\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\bH\u00c6\u0003J\u000b\u0010)\u001a\u0004\u0018\u00010\bH\u00c6\u0003J\u008f\u0001\u0010*\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\f\u001a\u00020\n2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\bH\u00c6\u0001J\u0013\u0010+\u001a\u00020\n2\b\u0010,\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010-\u001a\u00020.H\u00d6\u0001J\t\u0010/\u001a\u00020\bH\u00d6\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\t\u001a\u00020\n\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u001aR\u0011\u0010\u000b\u001a\u00020\n\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u001aR\u0011\u0010\f\u001a\u00020\n\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u001aR\u0013\u0010\r\u001a\u0004\u0018\u00010\b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0019R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0019R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0019R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0019\u00a8\u00060"}, d2 = {"Lcom/firststep/app/ui/tasks/TaskUiState;", "", "openTasks", "", "Lcom/firststep/app/data/tasks/Task;", "myTasks", "selectedTask", "currentUserId", "", "isBoardLoading", "", "isMyTasksLoading", "isSaving", "errorMessage", "postedTaskId", "qualityWarningReason", "pendingSubmission", "<init>", "(Ljava/util/List;Ljava/util/List;Lcom/firststep/app/data/tasks/Task;Ljava/lang/String;ZZZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getOpenTasks", "()Ljava/util/List;", "getMyTasks", "getSelectedTask", "()Lcom/firststep/app/data/tasks/Task;", "getCurrentUserId", "()Ljava/lang/String;", "()Z", "getErrorMessage", "getPostedTaskId", "getQualityWarningReason", "getPendingSubmission", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "copy", "equals", "other", "hashCode", "", "toString", "app_debug"})
public final class TaskUiState {
    @org.jetbrains.annotations.NotNull()
    private final java.util.List<com.firststep.app.data.tasks.Task> openTasks = null;
    @org.jetbrains.annotations.NotNull()
    private final java.util.List<com.firststep.app.data.tasks.Task> myTasks = null;
    @org.jetbrains.annotations.Nullable()
    private final com.firststep.app.data.tasks.Task selectedTask = null;
    @org.jetbrains.annotations.Nullable()
    private final java.lang.String currentUserId = null;
    private final boolean isBoardLoading = false;
    private final boolean isMyTasksLoading = false;
    private final boolean isSaving = false;
    @org.jetbrains.annotations.Nullable()
    private final java.lang.String errorMessage = null;
    @org.jetbrains.annotations.Nullable()
    private final java.lang.String postedTaskId = null;
    @org.jetbrains.annotations.Nullable()
    private final java.lang.String qualityWarningReason = null;
    @org.jetbrains.annotations.Nullable()
    private final java.lang.String pendingSubmission = null;
    
    public TaskUiState(@org.jetbrains.annotations.NotNull()
    java.util.List<com.firststep.app.data.tasks.Task> openTasks, @org.jetbrains.annotations.NotNull()
    java.util.List<com.firststep.app.data.tasks.Task> myTasks, @org.jetbrains.annotations.Nullable()
    com.firststep.app.data.tasks.Task selectedTask, @org.jetbrains.annotations.Nullable()
    java.lang.String currentUserId, boolean isBoardLoading, boolean isMyTasksLoading, boolean isSaving, @org.jetbrains.annotations.Nullable()
    java.lang.String errorMessage, @org.jetbrains.annotations.Nullable()
    java.lang.String postedTaskId, @org.jetbrains.annotations.Nullable()
    java.lang.String qualityWarningReason, @org.jetbrains.annotations.Nullable()
    java.lang.String pendingSubmission) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<com.firststep.app.data.tasks.Task> getOpenTasks() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<com.firststep.app.data.tasks.Task> getMyTasks() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final com.firststep.app.data.tasks.Task getSelectedTask() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String getCurrentUserId() {
        return null;
    }
    
    public final boolean isBoardLoading() {
        return false;
    }
    
    public final boolean isMyTasksLoading() {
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
    public final java.lang.String getPostedTaskId() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String getQualityWarningReason() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String getPendingSubmission() {
        return null;
    }
    
    public TaskUiState() {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<com.firststep.app.data.tasks.Task> component1() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String component10() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String component11() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<com.firststep.app.data.tasks.Task> component2() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final com.firststep.app.data.tasks.Task component3() {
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
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String component8() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String component9() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.firststep.app.ui.tasks.TaskUiState copy(@org.jetbrains.annotations.NotNull()
    java.util.List<com.firststep.app.data.tasks.Task> openTasks, @org.jetbrains.annotations.NotNull()
    java.util.List<com.firststep.app.data.tasks.Task> myTasks, @org.jetbrains.annotations.Nullable()
    com.firststep.app.data.tasks.Task selectedTask, @org.jetbrains.annotations.Nullable()
    java.lang.String currentUserId, boolean isBoardLoading, boolean isMyTasksLoading, boolean isSaving, @org.jetbrains.annotations.Nullable()
    java.lang.String errorMessage, @org.jetbrains.annotations.Nullable()
    java.lang.String postedTaskId, @org.jetbrains.annotations.Nullable()
    java.lang.String qualityWarningReason, @org.jetbrains.annotations.Nullable()
    java.lang.String pendingSubmission) {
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