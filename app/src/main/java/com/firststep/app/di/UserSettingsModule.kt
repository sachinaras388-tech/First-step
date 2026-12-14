package com.firststep.app.di

import com.firststep.app.data.settings.FirebaseUserSettingsRepository
import com.firststep.app.data.settings.UserSettingsRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class UserSettingsModule {
    @Binds
    @Singleton
    abstract fun bindUserSettingsRepository(
        implementation: FirebaseUserSettingsRepository
    ): UserSettingsRepository
}
