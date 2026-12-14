package com.firststep.app.ui.tasks;

import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.LazyColumn;
import androidx.compose.material3.CardDefaults;
import androidx.compose.runtime.Composable;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.text.font.FontWeight;
import com.firststep.app.data.tasks.Task;
import com.firststep.app.data.tasks.TaskCategories;
import java.text.DecimalFormat;

@kotlin.Metadata(mv = {2, 2, 0}, k = 2, xi = 48, d1 = {"\u00000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001aJ\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00010\u00052\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00010\b2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00010\b2\b\b\u0002\u0010\n\u001a\u00020\u000bH\u0007\u001a(\u0010\f\u001a\u00020\u00012\u0006\u0010\r\u001a\u00020\u000e2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00010\b2\b\b\u0002\u0010\n\u001a\u00020\u000bH\u0001\u001a\u0010\u0010\u0010\u001a\u00020\u00012\u0006\u0010\u0011\u001a\u00020\u0006H\u0001\u001a\u0010\u0010\u0012\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u000eH\u0000\u00a8\u0006\u0013"}, d2 = {"TaskBoardScreen", "", "viewModel", "Lcom/firststep/app/ui/tasks/TaskViewModel;", "onTaskSelected", "Lkotlin/Function1;", "", "onPostTask", "Lkotlin/Function0;", "onMyTasks", "modifier", "Landroidx/compose/ui/Modifier;", "TaskFeedCard", "task", "Lcom/firststep/app/data/tasks/Task;", "onClick", "PosterAvatar", "name", "formatBudget", "app_debug"})
public final class TaskBoardScreenKt {
    
    @androidx.compose.runtime.Composable()
    public static final void TaskBoardScreen(@org.jetbrains.annotations.NotNull()
    com.firststep.app.ui.tasks.TaskViewModel viewModel, @org.jetbrains.annotations.NotNull()
    kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> onTaskSelected, @org.jetbrains.annotations.NotNull()
    kotlin.jvm.functions.Function0<kotlin.Unit> onPostTask, @org.jetbrains.annotations.NotNull()
    kotlin.jvm.functions.Function0<kotlin.Unit> onMyTasks, @org.jetbrains.annotations.NotNull()
    androidx.compose.ui.Modifier modifier) {
    }
    
    @androidx.compose.runtime.Composable()
    public static final void TaskFeedCard(@org.jetbrains.annotations.NotNull()
    com.firststep.app.data.tasks.Task task, @org.jetbrains.annotations.NotNull()
    kotlin.jvm.functions.Function0<kotlin.Unit> onClick, @org.jetbrains.annotations.NotNull()
    androidx.compose.ui.Modifier modifier) {
    }
    
    @androidx.compose.runtime.Composable()
    public static final void PosterAvatar(@org.jetbrains.annotations.NotNull()
    java.lang.String name) {
    }
    
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String formatBudget(@org.jetbrains.annotations.NotNull()
    com.firststep.app.data.tasks.Task task) {
        return null;
    }
}