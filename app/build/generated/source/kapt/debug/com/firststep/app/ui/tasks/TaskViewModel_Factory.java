package com.firststep.app.ui.tasks;

import com.firststep.app.data.analytics.AnalyticsTracker;
import com.firststep.app.data.tasks.TaskRepository;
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
public final class TaskViewModel_Factory implements Factory<TaskViewModel> {
  private final Provider<TaskRepository> repositoryProvider;

  private final Provider<AnalyticsTracker> analyticsTrackerProvider;

  private TaskViewModel_Factory(Provider<TaskRepository> repositoryProvider,
      Provider<AnalyticsTracker> analyticsTrackerProvider) {
    this.repositoryProvider = repositoryProvider;
    this.analyticsTrackerProvider = analyticsTrackerProvider;
  }

  @Override
  public TaskViewModel get() {
    return newInstance(repositoryProvider.get(), analyticsTrackerProvider.get());
  }

  public static TaskViewModel_Factory create(Provider<TaskRepository> repositoryProvider,
      Provider<AnalyticsTracker> analyticsTrackerProvider) {
    return new TaskViewModel_Factory(repositoryProvider, analyticsTrackerProvider);
  }

  public static TaskViewModel newInstance(TaskRepository repository,
      AnalyticsTracker analyticsTracker) {
    return new TaskViewModel(repository, analyticsTracker);
  }
}
