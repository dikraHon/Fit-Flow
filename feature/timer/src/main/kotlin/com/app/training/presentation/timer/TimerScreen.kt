package com.app.training.presentation.timer

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.app.training.domain.model.WorkoutResult
import com.app.training.presentation.timer.components.NextExercisePill
import com.app.training.presentation.timer.components.OverallWorkoutProgress
import com.app.training.presentation.timer.components.RestFeedbackSection
import com.app.training.presentation.timer.components.SetProgressCard
import com.app.training.presentation.timer.components.TimerControlsRow
import com.app.training.presentation.timer.components.TimerTopBar
import com.app.training.presentation.timer.components.formatRestDuration
import com.app.training.presentation.timer.components.formatTime
import com.app.training.ui.components.FitFlowCircularTimer
import org.koin.androidx.compose.koinViewModel
import org.koin.core.parameter.parametersOf

@Composable
fun TimerScreen(
    isContinue: Boolean = false,
    onOpenMenu: () -> Unit = {},
    onWorkoutFinished: (WorkoutResult) -> Unit,
    viewModel: TimerViewModel = koinViewModel(parameters = { parametersOf(isContinue) })
) {
    val state by viewModel.uiState.collectAsStateWithLifecycle()

    LaunchedEffect(state.isFinished, state.savedResult) {
        val result = state.savedResult
        if (state.isFinished && result != null) {
            onWorkoutFinished(result)
        }
    }

    TimerScreenContent(
        state = state,
        onOpenMenu = onOpenMenu,
        onFinishEarly = viewModel::finishWorkoutEarly,
        onTogglePause = viewModel::togglePause,
        onNextClicked = viewModel::onNextClicked,
        onExerciseCompletionChanged = viewModel::setExerciseCompletionForCurrentRest
    )
}

@Composable
internal fun TimerScreenContent(
    state: TimerState,
    onOpenMenu: () -> Unit,
    onFinishEarly: () -> Unit,
    onTogglePause: () -> Unit,
    onNextClicked: () -> Unit,
    onExerciseCompletionChanged: (Boolean) -> Unit
) {
    val intervalProgress = if (state.intervalTotalSeconds > 0) {
        state.intervalRemainingSeconds.toFloat() / state.intervalTotalSeconds.toFloat()
    } else {
        0f
    }

    val overallProgress = if (state.overallTotalSeconds > 0) {
        state.overallElapsedSeconds.toFloat() / state.overallTotalSeconds.toFloat()
    } else {
        0f
    }

    val nextBannerText = if (state.isWorkInterval) {
        if (state.currentSet >= state.settings.totalSets) {
            "Далее: Завершение тренировки"
        } else {
            "Далее отдых ${formatRestDuration(state.settings.restIntervalSec)}"
        }
    } else {
        state.nextExerciseText.ifBlank { state.targetText }
    }

    Surface(
        modifier = Modifier.fillMaxSize(),
        color = Color.Transparent
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .statusBarsPadding()
                .navigationBarsPadding()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 20.dp, vertical = 10.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            TimerTopBar(
                isWorkInterval = state.isWorkInterval,
                onOpenMenu = onOpenMenu,
                onFinishEarly = onFinishEarly
            )

            Spacer(modifier = Modifier.height(12.dp))

            NextExercisePill(text = nextBannerText)

            Spacer(modifier = Modifier.height(22.dp))

            FitFlowCircularTimer(
                progress = intervalProgress,
                timeText = formatTime(state.intervalRemainingSeconds),
                subtitle = if (state.isWorkInterval) state.currentExerciseName else "ОТДЫХ",
                isRest = !state.isWorkInterval,
                size = 230.dp
            )

            Spacer(modifier = Modifier.height(22.dp))

            if (state.isWorkInterval) {
                SetProgressCard(
                    currentSet = state.currentSet,
                    totalSets = state.settings.totalSets,
                    targetText = state.targetText,
                    modifier = Modifier.fillMaxWidth()
                )
            } else {
                RestFeedbackSection(
                    exerciseName = state.lastExerciseCompletedName,
                    isCompleted = state.currentRestExerciseCompleted,
                    onSelectCompleted = onExerciseCompletionChanged,
                    modifier = Modifier.fillMaxWidth()
                )
            }

            Spacer(modifier = Modifier.height(18.dp))

            OverallWorkoutProgress(
                elapsedSeconds = state.overallElapsedSeconds,
                totalSeconds = state.overallTotalSeconds,
                progress = overallProgress,
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(18.dp))

            TimerControlsRow(
                isPaused = state.isPaused,
                onTogglePause = onTogglePause,
                onNextClicked = onNextClicked
            )

            Spacer(modifier = Modifier.height(8.dp))
        }
    }
}
