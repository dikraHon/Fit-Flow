package com.app.training.presentation.mainmenu.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.outlined.Schedule
import androidx.compose.material.icons.outlined.SignalCellularAlt
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.app.training.presentation.mainmenu.WorkoutCardUiModel
import com.app.training.ui.theme.FitFlowColors

@Composable
internal fun WorkoutSummaryCard(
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
            .background(FitFlowColors.SummaryCardSelectedBg, shape)
            .border(1.2.dp, FitFlowColors.DrawerActiveBorder, shape)
            .clickable(onClick = onClick)
    } else {
        modifier
            .height(126.dp)
            .clip(shape)
            .background(FitFlowColors.SummaryCardBg, shape)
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

    val metaColor = if (isSelected) {
        FitFlowColors.TextPrimary.copy(alpha = 0.9f)
    } else {
        FitFlowColors.TextSecondary.copy(alpha = 0.85f)
    }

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
internal fun AddWorkoutCard(
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val shape = RoundedCornerShape(20.dp)
    Column(
        modifier = modifier
            .height(126.dp)
            .clip(shape)
            .background(FitFlowColors.SummaryCardBg, shape)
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
