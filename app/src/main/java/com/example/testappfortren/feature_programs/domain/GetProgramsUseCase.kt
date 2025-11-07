package com.example.testappfortren.feature_programs.domain

import com.example.testappfortren.feature_programs.domain.models.CardInfoDomian

interface GetProgramsUseCase {
    suspend operator fun invoke(): List<CardInfoDomian>

}