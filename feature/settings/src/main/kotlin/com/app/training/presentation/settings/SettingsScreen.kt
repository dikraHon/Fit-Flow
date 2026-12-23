package com.app.training.presentation.settings

import android.Manifest
import android.content.pm.PackageManager
import android.os.Build
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.core.content.ContextCompat
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.app.training.domain.model.CustomExercise
import com.app.training.domain.model.ReminderFrequency
import com.app.training.presentation.settings.components.AddExerciseDialog
import com.app.training.presentation.settings.components.AddWorkoutPresetDialog
import com.app.training.presentation.settings.components.DeleteExerciseDialog
import com.app.training.presentation.settings.components.EditNameDialog
import com.app.training.presentation.settings.components.ExercisesSection
import com.app.training.presentation.settings.components.ProfileSettingsCard
import com.app.training.presentation.settings.components.ReminderSettingsCard
import com.app.training.presentation.settings.components.SectionHeader
import com.app.training.presentation.settings.components.SettingsTopBar
import com.app.training.presentation.settings.components.TimerSettingsSection
import com.app.training.presentation.settings.components.WorkoutPresetsSection
import com.app.training.ui.components.FitFlowGradientButton
import com.app.training.ui.components.FitFlowReminderDialog
import org.koin.androidx.compose.koinViewModel

@Composable
fun SettingsScreen(
    onOpenMenu: () -> Unit = {},
    onNavigateBack: () -> Unit,
    viewModel: SettingsViewModel = koinViewModel()
) {
    val context = LocalContext.current
    val settings by viewModel.settingsState.collectAsStateWithLifecycle()
    val exercises by viewModel.exercisesState.collectAsStateWithLifecycle()
    val reminderSettings by viewModel.reminderSettingsState.collectAsStateWithLifecycle()
    val userName by viewModel.userNameState.collectAsStateWithLifecycle()
    val presets by viewModel.presetsState.collectAsStateWithLifecycle()
    val selectedPresetId by viewModel.selectedPresetIdState.collectAsStateWithLifecycle()

    var showAddExerciseDialog by remember { mutableStateOf(false) }
    var showAddPresetDialog by remember { mutableStateOf(false) }
    var showEditNameDialog by remember { mutableStateOf(false) }
    var showReminderDialog by remember { mutableStateOf(false) }
    var exerciseToDelete by remember { mutableStateOf<CustomExercise?>(null) }

    val notificationPermissionLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestPermission()
    ) { }

    if (showEditNameDialog) {
        EditNameDialog(
            currentName = userName,
            onDismiss = { showEditNameDialog = false },
            onSave = { newName ->
                viewModel.updateUserName(newName)
                showEditNameDialog = false
            }
        )
    }

    if (showAddPresetDialog) {
        AddWorkoutPresetDialog(
            availableExercises = exercises.ifEmpty { CustomExercise.DEFAULT_EXERCISES },
            defaultWorkSec = settings.workIntervalSec,
            defaultTotalSets = settings.totalSets,
            onDismiss = { showAddPresetDialog = false },
            onConfirm = { name, selectedNames, workSec, totalSets, level ->
                viewModel.addWorkoutPreset(name, selectedNames, workSec, totalSets, level)
                showAddPresetDialog = false
            }
        )
    }

    if (showReminderDialog) {
        FitFlowReminderDialog(
            initialFrequencyIndex = reminderSettings.frequency.ordinal,
            initialHour = reminderSettings.hour,
            initialMinute = reminderSettings.minute,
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

    if (showAddExerciseDialog) {
        AddExerciseDialog(
            onDismiss = { showAddExerciseDialog = false },
            onConfirm = { name, isRepetitions, targetValue ->
                viewModel.addCustomExercise(name, isRepetitions, targetValue)
                showAddExerciseDialog = false
            }
        )
    }

    exerciseToDelete?.let { ex ->
        DeleteExerciseDialog(
            exerciseName = ex.name,
            onDismiss = { exerciseToDelete = null },
            onConfirm = {
                viewModel.deleteExercise(ex.id)
                exerciseToDelete = null
            }
        )
    }

    Scaffold(
        containerColor = Color.Transparent,
        topBar = { SettingsTopBar(onOpenMenu = onOpenMenu) }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .navigationBarsPadding()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 20.dp, vertical = 8.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            SectionHeader(title = "Профиль")
            ProfileSettingsCard(
                userName = userName,
                onEditNameClick = { showEditNameDialog = true }
            )

            WorkoutPresetsSection(
                presets = presets,
                selectedPresetId = selectedPresetId,
                exercises = exercises,
                settings = settings,
                onAddPresetClick = { showAddPresetDialog = true },
                onSelectPreset = viewModel::selectPreset,
                onDeletePreset = viewModel::deleteWorkoutPreset
            )

            ExercisesSection(
                exercises = exercises,
                onAddExerciseClick = { showAddExerciseDialog = true },
                onToggleExercise = viewModel::toggleExercise,
                onUpdateTarget = viewModel::updateExerciseTarget,
                onRequestDelete = { exerciseToDelete = it }
            )

            TimerSettingsSection(
                settings = settings,
                onUpdateWorkInterval = viewModel::updateWorkInterval,
                onUpdateRestInterval = viewModel::updateRestInterval,
                onUpdateTotalSets = viewModel::updateTotalSets
            )

            ReminderSettingsCard(
                reminderSettings = reminderSettings,
                onClick = { showReminderDialog = true }
            )

            Spacer(modifier = Modifier.height(6.dp))

            FitFlowGradientButton(
                text = "Сохранить настройки",
                onClick = {
                    viewModel.saveSettings()
                    onNavigateBack()
                }
            )

            Spacer(modifier = Modifier.height(16.dp))
        }
    }
}
