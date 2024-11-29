package com.illuminarean.miraoto.di

import com.illuminarean.miraoto.retrofit.ApiHelper
import com.illuminarean.miraoto.retrofit.ApiHelperImpl
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class BindsModule {

    @Binds
    @Singleton
    abstract fun bindsApiHelper(apiHelperImpl: ApiHelperImpl) : ApiHelper
}