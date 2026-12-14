package com.firststep.app.di

import android.content.Context
import androidx.room.Room
import com.firststep.app.data.tasks.TaskCacheDao
import com.firststep.app.data.tasks.TaskCacheDatabase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object RoomModule {
    @Provides
    @Singleton
    fun provideTaskCacheDatabase(
        @ApplicationContext context: Context
    ): TaskCacheDatabase = Room.databaseBuilder(
        context,
        TaskCacheDatabase::class.java,
        "firststep-task-cache.db"
    ).build()

    @Provides
    fun provideTaskCacheDao(database: TaskCacheDatabase): TaskCacheDao =
        database.taskCacheDao()
}
