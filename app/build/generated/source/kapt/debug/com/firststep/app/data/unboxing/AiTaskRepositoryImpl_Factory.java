package com.firststep.app.data.unboxing;

import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Provider;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;

@ScopeMetadata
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
public final class AiTaskRepositoryImpl_Factory implements Factory<AiTaskRepositoryImpl> {
  private final Provider<AiTaskApi> apiProvider;

  private AiTaskRepositoryImpl_Factory(Provider<AiTaskApi> apiProvider) {
    this.apiProvider = apiProvider;
  }

  @Override
  public AiTaskRepositoryImpl get() {
    return newInstance(apiProvider.get());
  }

  public static AiTaskRepositoryImpl_Factory create(Provider<AiTaskApi> apiProvider) {
    return new AiTaskRepositoryImpl_Factory(apiProvider);
  }

  public static AiTaskRepositoryImpl newInstance(AiTaskApi api) {
    return new AiTaskRepositoryImpl(api);
  }
}
