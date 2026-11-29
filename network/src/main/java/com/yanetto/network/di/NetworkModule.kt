package com.yanetto.network.di

import android.content.Context
import com.yanetto.network.data.repository.GptRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import okhttp3.OkHttpClient
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
class NetworkModule {

    @Provides
    @Singleton
    fun provideOkHttpClient(): OkHttpClient {
        return OkHttpClient.Builder().build()
    }

    @Provides
    @Singleton
    fun provideGptRepository(
        client: OkHttpClient,
        @ApplicationContext context: Context
    ): GptRepository {
        return GptRepository(client, context)
    }
}
