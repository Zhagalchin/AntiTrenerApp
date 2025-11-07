package com.example.testappfortren.feature_programs.presentation

import com.example.testappfortren.ui.components.ChipsInfo

sealed class ProgramsUIState {
    data object LoadingState : ProgramsUIState()
    data class Success(val data: List<CardInfo>) : ProgramsUIState(){

    }
    data object Initial : ProgramsUIState()
    data class ErrorState(val message: String?) : ProgramsUIState()
}
data class CardInfo(
    val chips: List<ChipsInfo>,
    val unlockStatus: Boolean,
    val imageUrl: String,
    val name: String
)