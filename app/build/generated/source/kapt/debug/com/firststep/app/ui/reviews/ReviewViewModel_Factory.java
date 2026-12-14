package com.firststep.app.ui.reviews;

import com.firststep.app.data.analytics.AnalyticsTracker;
import com.firststep.app.data.reviews.ReviewRepository;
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
public final class ReviewViewModel_Factory implements Factory<ReviewViewModel> {
  private final Provider<ReviewRepository> repositoryProvider;

  private final Provider<AnalyticsTracker> analyticsTrackerProvider;

  private ReviewViewModel_Factory(Provider<ReviewRepository> repositoryProvider,
      Provider<AnalyticsTracker> analyticsTrackerProvider) {
    this.repositoryProvider = repositoryProvider;
    this.analyticsTrackerProvider = analyticsTrackerProvider;
  }

  @Override
  public ReviewViewModel get() {
    return newInstance(repositoryProvider.get(), analyticsTrackerProvider.get());
  }

  public static ReviewViewModel_Factory create(Provider<ReviewRepository> repositoryProvider,
      Provider<AnalyticsTracker> analyticsTrackerProvider) {
    return new ReviewViewModel_Factory(repositoryProvider, analyticsTrackerProvider);
  }

  public static ReviewViewModel newInstance(ReviewRepository repository,
      AnalyticsTracker analyticsTracker) {
    return new ReviewViewModel(repository, analyticsTracker);
  }
}
