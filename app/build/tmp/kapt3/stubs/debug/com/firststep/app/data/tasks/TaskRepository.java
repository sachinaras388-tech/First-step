package com.firststep.app.data.tasks;

import com.google.firebase.Timestamp;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.ListenerRegistration;
import com.google.firebase.firestore.Query;
import kotlinx.coroutines.flow.Flow;
import retrofit2.http.Body;
import retrofit2.http.POST;
import javax.inject.Inject;
import javax.inject.Singleton;

@kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0014\u0010\u0006\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u0007H&J\u0014\u0010\n\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u0007H&J\u001c\u0010\u000b\u001a\u00020\f2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u00a6@\u00a2\u0006\u0002\u0010\u000eJ\u001c\u0010\u000f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u00072\u0006\u0010\u0010\u001a\u00020\u0003H&J\u0018\u0010\u0011\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0012\u001a\u00020\u0003H\u00a6@\u00a2\u0006\u0002\u0010\u0013J\u0016\u0010\u0014\u001a\u00020\t2\u0006\u0010\u0015\u001a\u00020\tH\u00a6@\u00a2\u0006\u0002\u0010\u0016J\u001e\u0010\u0017\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u0003H\u00a6@\u00a2\u0006\u0002\u0010\u0018J\u001e\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u00032\u0006\u0010\u001c\u001a\u00020\u0003H\u00a6@\u00a2\u0006\u0002\u0010\u0018J.\u0010\u001d\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u001e\u001a\u00020\u00032\u0006\u0010\u001f\u001a\u00020 H\u00a6@\u00a2\u0006\u0002\u0010!J\u001e\u0010\"\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u0003H\u00a6@\u00a2\u0006\u0002\u0010\u0018R\u0014\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005\u00a8\u0006#\u00c0\u0006\u0003"}, d2 = {"Lcom/firststep/app/data/tasks/TaskRepository;", "", "currentUserId", "", "getCurrentUserId", "()Ljava/lang/String;", "observeOpenTasks", "Lkotlinx/coroutines/flow/Flow;", "", "Lcom/firststep/app/data/tasks/Task;", "observeCachedOpenTasks", "cacheOpenTasks", "", "tasks", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "observeMyTasks", "uid", "getTask", "taskId", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "createTask", "task", "(Lcom/firststep/app/data/tasks/Task;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "acceptTask", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "checkSubmission", "Lcom/firststep/app/data/tasks/SubmissionCheckResponse;", "taskDescription", "submission", "submitTask", "answer", "qualityCheckPassed", "", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "completeTask", "app_debug"})
public abstract interface TaskRepository {
    
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.String getCurrentUserId();
    
    @org.jetbrains.annotations.NotNull()
    public abstract kotlinx.coroutines.flow.Flow<java.util.List<com.firststep.app.data.tasks.Task>> observeOpenTasks();
    
    @org.jetbrains.annotations.NotNull()
    public abstract kotlinx.coroutines.flow.Flow<java.util.List<com.firststep.app.data.tasks.Task>> observeCachedOpenTasks();
    
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object cacheOpenTasks(@org.jetbrains.annotations.NotNull()
    java.util.List<com.firststep.app.data.tasks.Task> tasks, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
    
    @org.jetbrains.annotations.NotNull()
    public abstract kotlinx.coroutines.flow.Flow<java.util.List<com.firststep.app.data.tasks.Task>> observeMyTasks(@org.jetbrains.annotations.NotNull()
    java.lang.String uid);
    
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object getTask(@org.jetbrains.annotations.NotNull()
    java.lang.String taskId, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.firststep.app.data.tasks.Task> $completion);
    
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object createTask(@org.jetbrains.annotations.NotNull()
    com.firststep.app.data.tasks.Task task, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.firststep.app.data.tasks.Task> $completion);
    
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object acceptTask(@org.jetbrains.annotations.NotNull()
    java.lang.String taskId, @org.jetbrains.annotations.NotNull()
    java.lang.String uid, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.firststep.app.data.tasks.Task> $completion);
    
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object checkSubmission(@org.jetbrains.annotations.NotNull()
    java.lang.String taskDescription, @org.jetbrains.annotations.NotNull()
    java.lang.String submission, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.firststep.app.data.tasks.SubmissionCheckResponse> $completion);
    
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object submitTask(@org.jetbrains.annotations.NotNull()
    java.lang.String taskId, @org.jetbrains.annotations.NotNull()
    java.lang.String uid, @org.jetbrains.annotations.NotNull()
    java.lang.String answer, boolean qualityCheckPassed, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.firststep.app.data.tasks.Task> $completion);
    
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object completeTask(@org.jetbrains.annotations.NotNull()
    java.lang.String taskId, @org.jetbrains.annotations.NotNull()
    java.lang.String uid, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.firststep.app.data.tasks.Task> $completion);
}