package com.example.testappfortren.feature_programs.domain

import com.example.testappfortren.feature_programs.domain.models.CardInfoDomian
import javax.inject.Inject

class GetProgramsUseCaseImpl @Inject constructor (private val repository: Repository) : GetProgramsUseCase {
    override suspend fun invoke(): List<CardInfoDomian> {
        return repository.getPrograms()
    }
}