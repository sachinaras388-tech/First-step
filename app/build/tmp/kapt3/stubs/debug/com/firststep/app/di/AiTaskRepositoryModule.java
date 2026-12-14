package com.firststep.app.di;

import com.firststep.app.BuildConfig;
import com.firststep.app.data.unboxing.AiTaskApi;
import com.firststep.app.data.unboxing.AiTaskRepository;
import com.firststep.app.data.unboxing.AiTaskRepositoryImpl;
import com.firststep.app.data.tasks.FirestoreTaskRepository;
import com.firststep.app.data.tasks.SubmissionQualityApi;
import com.firststep.app.data.tasks.TaskRepository;
import com.squareup.moshi.Moshi;
import com.squareup.moshi.kotlin.reflect.KotlinJsonAdapterFactory;
import dagger.Binds;
import dagger.Module;
import dagger.Provides;
import dagger.hilt.InstallIn;
import dagger.hilt.components.SingletonComponent;
import okhttp3.OkHttpClient;
import retrofit2.Retrofit;
import retrofit2.converter.moshi.MoshiConverterFactory;
import javax.inject.Singleton;

@dagger.Module()
@kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b'\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H'\u00a8\u0006\b"}, d2 = {"Lcom/firststep/app/di/AiTaskRepositoryModule;", "", "<init>", "()V", "bindAiTaskRepository", "Lcom/firststep/app/data/unboxing/AiTaskRepository;", "implementation", "Lcom/firststep/app/data/unboxing/AiTaskRepositoryImpl;", "app_debug"})
@dagger.hilt.InstallIn(value = {dagger.hilt.components.SingletonComponent.class})
public abstract class AiTaskRepositoryModule {
    
    public AiTaskRepositoryModule() {
        super();
    }
    
    @dagger.Binds()
    @javax.inject.Singleton()
    @org.jetbrains.annotations.NotNull()
    public abstract com.firststep.app.data.unboxing.AiTaskRepository bindAiTaskRepository(@org.jetbrains.annotations.NotNull()
    com.firststep.app.data.unboxing.AiTaskRepositoryImpl implementation);
}