package com.firststep.app.data.unboxing;

import retrofit2.http.Body;
import retrofit2.http.POST;
import javax.inject.Inject;

@kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0004\b\u0004\u0010\u0005J\u001e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0096@\u00a2\u0006\u0002\u0010\fJ&\u0010\r\u001a\u00020\u000e2\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u0011H\u0096@\u00a2\u0006\u0002\u0010\u0012R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0013"}, d2 = {"Lcom/firststep/app/data/unboxing/AiTaskRepositoryImpl;", "Lcom/firststep/app/data/unboxing/AiTaskRepository;", "api", "Lcom/firststep/app/data/unboxing/AiTaskApi;", "<init>", "(Lcom/firststep/app/data/unboxing/AiTaskApi;)V", "generateTask", "Lcom/firststep/app/data/unboxing/MiniTask;", "role", "Lcom/firststep/app/data/unboxing/Role;", "skillLevel", "Lcom/firststep/app/data/unboxing/UserSkillLevel;", "(Lcom/firststep/app/data/unboxing/Role;Lcom/firststep/app/data/unboxing/UserSkillLevel;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "evaluateTask", "Lcom/firststep/app/data/unboxing/TaskEvaluation;", "task", "answer", "", "(Lcom/firststep/app/data/unboxing/Role;Lcom/firststep/app/data/unboxing/MiniTask;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_debug"})
public final class AiTaskRepositoryImpl implements com.firststep.app.data.unboxing.AiTaskRepository {
    @org.jetbrains.annotations.NotNull()
    private final com.firststep.app.data.unboxing.AiTaskApi api = null;
    
    @javax.inject.Inject()
    public AiTaskRepositoryImpl(@org.jetbrains.annotations.NotNull()
    com.firststep.app.data.unboxing.AiTaskApi api) {
        super();
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.Nullable()
    public java.lang.Object generateTask(@org.jetbrains.annotations.NotNull()
    com.firststep.app.data.unboxing.Role role, @org.jetbrains.annotations.NotNull()
    com.firststep.app.data.unboxing.UserSkillLevel skillLevel, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.firststep.app.data.unboxing.MiniTask> $completion) {
        return null;
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.Nullable()
    public java.lang.Object evaluateTask(@org.jetbrains.annotations.NotNull()
    com.firststep.app.data.unboxing.Role role, @org.jetbrains.annotations.NotNull()
    com.firststep.app.data.unboxing.MiniTask task, @org.jetbrains.annotations.NotNull()
    java.lang.String answer, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.firststep.app.data.unboxing.TaskEvaluation> $completion) {
        return null;
    }
}