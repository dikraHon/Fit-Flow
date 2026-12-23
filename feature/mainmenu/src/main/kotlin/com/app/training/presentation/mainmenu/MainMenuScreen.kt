package com.app.training.presentation.mainmenu

import android.Manifest
import android.content.pm.PackageManager
import android.os.Build
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.core.content.ContextCompat
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.app.training.domain.model.ReminderFrequency
import com.app.training.presentation.mainmenu.components.AddWorkoutCard
import com.app.training.presentation.mainmenu.components.MainMenuGreeting
import com.app.training.presentation.mainmenu.components.MainMenuLevelCard
import com.app.training.presentation.mainmenu.components.TodayWorkoutChoiceDialog
import com.app.training.presentation.mainmenu.components.WorkoutSummaryCard
import com.app.training.ui.components.FitFlowGradientButton
import com.app.training.ui.components.FitFlowReminderDialog
import com.app.training.ui.components.FitFlowTopBrandBar
import org.koin.androidx.compose.koinViewModel

@Composable
fun MainMenuScreen(
    onOpenMenu: () -> Unit = {},
    onNavigateToTimer: (isContinue: Boolean) -> Unit,
    onNavigateToSettings: () -> Unit,
    onNavigateToStatistics: () -> Unit,
    viewModel: MainMenuViewModel = koinViewModel()
) {
    val context = LocalContext.current
    val menuState by viewModel.uiState.collectAsStateWithLifecycle()
    val reminders = menuState.reminderSettings
    var showChoiceDialog by remember { mutableStateOf(false) }
    var showReminderDialog by remember { mutableStateOf(false) }

    val notificationPermissionLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestPermission()
    ) { }

    if (showReminderDialog) {
        FitFlowReminderDialog(
            initialFrequencyIndex = reminders.frequency.ordinal,
            initialHour = reminders.hour,
            initialMinute = reminders.minute,
            onDismiss = { showReminderDialog = false },
            onSave = { freqIndex, hour, minute ->
                val freq = ReminderFrequency.entries.getOrElse(freqIndex) { ReminderFrequency.OFF }
                if (freq != ReminderFrequency.OFF && Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
                    val granted = ContextCompat.checkSelfPermission(
                        context,
                        Manifest.permission.POST_NOTIFICATIONS
                    ) == PackageManager.PERMISSION_GRANTED
                    if (!granted) {
                        notificationPermissionLauncher.launch(Manifest.permission.POST_NOTIFICATIONS)
                    }
                }
                viewModel.updateReminderSettings(freq, hour, minute)
                showReminderDialog = false
            }
        )
    }

    if (showChoiceDialog) {
        TodayWorkoutChoiceDialog(
            completedSetsToday = menuState.completedSetsToday,
            onDismiss = { showChoiceDialog = false },
            onContinueWorkout = {
                showChoiceDialog = false
                onNavigateToTimer(true)
            },
            onStartNewWorkout = {
                showChoiceDialog = false
                onNavigateToTimer(false)
            }
        )
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .statusBarsPadding()
            .navigationBarsPadding()
            .verticalScroll(rememberScrollState()),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        FitFlowTopBrandBar(
            onMenuClick = onOpenMenu,
            onNotificationsClick = { showReminderDialog = true },
            showNotificationBadge = reminders.isEnabled
        )

        Spacer(modifier = Modifier.height(10.dp))

        MainMenuGreeting(userName = menuState.userName)

        Spacer(modifier = Modifier.height(14.dp))

        MainMenuLevelCard(
            userProgress = menuState.userProgress,
            onClick = onNavigateToStatistics
        )

        Spacer(modifier = Modifier.height(16.dp))

        val gridSlots: List<WorkoutCardUiModel?> = menuState.workoutCards + listOf(null)
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            gridSlots.chunked(2).forEach { rowItems ->
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    rowItems.forEach { slot ->
                        if (slot != null) {
                            WorkoutSummaryCard(
                                card = slot,
                                isSelected = menuState.selectedCardId == slot.id,
                                onClick = { viewModel.selectWorkoutCard(slot.id) },
                                modifier = Modifier.weight(1f)
                            )
                        } else {
                            AddWorkoutCard(
                                onClick = onNavigateToSettings,
                                modifier = Modifier.weight(1f)
                            )
                        }
                    }
                    if (rowItems.size == 1) {
                        Spacer(modifier = Modifier.weight(1f))
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(18.dp))

        FitFlowGradientButton(
            text = "Начать тренировку",
            onClick = {
                if (menuState.hasTrainedToday) {
                    showChoiceDialog = true
                } else {
                    onNavigateToTimer(false)
                }
            },
            modifier = Modifier.padding(horizontal = 20.dp)
        )

        Spacer(modifier = Modifier.height(16.dp))
    }
}
