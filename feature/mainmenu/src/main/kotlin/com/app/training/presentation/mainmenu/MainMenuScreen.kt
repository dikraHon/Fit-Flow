package com.app.training.presentation.mainmenu

import android.Manifest
import android.content.pm.PackageManager
import android.os.Build
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.outlined.Schedule
import androidx.compose.material.icons.outlined.SignalCellularAlt
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.content.ContextCompat
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.app.training.domain.model.ReminderFrequency
import com.app.training.ui.components.FitFlowGradientButton
import com.app.training.ui.components.FitFlowReminderDialog
import com.app.training.ui.components.FitFlowTopBrandBar
import com.app.training.ui.theme.FitFlowColors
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
    val userProgress = menuState.userProgress
    val reminders = menuState.reminderSettings
    var showChoiceDialog by remember { mutableStateOf(false) }
    var showReminderDialog by remember { mutableStateOf(false) }

    val notificationPermissionLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestPermission()
    ) { /* scheduling already handles permission checks safely */ }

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
        AlertDialog(
            onDismissRequest = { showChoiceDialog = false },
            containerColor = Color(0xFF041428),
            titleContentColor = FitFlowColors.TextPrimary,
            textContentColor = FitFlowColors.TextSecondary,
            title = {
                Text(
                    text = "Тренировка за сегодня",
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold
                )
            },
            text = {
                Text(
                    text = "Вы сегодня уже тренировались (выполнено подходов: ${menuState.completedSetsToday}). Хотите продолжить или начать новую?",
                    fontSize = 14.sp
                )
            },
            confirmButton = {
                Button(
                    onClick = {
                        showChoiceDialog = false
                        onNavigateToTimer(true)
                    },
                    shape = RoundedCornerShape(12.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color(0xFF007B93),
                        contentColor = Color.White
                    )
                ) {
                    Text(
                        text = "Продолжить",
                        fontWeight = FontWeight.SemiBold
                    )
                }
            },
            dismissButton = {
                OutlinedButton(
                    onClick = {
                        showChoiceDialog = false
                        onNavigateToTimer(false)
                    },
                    shape = RoundedCornerShape(12.dp),
                    border = BorderStroke(1.dp, FitFlowColors.InputBorder)
                ) {
                    Text(
                        text = "Новая тренировка",
                        color = FitFlowColors.BrandAccent
                    )
                }
            },
            shape = RoundedCornerShape(22.dp)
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

        // Greeting
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp)
        ) {
            Text(
                text = if (menuState.userName.isNotBlank()) {
                    "Привет, ${menuState.userName}!"
                } else {
                    "Привет!"
                },
                color = FitFlowColors.TextPrimary,
                fontSize = 25.sp,
                fontWeight = FontWeight.Bold
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = "Давай сегодня сделаем шаг к твоей цели!",
                color = FitFlowColors.TextSecondary,
                fontSize = 14.sp,
                lineHeight = 19.sp
            )
        }

        Spacer(modifier = Modifier.height(14.dp))

        // Compact Level & XP Progress Card
        val levelCardShape = RoundedCornerShape(20.dp)
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp)
                .clip(levelCardShape)
                .background(FitFlowColors.SurfaceDark, levelCardShape)
                .border(1.dp, FitFlowColors.InputBorder, levelCardShape)
                .clickable(onClick = onNavigateToStatistics)
                .padding(horizontal = 16.dp, vertical = 14.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(46.dp)
                    .shadow(
                        elevation = 10.dp,
                        shape = CircleShape,
                        ambientColor = FitFlowColors.CyanStart.copy(alpha = 0.5f),
                        spotColor = FitFlowColors.CyanStart.copy(alpha = 0.5f)
                    )
                    .clip(CircleShape)
                    .background(
                        brush = Brush.linearGradient(
                            colors = listOf(FitFlowColors.CyanStart, FitFlowColors.BlueEnd)
                        )
                    ),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = Icons.Default.Star,
                    contentDescription = "Уровень",
                    tint = Color.White,
                    modifier = Modifier.size(25.dp)
                )
            }

            Spacer(modifier = Modifier.width(14.dp))

            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = "Уровень ${userProgress.level}",
                    color = FitFlowColors.TextPrimary,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.SemiBold
                )
                Spacer(modifier = Modifier.height(7.dp))

                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(7.dp)
                        .clip(RoundedCornerShape(4.dp))
                        .background(FitFlowColors.InputBorder.copy(alpha = 0.65f))
                ) {
                    val progressFraction = userProgress.progressPercentage.coerceIn(0f, 1f)
                    if (progressFraction > 0f) {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth(progressFraction)
                                .height(7.dp)
                                .clip(RoundedCornerShape(4.dp))
                                .background(
                                    brush = Brush.horizontalGradient(
                                        colors = listOf(FitFlowColors.CyanStart, FitFlowColors.BlueEnd)
                                    )
                                )
                        )
                    }
                }

                Spacer(modifier = Modifier.height(5.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(
                        text = "${userProgress.xpInCurrentLevel} XP",
                        color = FitFlowColors.BrandAccent,
                        fontSize = 11.sp
                    )
                    Text(
                        text = "${userProgress.nextLevelXp} XP до уровня ${userProgress.level + 1}",
                        color = FitFlowColors.TextSecondary.copy(alpha = 0.85f),
                        fontSize = 11.sp
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Compact 2x2 Workout Cards Grid
        val cards = menuState.workoutCards
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                cards.getOrNull(0)?.let { card ->
                    WorkoutSummaryCard(
                        card = card,
                        isSelected = menuState.selectedCardId == card.id,
                        onClick = { viewModel.selectWorkoutCard(card.id) },
                        modifier = Modifier.weight(1f)
                    )
                }
                cards.getOrNull(1)?.let { card ->
                    WorkoutSummaryCard(
                        card = card,
                        isSelected = menuState.selectedCardId == card.id,
                        onClick = { viewModel.selectWorkoutCard(card.id) },
                        modifier = Modifier.weight(1f)
                    )
                }
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                cards.getOrNull(2)?.let { card ->
                    WorkoutSummaryCard(
                        card = card,
                        isSelected = menuState.selectedCardId == card.id,
                        onClick = { viewModel.selectWorkoutCard(card.id) },
                        modifier = Modifier.weight(1f)
                    )
                }
                AddWorkoutCard(
                    onClick = onNavigateToSettings,
                    modifier = Modifier.weight(1f)
                )
            }
        }

        Spacer(modifier = Modifier.height(18.dp))

        // Primary Start Button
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

@Composable
private fun WorkoutSummaryCard(
    card: WorkoutCardUiModel,
    isSelected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val shape = RoundedCornerShape(20.dp)
    val cardModifier = if (isSelected) {
        modifier
            .height(126.dp)
            .shadow(
                elevation = 14.dp,
                shape = shape,
                ambientColor = FitFlowColors.CyanStart.copy(alpha = 0.45f),
                spotColor = FitFlowColors.CyanStart.copy(alpha = 0.45f)
            )
            .clip(shape)
            .background(Color(0xE6041428), shape)
            .border(1.2.dp, FitFlowColors.DrawerActiveBorder, shape)
            .clickable(onClick = onClick)
    } else {
        modifier
            .height(126.dp)
            .clip(shape)
            .background(Color(0xCC041224), shape)
            .border(1.dp, FitFlowColors.InputBorder.copy(alpha = 0.85f), shape)
            .clickable(onClick = onClick)
    }

    val titleStyle = if (isSelected) {
        TextStyle(
            brush = Brush.horizontalGradient(
                listOf(FitFlowColors.BlueEnd, FitFlowColors.CyanStart)
            ),
            fontSize = 15.5.sp,
            fontWeight = FontWeight.Bold
        )
    } else {
        TextStyle(
            color = FitFlowColors.TextPrimary,
            fontSize = 15.sp,
            fontWeight = FontWeight.Bold
        )
    }

    val metaColor = if (isSelected) FitFlowColors.TextPrimary.copy(alpha = 0.9f) else FitFlowColors.TextSecondary.copy(alpha = 0.85f)

    Column(
        modifier = cardModifier.padding(12.dp),
        verticalArrangement = Arrangement.SpaceBetween
    ) {
        Column {
            Text(
                text = card.title,
                style = titleStyle,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
            Spacer(modifier = Modifier.height(3.dp))
            Text(
                text = card.subtitle,
                color = if (isSelected) FitFlowColors.TextPrimary.copy(alpha = 0.9f) else FitFlowColors.TextPlaceholder,
                fontSize = 10.5.sp,
                lineHeight = 13.sp,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis
            )
        }

        Column(verticalArrangement = Arrangement.spacedBy(3.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(
                    imageVector = Icons.Outlined.Schedule,
                    contentDescription = null,
                    tint = metaColor,
                    modifier = Modifier.size(13.dp)
                )
                Spacer(modifier = Modifier.width(5.dp))
                Text(
                    text = card.durationText,
                    color = metaColor,
                    fontSize = 11.sp,
                    lineHeight = 14.sp
                )
            }
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(
                    imageVector = Icons.Outlined.SignalCellularAlt,
                    contentDescription = null,
                    tint = metaColor,
                    modifier = Modifier.size(13.dp)
                )
                Spacer(modifier = Modifier.width(5.dp))
                Text(
                    text = card.levelText,
                    color = metaColor,
                    fontSize = 11.sp,
                    lineHeight = 14.sp,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }
        }
    }
}

@Composable
private fun AddWorkoutCard(
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val shape = RoundedCornerShape(20.dp)
    Column(
        modifier = modifier
            .height(126.dp)
            .clip(shape)
            .background(Color(0xCC041224), shape)
            .border(1.dp, FitFlowColors.InputBorder.copy(alpha = 0.85f), shape)
            .clickable(onClick = onClick)
            .padding(12.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Box(
            modifier = Modifier
                .size(40.dp)
                .clip(CircleShape)
                .border(1.6.dp, FitFlowColors.TextSecondary, CircleShape),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = Icons.Default.Add,
                contentDescription = "Добавить тренировку",
                tint = FitFlowColors.TextPrimary,
                modifier = Modifier.size(22.dp)
            )
        }
        Spacer(modifier = Modifier.height(8.dp))
        Text(
            text = "Добавить тренировку",
            color = FitFlowColors.TextSecondary,
            fontSize = 11.sp,
            textAlign = TextAlign.Center,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis
        )
    }
}
