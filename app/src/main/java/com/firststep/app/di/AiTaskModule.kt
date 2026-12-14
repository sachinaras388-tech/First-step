package com.firststep.app.di

import com.firststep.app.BuildConfig
import com.firststep.app.data.unboxing.AiTaskApi
import com.firststep.app.data.unboxing.AiTaskRepository
import com.firststep.app.data.unboxing.AiTaskRepositoryImpl
import com.squareup.moshi.Moshi
import com.squareup.moshi.kotlin.reflect.KotlinJsonAdapterFactory
import dagger.Binds
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import okhttp3.OkHttpClient
import retrofit2.Retrofit
import retrofit2.converter.moshi.MoshiConverterFactory
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AiTaskNetworkModule {
    @Provides
    @Singleton
    fun provideMoshi(): Moshi = Moshi.Builder()
        .addLast(KotlinJsonAdapterFactory())
        .build()

    @Provides
    @Singleton
    fun provideOkHttpClient(): OkHttpClient = OkHttpClient.Builder().build()

    @Provides
    @Singleton
    fun provideAiTaskApi(
        moshi: Moshi,
        okHttpClient: OkHttpClient
    ): AiTaskApi = Retrofit.Builder()
        .baseUrl(BuildConfig.AI_API_BASE_URL)
        .client(okHttpClient)
        .addConverterFactory(MoshiConverterFactory.create(moshi))
        .build()
        .create(AiTaskApi::class.java)
}

@Module
@InstallIn(SingletonComponent::class)
abstract class AiTaskRepositoryModule {
    @Binds
    @Singleton
    abstract fun bindAiTaskRepository(
        implementation: AiTaskRepositoryImpl
    ): AiTaskRepository
}
