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

@kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\b\b\u0001\u0010\u0004\u001a\u00020\u0005H\u00a7@\u00a2\u0006\u0002\u0010\u0006\u00a8\u0006\u0007\u00c0\u0006\u0003"}, d2 = {"Lcom/firststep/app/data/tasks/SubmissionQualityApi;", "", "checkSubmission", "Lcom/firststep/app/data/tasks/SubmissionCheckResponse;", "request", "Lcom/firststep/app/data/tasks/SubmissionCheckRequest;", "(Lcom/firststep/app/data/tasks/SubmissionCheckRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_debug"})
public abstract interface SubmissionQualityApi {
    
    @retrofit2.http.POST(value = "api/check-submission")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object checkSubmission(@retrofit2.http.Body()
    @org.jetbrains.annotations.NotNull()
    com.firststep.app.data.tasks.SubmissionCheckRequest request, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.firststep.app.data.tasks.SubmissionCheckResponse> $completion);
}