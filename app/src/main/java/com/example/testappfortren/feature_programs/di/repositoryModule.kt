package com.example.testappfortren.feature_programs.di

import com.example.testappfortren.feature_programs.data.ProgramsRepositoryImpl
import com.example.testappfortren.feature_programs.domain.Repository
import dagger.Binds
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule{

    @Binds @Singleton
    abstract fun bindRepository(impl: ProgramsRepositoryImpl) : Repository
}