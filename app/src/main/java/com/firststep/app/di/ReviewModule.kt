package com.firststep.app.di

import com.firststep.app.data.reviews.FirestoreReviewRepository
import com.firststep.app.data.reviews.ReviewRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class ReviewModule {
    @Binds
    @Singleton
    abstract fun bindReviewRepository(
        implementation: FirestoreReviewRepository
    ): ReviewRepository
}
