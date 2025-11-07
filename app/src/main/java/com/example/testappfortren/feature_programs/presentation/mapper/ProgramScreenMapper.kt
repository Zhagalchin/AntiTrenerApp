package com.example.testappfortren.feature_programs.presentation.mapper


import com.example.testappfortren.feature_programs.domain.models.CardInfoDomian
import com.example.testappfortren.feature_programs.presentation.CardInfo
import com.example.testappfortren.feature_programs.presentation.ProgramsUIState
import com.example.testappfortren.ui.components.ChipsInfo
import javax.inject.Inject

class ProgramScreenMapper @Inject constructor() {
    fun getScreenState(cardInfoDomain: List<CardInfoDomian>): ProgramsUIState {
        return ProgramsUIState.Success(
            data = getCardInfoToVO(cardInfoDomain)
        )
    }

    private fun getCardInfoToVO(cardInfoDomain: List<CardInfoDomian>): List<CardInfo> {
        return cardInfoDomain.map { program ->
            CardInfo(
                chips = program.chips.map { ChipsInfo(name = it, isActive = false) },
                unlockStatus = program.unlockStatus,
                imageUrl = program.imageUrl,
                name = program.programName,
            )
        }
    }
}