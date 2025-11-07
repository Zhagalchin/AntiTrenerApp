package com.example.testappfortren.feature_programs.di

import com.example.testappfortren.feature_programs.domain.GetProgramsUseCase
import com.example.testappfortren.feature_programs.domain.GetProgramsUseCaseImpl
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class DomainModule {
    @Binds @Singleton
    abstract fun bindGetProgramsUseCase(impl: GetProgramsUseCaseImpl): GetProgramsUseCase
}