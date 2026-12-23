package com.app.training.presentation.mainmenu

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.app.training.domain.model.UserProgress
import com.app.training.domain.usecase.GetTodayWorkoutsUseCase
import com.app.training.domain.usecase.GetUserProfileUseCase
import com.app.training.domain.usecase.GetUserProgressUseCase
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn

data class MainMenuUiState(
    val userName: String = "",
    val userProgress: UserProgress = UserProgress(totalXp = 0, level = 1),
    val hasTrainedToday: Boolean = false,
    val completedSetsToday: Int = 0
)

class MainMenuViewModel(
    getUserProfileUseCase: GetUserProfileUseCase,
    getUserProgressUseCase: GetUserProgressUseCase,
    getTodayWorkoutsUseCase: GetTodayWorkoutsUseCase
) : ViewModel() {

    val uiState: StateFlow<MainMenuUiState> = combine(
        getUserProfileUseCase(),
        getUserProgressUseCase(),
        getTodayWorkoutsUseCase()
    ) { profile, progress, todayWorkouts ->
        MainMenuUiState(
            userName = profile.name,
            userProgress = progress,
            hasTrainedToday = todayWorkouts.isNotEmpty(),
            completedSetsToday = todayWorkouts.sumOf { it.completedSets }
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = MainMenuUiState()
    )
}
