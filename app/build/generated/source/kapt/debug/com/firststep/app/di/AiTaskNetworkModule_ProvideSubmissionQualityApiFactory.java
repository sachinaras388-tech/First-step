package com.firststep.app.di;

import com.firststep.app.data.tasks.SubmissionQualityApi;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import retrofit2.Retrofit;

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
public final class AiTaskNetworkModule_ProvideSubmissionQualityApiFactory implements Factory<SubmissionQualityApi> {
  private final Provider<Retrofit> retrofitProvider;

  private AiTaskNetworkModule_ProvideSubmissionQualityApiFactory(
      Provider<Retrofit> retrofitProvider) {
    this.retrofitProvider = retrofitProvider;
  }

  @Override
  public SubmissionQualityApi get() {
    return provideSubmissionQualityApi(retrofitProvider.get());
  }

  public static AiTaskNetworkModule_ProvideSubmissionQualityApiFactory create(
      Provider<Retrofit> retrofitProvider) {
    return new AiTaskNetworkModule_ProvideSubmissionQualityApiFactory(retrofitProvider);
  }

  public static SubmissionQualityApi provideSubmissionQualityApi(Retrofit retrofit) {
    return Preconditions.checkNotNullFromProvides(AiTaskNetworkModule.INSTANCE.provideSubmissionQualityApi(retrofit));
  }
}
