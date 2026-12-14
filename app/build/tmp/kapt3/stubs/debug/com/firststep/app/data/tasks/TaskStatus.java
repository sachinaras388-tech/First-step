package com.firststep.app.data.tasks;

import com.google.firebase.Timestamp;
import com.google.firebase.firestore.IgnoreExtraProperties;

@kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\t"}, d2 = {"Lcom/firststep/app/data/tasks/TaskStatus;", "", "<init>", "()V", "OPEN", "", "ACCEPTED", "SUBMITTED", "COMPLETED", "app_debug"})
public final class TaskStatus {
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String OPEN = "open";
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String ACCEPTED = "accepted";
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String SUBMITTED = "submitted";
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String COMPLETED = "completed";
    @org.jetbrains.annotations.NotNull()
    public static final com.firststep.app.data.tasks.TaskStatus INSTANCE = null;
    
    private TaskStatus() {
        super();
    }
}