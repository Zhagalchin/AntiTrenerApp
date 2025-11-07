package com.example.testappfortren.feature_programs

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import coil3.ImageLoader
import coil3.util.DebugLogger
import com.example.testappfortren.feature_programs.presentation.ProgramsUIState
import com.example.testappfortren.feature_programs.presentation.ProgramsViewModel
import com.example.testappfortren.ui.components.BaseCard
import com.example.testappfortren.ui.components.ChipsInfo
import com.example.testappfortren.ui.theme.Theme

@Composable
fun ProgramsScreen() {



    val viewModel: ProgramsViewModel = hiltViewModel()
    val state = viewModel.uiState.collectAsState()

    LaunchedEffect(Unit) {
        viewModel.getPrograms()
    }
    when (val state = state.value) {
        is ProgramsUIState.ErrorState -> TODO()
        ProgramsUIState.Initial -> {
            Text("Loading")
        }

        ProgramsUIState.LoadingState -> {
            Text("Loading2")
        }
        is ProgramsUIState.Success -> {
            Column {
                Text(
                    "Приветствую, Бектыбай!" +
                            "Выберите программу",
                    color = Theme.colors.whiteMain,
                    style = Theme.typography.head1
                )
                Spacer(modifier = Modifier.height(20.dp))
                BaseCard(state.data)
            }
        }
    }

}