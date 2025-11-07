package com.example.testappfortren.feature_programs.presentation

import androidx.lifecycle.viewModelScope
import com.example.testappfortren.core.BaseViewModel
import com.example.testappfortren.feature_programs.domain.GetProgramsUseCase
import com.example.testappfortren.feature_programs.presentation.mapper.ProgramScreenMapper
import dagger.hilt.android.lifecycle.HiltViewModel
import jakarta.inject.Inject
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch


@HiltViewModel
class ProgramsViewModel @Inject constructor(
    private val getProgramsUseCase: GetProgramsUseCase,
    private val programScreenMapper: ProgramScreenMapper
) : BaseViewModel() {

    private val _uiState = MutableStateFlow<ProgramsUIState>(
        ProgramsUIState.Initial
    )
    val uiState: StateFlow<ProgramsUIState> get() = _uiState.asStateFlow()

    fun getPrograms(){
        viewModelScope.launch {
            _uiState.value = ProgramsUIState.LoadingState
            _uiState.value = programScreenMapper.getScreenState(getProgramsUseCase.invoke())

        }
    }
}