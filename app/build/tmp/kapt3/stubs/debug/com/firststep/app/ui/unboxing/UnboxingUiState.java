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

@kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u001c\b\u0086\b\u0018\u00002\u00020\u0001BU\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b\u0012\b\b\u0002\u0010\f\u001a\u00020\r\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u00a2\u0006\u0004\b\u0010\u0010\u0011J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\t\u0010 \u001a\u00020\u0005H\u00c6\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u0007H\u00c6\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\tH\u00c6\u0003J\t\u0010#\u001a\u00020\u000bH\u00c6\u0003J\t\u0010$\u001a\u00020\rH\u00c6\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\u000fH\u00c6\u0003JW\u0010&\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u00c6\u0001J\u0013\u0010'\u001a\u00020\r2\b\u0010(\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010)\u001a\u00020\u000bH\u00d6\u0001J\t\u0010*\u001a\u00020\u000fH\u00d6\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0013\u0010\b\u001a\u0004\u0018\u00010\t\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\n\u001a\u00020\u000b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\f\u001a\u00020\r\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u001cR\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001e\u00a8\u0006+"}, d2 = {"Lcom/firststep/app/ui/unboxing/UnboxingUiState;", "", "selectedRole", "Lcom/firststep/app/data/unboxing/Role;", "skillLevel", "Lcom/firststep/app/data/unboxing/UserSkillLevel;", "task", "Lcom/firststep/app/data/unboxing/MiniTask;", "evaluation", "Lcom/firststep/app/data/unboxing/TaskEvaluation;", "remainingSeconds", "", "isLoading", "", "errorMessage", "", "<init>", "(Lcom/firststep/app/data/unboxing/Role;Lcom/firststep/app/data/unboxing/UserSkillLevel;Lcom/firststep/app/data/unboxing/MiniTask;Lcom/firststep/app/data/unboxing/TaskEvaluation;IZLjava/lang/String;)V", "getSelectedRole", "()Lcom/firststep/app/data/unboxing/Role;", "getSkillLevel", "()Lcom/firststep/app/data/unboxing/UserSkillLevel;", "getTask", "()Lcom/firststep/app/data/unboxing/MiniTask;", "getEvaluation", "()Lcom/firststep/app/data/unboxing/TaskEvaluation;", "getRemainingSeconds", "()I", "()Z", "getErrorMessage", "()Ljava/lang/String;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "other", "hashCode", "toString", "app_debug"})
public final class UnboxingUiState {
    @org.jetbrains.annotations.Nullable()
    private final com.firststep.app.data.unboxing.Role selectedRole = null;
    @org.jetbrains.annotations.NotNull()
    private final com.firststep.app.data.unboxing.UserSkillLevel skillLevel = null;
    @org.jetbrains.annotations.Nullable()
    private final com.firststep.app.data.unboxing.MiniTask task = null;
    @org.jetbrains.annotations.Nullable()
    private final com.firststep.app.data.unboxing.TaskEvaluation evaluation = null;
    private final int remainingSeconds = 0;
    private final boolean isLoading = false;
    @org.jetbrains.annotations.Nullable()
    private final java.lang.String errorMessage = null;
    
    public UnboxingUiState(@org.jetbrains.annotations.Nullable()
    com.firststep.app.data.unboxing.Role selectedRole, @org.jetbrains.annotations.NotNull()
    com.firststep.app.data.unboxing.UserSkillLevel skillLevel, @org.jetbrains.annotations.Nullable()
    com.firststep.app.data.unboxing.MiniTask task, @org.jetbrains.annotations.Nullable()
    com.firststep.app.data.unboxing.TaskEvaluation evaluation, int remainingSeconds, boolean isLoading, @org.jetbrains.annotations.Nullable()
    java.lang.String errorMessage) {
        super();
    }
    
    @org.jetbrains.annotations.Nullable()
    public final com.firststep.app.data.unboxing.Role getSelectedRole() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.firststep.app.data.unboxing.UserSkillLevel getSkillLevel() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final com.firststep.app.data.unboxing.MiniTask getTask() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final com.firststep.app.data.unboxing.TaskEvaluation getEvaluation() {
        return null;
    }
    
    public final int getRemainingSeconds() {
        return 0;
    }
    
    public final boolean isLoading() {
        return false;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String getErrorMessage() {
        return null;
    }
    
    public UnboxingUiState() {
        super();
    }
    
    @org.jetbrains.annotations.Nullable()
    public final com.firststep.app.data.unboxing.Role component1() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.firststep.app.data.unboxing.UserSkillLevel component2() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final com.firststep.app.data.unboxing.MiniTask component3() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final com.firststep.app.data.unboxing.TaskEvaluation component4() {
        return null;
    }
    
    public final int component5() {
        return 0;
    }
    
    public final boolean component6() {
        return false;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String component7() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.firststep.app.ui.unboxing.UnboxingUiState copy(@org.jetbrains.annotations.Nullable()
    com.firststep.app.data.unboxing.Role selectedRole, @org.jetbrains.annotations.NotNull()
    com.firststep.app.data.unboxing.UserSkillLevel skillLevel, @org.jetbrains.annotations.Nullable()
    com.firststep.app.data.unboxing.MiniTask task, @org.jetbrains.annotations.Nullable()
    com.firststep.app.data.unboxing.TaskEvaluation evaluation, int remainingSeconds, boolean isLoading, @org.jetbrains.annotations.Nullable()
    java.lang.String errorMessage) {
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