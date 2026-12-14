package com.firststep.app.data.reviews;

import android.content.Context;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.storage.FirebaseStorage;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Provider;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;

@ScopeMetadata("javax.inject.Singleton")
@QualifierMetadata("dagger.hilt.android.qualifiers.ApplicationContext")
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
public final class FirestoreReviewRepository_Factory implements Factory<FirestoreReviewRepository> {
  private final Provider<FirebaseFirestore> firestoreProvider;

  private final Provider<FirebaseAuth> firebaseAuthProvider;

  private final Provider<FirebaseStorage> storageProvider;

  private final Provider<Context> contextProvider;

  private FirestoreReviewRepository_Factory(Provider<FirebaseFirestore> firestoreProvider,
      Provider<FirebaseAuth> firebaseAuthProvider, Provider<FirebaseStorage> storageProvider,
      Provider<Context> contextProvider) {
    this.firestoreProvider = firestoreProvider;
    this.firebaseAuthProvider = firebaseAuthProvider;
    this.storageProvider = storageProvider;
    this.contextProvider = contextProvider;
  }

  @Override
  public FirestoreReviewRepository get() {
    return newInstance(firestoreProvider.get(), firebaseAuthProvider.get(), storageProvider.get(), contextProvider.get());
  }

  public static FirestoreReviewRepository_Factory create(
      Provider<FirebaseFirestore> firestoreProvider, Provider<FirebaseAuth> firebaseAuthProvider,
      Provider<FirebaseStorage> storageProvider, Provider<Context> contextProvider) {
    return new FirestoreReviewRepository_Factory(firestoreProvider, firebaseAuthProvider, storageProvider, contextProvider);
  }

  public static FirestoreReviewRepository newInstance(FirebaseFirestore firestore,
      FirebaseAuth firebaseAuth, FirebaseStorage storage, Context context) {
    return new FirestoreReviewRepository(firestore, firebaseAuth, storage, context);
  }
}
