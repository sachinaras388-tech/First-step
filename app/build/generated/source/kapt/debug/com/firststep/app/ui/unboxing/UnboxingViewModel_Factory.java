package com.firststep.app.ui.unboxing;

import com.firststep.app.data.unboxing.AiTaskRepository;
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
public final class UnboxingViewModel_Factory implements Factory<UnboxingViewModel> {
  private final Provider<AiTaskRepository> repositoryProvider;

  private UnboxingViewModel_Factory(Provider<AiTaskRepository> repositoryProvider) {
    this.repositoryProvider = repositoryProvider;
  }

  @Override
  public UnboxingViewModel get() {
    return newInstance(repositoryProvider.get());
  }

  public static UnboxingViewModel_Factory create(Provider<AiTaskRepository> repositoryProvider) {
    return new UnboxingViewModel_Factory(repositoryProvider);
  }

  public static UnboxingViewModel newInstance(AiTaskRepository repository) {
    return new UnboxingViewModel(repository);
  }
}
