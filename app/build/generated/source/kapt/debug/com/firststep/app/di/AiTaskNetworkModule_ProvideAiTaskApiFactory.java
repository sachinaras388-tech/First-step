package com.firststep.app.di;

import com.firststep.app.data.unboxing.AiTaskApi;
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
public final class AiTaskNetworkModule_ProvideAiTaskApiFactory implements Factory<AiTaskApi> {
  private final Provider<Retrofit> retrofitProvider;

  private AiTaskNetworkModule_ProvideAiTaskApiFactory(Provider<Retrofit> retrofitProvider) {
    this.retrofitProvider = retrofitProvider;
  }

  @Override
  public AiTaskApi get() {
    return provideAiTaskApi(retrofitProvider.get());
  }

  public static AiTaskNetworkModule_ProvideAiTaskApiFactory create(
      Provider<Retrofit> retrofitProvider) {
    return new AiTaskNetworkModule_ProvideAiTaskApiFactory(retrofitProvider);
  }

  public static AiTaskApi provideAiTaskApi(Retrofit retrofit) {
    return Preconditions.checkNotNullFromProvides(AiTaskNetworkModule.INSTANCE.provideAiTaskApi(retrofit));
  }
}
