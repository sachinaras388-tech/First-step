package com.firststep.app.data.unboxing;

import retrofit2.http.Body;
import retrofit2.http.POST;
import javax.inject.Inject;

@kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\b\b\u0001\u0010\u0004\u001a\u00020\u0005H\u00a7@\u00a2\u0006\u0002\u0010\u0006J\u0018\u0010\u0007\u001a\u00020\b2\b\b\u0001\u0010\u0004\u001a\u00020\tH\u00a7@\u00a2\u0006\u0002\u0010\n\u00a8\u0006\u000b\u00c0\u0006\u0003"}, d2 = {"Lcom/firststep/app/data/unboxing/AiTaskApi;", "", "generateTask", "Lcom/firststep/app/data/unboxing/MiniTask;", "request", "Lcom/firststep/app/data/unboxing/GenerateTaskRequest;", "(Lcom/firststep/app/data/unboxing/GenerateTaskRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "evaluateTask", "Lcom/firststep/app/data/unboxing/TaskEvaluation;", "Lcom/firststep/app/data/unboxing/EvaluateTaskRequest;", "(Lcom/firststep/app/data/unboxing/EvaluateTaskRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_debug"})
public abstract interface AiTaskApi {
    
    @retrofit2.http.POST(value = "api/generate-task")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object generateTask(@retrofit2.http.Body()
    @org.jetbrains.annotations.NotNull()
    com.firststep.app.data.unboxing.GenerateTaskRequest request, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.firststep.app.data.unboxing.MiniTask> $completion);
    
    @retrofit2.http.POST(value = "api/evaluate-task")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object evaluateTask(@retrofit2.http.Body()
    @org.jetbrains.annotations.NotNull()
    com.firststep.app.data.unboxing.EvaluateTaskRequest request, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.firststep.app.data.unboxing.TaskEvaluation> $completion);
}