package com.app.training.presentation.timer

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.app.training.core.common.time.TimeProvider
import com.app.training.domain.model.CustomExercise
import com.app.training.domain.model.WorkoutResult
import com.app.training.domain.model.WorkoutSettings
import com.app.training.domain.sound.SoundVibratorManager
import com.app.training.domain.usecase.GetExercisesUseCase
import com.app.training.domain.usecase.GetSelectedWorkoutPresetUseCase
import com.app.training.domain.usecase.GetSettingsUseCase
import com.app.training.domain.usecase.GetTodayWorkoutsUseCase
import com.app.training.domain.usecase.SaveWorkoutResultUseCase
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class TimerViewModel(
    private val isContinue: Boolean,
    private val getSettingsUseCase: GetSettingsUseCase,
    private val getExercisesUseCase: GetExercisesUseCase,
    private val getSelectedWorkoutPresetUseCase: GetSelectedWorkoutPresetUseCase,
    private val saveWorkoutResultUseCase: SaveWorkoutResultUseCase,
    private val getTodayWorkoutsUseCase: GetTodayWorkoutsUseCase,
    private val soundVibratorManager: SoundVibratorManager,
    private val timeProvider: TimeProvider
) : ViewModel() {

    private val _uiState = MutableStateFlow(TimerState())
    val uiState: StateFlow<TimerState> = _uiState.asStateFlow()

    private var activeExercises: List<CustomExercise> = CustomExercise.DEFAULT_EXERCISES
    private var timerJob: Job? = null

    private var workoutStartTimestamp: Long = 0L
    private var intervalEndTimestamp: Long = 0L
    private var pausedAtTimestamp: Long? = null
    private var totalPausedDurationMillis: Long = 0L
    private var lastSignaledRemainingSec: Int = -1

    init {
        loadSettingsAndStart()
    }

    private fun loadSettingsAndStart() {
        viewModelScope.launch {
            val baseSettings = getSettingsUseCase().first()
            val selectedPreset = getSelectedWorkoutPresetUseCase().first()
            val allEnabledExercises = getExercisesUseCase.getEnabled().first()
                .ifEmpty { CustomExercise.DEFAULT_EXERCISES }

            val settings = if (selectedPreset.usesAllEnabledExercises) {
                baseSettings
            } else {
                baseSettings.copy(
                    workIntervalSec = selectedPreset.workIntervalSec,
                    restIntervalSec = selectedPreset.restIntervalSec,
                    totalSets = selectedPreset.totalSets
                )
            }

            activeExercises = if (selectedPreset.usesAllEnabledExercises) {
                allEnabledExercises
            } else {
                val filtered = allEnabledExercises.filter { exercise ->
                    selectedPreset.exerciseNames.any { presetName ->
                        exercise.name.equals(presetName, ignoreCase = true)
                    }
                }
                if (filtered.isNotEmpty()) filtered else allEnabledExercises
            }

            var startSet = 1
            var pushUpsSets = 0
            var crunchesSets = 0
            var plankSets = 0

            if (isContinue) {
                val todayWorkouts = getTodayWorkoutsUseCase().first()
                if (todayWorkouts.isNotEmpty()) {
                    val completedTodaySets = todayWorkouts.sumOf { it.completedSets }
                    startSet = (completedTodaySets % settings.totalSets) + 1

                    val pushUpsCount = settings.pushUpsCount.coerceAtLeast(1)
                    val crunchesCount = settings.crunchesCount.coerceAtLeast(1)
                    val plankExercise = activeExercises.firstOrNull { it.name.contains("планка", ignoreCase = true) }
                    val plankDurationSec = (plankExercise?.targetValue ?: settings.plankDurationSec).coerceAtLeast(1)

                    pushUpsSets = todayWorkouts.sumOf { it.totalPushUps / pushUpsCount }
                    crunchesSets = todayWorkouts.sumOf { it.totalCrunches / crunchesCount }
                    plankSets = todayWorkouts.sumOf { it.totalPlankSeconds / plankDurationSec }
                }
            }

            var totalWorkoutDuration = 0
            for (i in 1..settings.totalSets) {
                val ex = getExerciseForSet(i)
                val workDuration = getWorkDurationForExercise(ex, settings)
                totalWorkoutDuration += workDuration + settings.restIntervalSec
            }

            val initialExercise = getExerciseForSet(startSet)
            val initialWorkDuration = getWorkDurationForExercise(initialExercise, settings)

            val now = timeProvider.currentTimeMillis()
            workoutStartTimestamp = now
            totalPausedDurationMillis = 0L
            pausedAtTimestamp = null
            lastSignaledRemainingSec = -1
            intervalEndTimestamp = now + (initialWorkDuration * 1000L)

            _uiState.update {
                it.copy(
                    settings = settings,
                    currentSet = startSet,
                    isWorkInterval = true,
                    currentExerciseName = initialExercise.name,
                    targetText = initialExercise.targetText,
                    nextExerciseText = getNextExerciseText(startSet, settings),
                    intervalRemainingSeconds = initialWorkDuration,
                    intervalTotalSeconds = initialWorkDuration,
                    overallTotalSeconds = totalWorkoutDuration,
                    overallElapsedSeconds = 0,
                    completedPushUpsSets = pushUpsSets,
                    completedCrunchesSets = crunchesSets,
                    completedPlankSets = plankSets,
                    hasAnyFailedExercise = false,
                    currentRestExerciseCompleted = true
                )
            }
            startTimer()
        }
    }

    private fun getExerciseForSet(setIndex: Int): CustomExercise {
        if (activeExercises.isEmpty()) return CustomExercise.DEFAULT_EXERCISES[0]
        val index = (setIndex - 1) % activeExercises.size
        return activeExercises[index]
    }

    private fun getWorkDurationForExercise(exercise: CustomExercise, settings: WorkoutSettings): Int {
        return if (exercise.isTimeBased) {
            exercise.targetValue
        } else {
            settings.workIntervalSec
        }
    }

    private fun startTimer() {
        timerJob?.cancel()
        timerJob = viewModelScope.launch {
            while (true) {
                delay(200L)
                val state = _uiState.value
                if (state.isFinished) break

                if (state.isPaused) {
                    if (pausedAtTimestamp == null) {
                        pausedAtTimestamp = timeProvider.currentTimeMillis()
                    }
                    continue
                }

                val now = timeProvider.currentTimeMillis()
                val remainingMillis = intervalEndTimestamp - now
                val remainingSec = ((remainingMillis + 999) / 1000L).toInt().coerceAtLeast(0)
                val elapsedSec = ((now - workoutStartTimestamp - totalPausedDurationMillis) / 1000L)
                    .toInt()
                    .coerceIn(0, state.overallTotalSeconds)

                if (remainingSec in 1..5 && remainingSec != lastSignaledRemainingSec) {
                    lastSignaledRemainingSec = remainingSec
                    if (state.isWorkInterval) {
                        soundVibratorManager.playWorkCountdownSoundAndVibrate()
                    } else {
                        soundVibratorManager.playRestCountdownSound()
                    }
                }

                if (remainingMillis > 0) {
                    _uiState.update {
                        it.copy(
                            intervalRemainingSeconds = remainingSec,
                            overallElapsedSeconds = elapsedSec
                        )
                    }
                } else {
                    _uiState.update {
                        it.copy(overallElapsedSeconds = elapsedSec)
                    }
                    lastSignaledRemainingSec = -1
                    advanceToNextInterval()
                }
            }
        }
    }

    fun togglePause() {
        _uiState.update { state ->
            val newIsPaused = !state.isPaused
            val now = timeProvider.currentTimeMillis()
            if (newIsPaused) {
                pausedAtTimestamp = now
            } else {
                pausedAtTimestamp?.let { pauseStart ->
                    val pauseDuration = now - pauseStart
                    totalPausedDurationMillis += pauseDuration
                    intervalEndTimestamp += pauseDuration
                }
                pausedAtTimestamp = null
            }
            state.copy(isPaused = newIsPaused)
        }
    }

    fun setExerciseCompletionForCurrentRest(success: Boolean) {
        _uiState.update { state ->
            state.copy(
                currentRestExerciseCompleted = success,
                hasAnyFailedExercise = state.hasAnyFailedExercise || !success
            )
        }
    }

    fun onNextClicked() {
        viewModelScope.launch {
            val state = _uiState.value
            if (state.isFinished) return@launch

            val remaining = state.intervalRemainingSeconds
            val bonus = if (remaining > 60) 60 else 0

            _uiState.update {
                it.copy(
                    bonusSeconds = it.bonusSeconds + bonus,
                    overallElapsedSeconds = (it.overallElapsedSeconds + remaining + bonus).coerceAtMost(it.overallTotalSeconds)
                )
            }

            lastSignaledRemainingSec = -1
            advanceToNextInterval()
        }
    }

    private suspend fun advanceToNextInterval() {
        val state = _uiState.value
        val settings = state.settings
        val now = timeProvider.currentTimeMillis()

        var pushUpsSets = state.completedPushUpsSets
        var crunchesSets = state.completedCrunchesSets
        var plankSets = state.completedPlankSets

        if (state.isWorkInterval) {
            val completedExercise = getExerciseForSet(state.currentSet)
            when {
                completedExercise.name.contains("Отжимания", ignoreCase = true) -> pushUpsSets++
                completedExercise.name.contains("Скручивания", ignoreCase = true) -> crunchesSets++
                completedExercise.name.contains("Планка", ignoreCase = true) -> plankSets++
            }

            val nextExercise = getExerciseForSet(state.currentSet + 1)
            val restDuration = settings.restIntervalSec
            intervalEndTimestamp = now + (restDuration * 1000L)
            lastSignaledRemainingSec = -1

            _uiState.update {
                it.copy(
                    isWorkInterval = false,
                    currentExerciseName = "Отдых",
                    lastExerciseCompletedName = completedExercise.name,
                    currentRestExerciseCompleted = true,
                    targetText = "Отдых перед ${nextExercise.name}",
                    nextExerciseText = getNextExerciseText(it.currentSet, settings),
                    intervalRemainingSeconds = restDuration,
                    intervalTotalSeconds = restDuration,
                    completedPushUpsSets = pushUpsSets,
                    completedCrunchesSets = crunchesSets,
                    completedPlankSets = plankSets
                )
            }
        } else {
            val nextSet = state.currentSet + 1
            if (nextSet > settings.totalSets) {
                finishWorkout()
            } else {
                val nextExercise = getExerciseForSet(nextSet)
                val nextWorkDuration = getWorkDurationForExercise(nextExercise, settings)
                intervalEndTimestamp = now + (nextWorkDuration * 1000L)
                lastSignaledRemainingSec = -1

                _uiState.update {
                    it.copy(
                        currentSet = nextSet,
                        isWorkInterval = true,
                        currentExerciseName = nextExercise.name,
                        targetText = nextExercise.targetText,
                        nextExerciseText = getNextExerciseText(nextSet, settings),
                        intervalRemainingSeconds = nextWorkDuration,
                        intervalTotalSeconds = nextWorkDuration
                    )
                }
            }
        }
    }

    fun finishWorkoutEarly() {
        viewModelScope.launch {
            finishWorkout()
        }
    }

    private suspend fun finishWorkout() {
        timerJob?.cancel()
        val state = _uiState.value

        val totalPushUps = state.completedPushUpsSets * state.settings.pushUpsCount
        val totalCrunches = state.completedCrunchesSets * state.settings.crunchesCount

        val plankExercise = activeExercises.firstOrNull { it.name.contains("планка", ignoreCase = true) }
        val plankSecPerSet = plankExercise?.targetValue ?: state.settings.plankDurationSec
        val totalPlankSec = state.completedPlankSets * plankSecPerSet

        val rawResult = WorkoutResult(
            dateMillis = timeProvider.currentTimeMillis(),
            durationSeconds = state.overallElapsedSeconds,
            totalSets = state.settings.totalSets,
            completedSets = (state.completedPushUpsSets + state.completedCrunchesSets + state.completedPlankSets),
            totalPushUps = totalPushUps,
            totalCrunches = totalCrunches,
            totalPlankSeconds = totalPlankSec,
            bonusSeconds = state.bonusSeconds,
            xpEarned = 0,
            hasFailedExercises = state.hasAnyFailedExercise
        )

        val savedResult = saveWorkoutResultUseCase(rawResult)

        _uiState.update {
            it.copy(
                isFinished = true,
                savedResult = savedResult
            )
        }
    }

    private fun getNextExerciseText(currentSet: Int, settings: WorkoutSettings): String {
        val nextSet = currentSet + 1
        if (nextSet > settings.totalSets) return "Завершение тренировки"
        val nextExercise = getExerciseForSet(nextSet)
        return "Далее: ${nextExercise.name} (${nextExercise.targetText})"
    }

    override fun onCleared() {
        super.onCleared()
        timerJob?.cancel()
        soundVibratorManager.release()
    }
}
