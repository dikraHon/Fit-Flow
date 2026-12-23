package com.app.training.presentation.statistics

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.app.training.presentation.statistics.components.EmptyWorkoutHistoryCard
import com.app.training.presentation.statistics.components.ResetProgressButton
import com.app.training.presentation.statistics.components.ResetProgressDialog
import com.app.training.presentation.statistics.components.StatisticsExerciseTotalsCard
import com.app.training.presentation.statistics.components.StatisticsMetricsRow
import com.app.training.presentation.statistics.components.StatisticsProfileLevelCard
import com.app.training.presentation.statistics.components.StatisticsTopBar
import com.app.training.presentation.statistics.components.WeeklyActivitySection
import com.app.training.presentation.statistics.components.WorkoutHistoryCard
import com.app.training.ui.theme.FitFlowColors
import org.koin.androidx.compose.koinViewModel

@Composable
fun StatisticsScreen(
    onOpenMenu: () -> Unit = {},
    @Suppress("UNUSED_PARAMETER") onNavigateBack: () -> Unit,
    viewModel: StatisticsViewModel = koinViewModel()
) {
    val state by viewModel.uiState.collectAsStateWithLifecycle()
    var showResetDialog by remember { mutableStateOf(false) }

    if (showResetDialog) {
        ResetProgressDialog(
            onDismiss = { showResetDialog = false },
            onConfirmReset = {
                viewModel.resetAllProgress()
                showResetDialog = false
            }
        )
    }

    Scaffold(
        containerColor = Color.Transparent,
        topBar = {
            StatisticsTopBar(
                onOpenMenu = onOpenMenu,
                onResetClick = { showResetDialog = true }
            )
        }
    ) { innerPadding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .navigationBarsPadding()
                .padding(horizontal = 20.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            item {
                StatisticsProfileLevelCard(
                    userName = state.userName,
                    userProgress = state.userProgress
                )
            }

            item {
                StatisticsMetricsRow(
                    uniqueDaysCount = state.uniqueDaysCount,
                    totalWorkoutsCount = state.totalWorkoutsCount,
                    totalDurationSeconds = state.totalDurationSeconds
                )
            }

            item {
                StatisticsExerciseTotalsCard(
                    totalPushUps = state.totalPushUps,
                    totalCrunches = state.totalCrunches,
                    totalPlankSeconds = state.totalPlankSeconds
                )
            }

            item {
                WeeklyActivitySection(weeklyActivity = state.weeklyActivity)
            }

            item {
                Spacer(modifier = Modifier.height(2.dp))
                Text(
                    text = "История тренировок (${state.workoutHistory.size})",
                    color = FitFlowColors.TextPrimary,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.SemiBold
                )
            }

            if (state.workoutHistory.isEmpty()) {
                item { EmptyWorkoutHistoryCard() }
            } else {
                items(state.workoutHistory, key = { it.id }) { workout ->
                    WorkoutHistoryCard(workout = workout)
                }
            }

            item {
                Spacer(modifier = Modifier.height(6.dp))
                ResetProgressButton(onClick = { showResetDialog = true })
                Spacer(modifier = Modifier.height(20.dp))
            }
        }
    }
}
