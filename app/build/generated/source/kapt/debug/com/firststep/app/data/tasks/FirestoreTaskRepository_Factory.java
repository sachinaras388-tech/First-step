package com.firststep.app.data.tasks;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.firestore.FirebaseFirestore;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Provider;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;

@ScopeMetadata("javax.inject.Singleton")
@QualifierMetadata
@DaggerGenerated
@Generated(
    value = "dagger.internal.codegen.ComponentProcessor",
    comments = "https://dagger.dev"
)
@SuppressWarnings({
    "unchecked",
    "rawtypes",
    "KotlinInternal",
    "KotlinInternalInJava",
    "cast",
    "deprecation",
    "nullness:initialization.field.uninitialized"
})
public final class FirestoreTaskRepository_Factory implements Factory<FirestoreTaskRepository> {
  private final Provider<FirebaseFirestore> firestoreProvider;

  private final Provider<FirebaseAuth> firebaseAuthProvider;

  private final Provider<SubmissionQualityApi> qualityApiProvider;

  private FirestoreTaskRepository_Factory(Provider<FirebaseFirestore> firestoreProvider,
      Provider<FirebaseAuth> firebaseAuthProvider,
      Provider<SubmissionQualityApi> qualityApiProvider) {
    this.firestoreProvider = firestoreProvider;
    this.firebaseAuthProvider = firebaseAuthProvider;
    this.qualityApiProvider = qualityApiProvider;
  }

  @Override
  public FirestoreTaskRepository get() {
    return newInstance(firestoreProvider.get(), firebaseAuthProvider.get(), qualityApiProvider.get());
  }

  public static FirestoreTaskRepository_Factory create(
      Provider<FirebaseFirestore> firestoreProvider, Provider<FirebaseAuth> firebaseAuthProvider,
      Provider<SubmissionQualityApi> qualityApiProvider) {
    return new FirestoreTaskRepository_Factory(firestoreProvider, firebaseAuthProvider, qualityApiProvider);
  }

  public static FirestoreTaskRepository newInstance(FirebaseFirestore firestore,
      FirebaseAuth firebaseAuth, SubmissionQualityApi qualityApi) {
    return new FirestoreTaskRepository(firestore, firebaseAuth, qualityApi);
  }
}
