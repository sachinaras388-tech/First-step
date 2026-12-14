package com.firststep.app.ui.unboxing;

import com.firststep.app.data.analytics.AnalyticsTracker;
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

  private final Provider<AnalyticsTracker> analyticsTrackerProvider;

  private UnboxingViewModel_Factory(Provider<AiTaskRepository> repositoryProvider,
      Provider<AnalyticsTracker> analyticsTrackerProvider) {
    this.repositoryProvider = repositoryProvider;
    this.analyticsTrackerProvider = analyticsTrackerProvider;
  }

  @Override
  public UnboxingViewModel get() {
    return newInstance(repositoryProvider.get(), analyticsTrackerProvider.get());
  }

  public static UnboxingViewModel_Factory create(Provider<AiTaskRepository> repositoryProvider,
      Provider<AnalyticsTracker> analyticsTrackerProvider) {
    return new UnboxingViewModel_Factory(repositoryProvider, analyticsTrackerProvider);
  }

  public static UnboxingViewModel newInstance(AiTaskRepository repository,
      AnalyticsTracker analyticsTracker) {
    return new UnboxingViewModel(repository, analyticsTracker);
  }
}
