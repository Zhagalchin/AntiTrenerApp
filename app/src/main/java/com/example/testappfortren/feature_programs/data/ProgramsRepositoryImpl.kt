package com.example.testappfortren.feature_programs.data

import com.example.testappfortren.feature_programs.domain.Repository
import com.example.testappfortren.feature_programs.domain.models.CardInfoDomian
import javax.inject.Inject

class ProgramsRepositoryImpl @Inject constructor(): Repository {
    override suspend fun getPrograms(): List<CardInfoDomian> {
        return listOf<CardInfoDomian>(
            CardInfoDomian(
                chips = listOf("Для Дома", "Новичкам"),
                programName = "Full bode с резинкой",
                imageUrl = "https://i.ibb.co/9D2yNnf/2025-10-28-192345.png",
                unlockStatus = true
            )
        )
    }
}