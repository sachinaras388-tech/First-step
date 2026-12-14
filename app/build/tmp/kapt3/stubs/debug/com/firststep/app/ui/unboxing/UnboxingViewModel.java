package com.firststep.app.ui.unboxing;

import androidx.lifecycle.ViewModel;
import com.firststep.app.data.analytics.AnalyticsTracker;
import com.firststep.app.data.unboxing.AiTaskRepository;
import com.firststep.app.data.unboxing.MiniTask;
import com.firststep.app.data.unboxing.Role;
import com.firststep.app.data.unboxing.TaskEvaluation;
import com.firststep.app.data.unboxing.UserSkillLevel;
import dagger.hilt.android.lifecycle.HiltViewModel;
import kotlinx.coroutines.flow.StateFlow;
import javax.inject.Inject;

@kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014J\u000e\u0010\u0015\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u0017J\u000e\u0010\u0018\u001a\u00020\u00122\u0006\u0010\u0019\u001a\u00020\u001aJ\u0006\u0010\u001b\u001a\u00020\u0012J\u0006\u0010\u001c\u001a\u00020\u0012J\b\u0010\u001d\u001a\u00020\u0012H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\f\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0082\u000e\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u001e"}, d2 = {"Lcom/firststep/app/ui/unboxing/UnboxingViewModel;", "Landroidx/lifecycle/ViewModel;", "repository", "Lcom/firststep/app/data/unboxing/AiTaskRepository;", "analyticsTracker", "Lcom/firststep/app/data/analytics/AnalyticsTracker;", "<init>", "(Lcom/firststep/app/data/unboxing/AiTaskRepository;Lcom/firststep/app/data/analytics/AnalyticsTracker;)V", "_uiState", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/firststep/app/ui/unboxing/UnboxingUiState;", "uiState", "Lkotlinx/coroutines/flow/StateFlow;", "getUiState", "()Lkotlinx/coroutines/flow/StateFlow;", "timerJob", "Lkotlinx/coroutines/Job;", "setSkillLevel", "", "skillLevel", "Lcom/firststep/app/data/unboxing/UserSkillLevel;", "generateTask", "role", "Lcom/firststep/app/data/unboxing/Role;", "submitAnswer", "answer", "", "clearSession", "clearError", "startTimer", "app_debug"})
@dagger.hilt.android.lifecycle.HiltViewModel()
public final class UnboxingViewModel extends androidx.lifecycle.ViewModel {
    @org.jetbrains.annotations.NotNull()
    private final com.firststep.app.data.unboxing.AiTaskRepository repository = null;
    @org.jetbrains.annotations.NotNull()
    private final com.firststep.app.data.analytics.AnalyticsTracker analyticsTracker = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.MutableStateFlow<com.firststep.app.ui.unboxing.UnboxingUiState> _uiState = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<com.firststep.app.ui.unboxing.UnboxingUiState> uiState = null;
    @org.jetbrains.annotations.Nullable()
    private kotlinx.coroutines.Job timerJob;
    
    @javax.inject.Inject()
    public UnboxingViewModel(@org.jetbrains.annotations.NotNull()
    com.firststep.app.data.unboxing.AiTaskRepository repository, @org.jetbrains.annotations.NotNull()
    com.firststep.app.data.analytics.AnalyticsTracker analyticsTracker) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<com.firststep.app.ui.unboxing.UnboxingUiState> getUiState() {
        return null;
    }
    
    public final void setSkillLevel(@org.jetbrains.annotations.NotNull()
    com.firststep.app.data.unboxing.UserSkillLevel skillLevel) {
    }
    
    public final void generateTask(@org.jetbrains.annotations.NotNull()
    com.firststep.app.data.unboxing.Role role) {
    }
    
    public final void submitAnswer(@org.jetbrains.annotations.NotNull()
    java.lang.String answer) {
    }
    
    public final void clearSession() {
    }
    
    public final void clearError() {
    }
    
    private final void startTimer() {
    }
}