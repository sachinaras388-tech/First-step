package com.firststep.app.data.unboxing;

import retrofit2.http.Body;
import retrofit2.http.POST;
import javax.inject.Inject;

@kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u001e\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u00a6@\u00a2\u0006\u0002\u0010\bJ&\u0010\t\u001a\u00020\n2\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\rH\u00a6@\u00a2\u0006\u0002\u0010\u000e\u00a8\u0006\u000f\u00c0\u0006\u0003"}, d2 = {"Lcom/firststep/app/data/unboxing/AiTaskRepository;", "", "generateTask", "Lcom/firststep/app/data/unboxing/MiniTask;", "role", "Lcom/firststep/app/data/unboxing/Role;", "skillLevel", "Lcom/firststep/app/data/unboxing/UserSkillLevel;", "(Lcom/firststep/app/data/unboxing/Role;Lcom/firststep/app/data/unboxing/UserSkillLevel;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "evaluateTask", "Lcom/firststep/app/data/unboxing/TaskEvaluation;", "task", "answer", "", "(Lcom/firststep/app/data/unboxing/Role;Lcom/firststep/app/data/unboxing/MiniTask;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_debug"})
public abstract interface AiTaskRepository {
    
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object generateTask(@org.jetbrains.annotations.NotNull()
    com.firststep.app.data.unboxing.Role role, @org.jetbrains.annotations.NotNull()
    com.firststep.app.data.unboxing.UserSkillLevel skillLevel, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.firststep.app.data.unboxing.MiniTask> $completion);
    
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object evaluateTask(@org.jetbrains.annotations.NotNull()
    com.firststep.app.data.unboxing.Role role, @org.jetbrains.annotations.NotNull()
    com.firststep.app.data.unboxing.MiniTask task, @org.jetbrains.annotations.NotNull()
    java.lang.String answer, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.firststep.app.data.unboxing.TaskEvaluation> $completion);
}