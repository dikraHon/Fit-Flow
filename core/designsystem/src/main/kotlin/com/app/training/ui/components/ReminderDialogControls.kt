package com.app.training.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Remove
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.app.training.ui.theme.FitFlowColors

@Composable
internal fun ReminderFrequencySelector(
    options: List<String>,
    selectedIndex: Int,
    onSelect: (Int) -> Unit
) {
    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        options.forEachIndexed { index, label ->
            val isSelected = selectedIndex == index
            val shape = RoundedCornerShape(14.dp)
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(shape)
                    .background(
                        color = if (isSelected) FitFlowColors.DrawerActiveBg else FitFlowColors.InputBackground,
                        shape = shape
                    )
                    .border(
                        width = if (isSelected) 1.2.dp else 1.dp,
                        color = if (isSelected) FitFlowColors.DrawerActiveBorder else FitFlowColors.InputBorder,
                        shape = shape
                    )
                    .clickable { onSelect(index) }
                    .padding(horizontal = 16.dp, vertical = 12.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    text = label,
                    color = if (isSelected) FitFlowColors.DrawerActiveContent else FitFlowColors.TextPrimary,
                    fontSize = 15.sp,
                    fontWeight = if (isSelected) FontWeight.SemiBold else FontWeight.Normal
                )
                Box(
                    modifier = Modifier
                        .size(16.dp)
                        .clip(CircleShape)
                        .border(
                            width = 2.dp,
                            color = if (isSelected) FitFlowColors.CyanStart else FitFlowColors.InputBorder,
                            shape = CircleShape
                        )
                        .background(
                            if (isSelected) FitFlowColors.CyanStart else Color.Transparent,
                            CircleShape
                        )
                )
            }
        }
    }
}

@Composable
internal fun TimeUnitStepper(
    value: String,
    onDecrement: () -> Unit,
    onIncrement: () -> Unit
) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        IconButton(
            onClick = onDecrement,
            modifier = Modifier
                .size(34.dp)
                .clip(CircleShape)
                .background(FitFlowColors.InputBorder.copy(alpha = 0.4f))
        ) {
            Icon(
                imageVector = Icons.Default.Remove,
                contentDescription = "Decrease",
                tint = FitFlowColors.TextPrimary,
                modifier = Modifier.size(18.dp)
            )
        }
        Spacer(modifier = Modifier.width(8.dp))
        Text(
            text = value,
            color = FitFlowColors.TextPrimary,
            fontSize = 22.sp,
            fontWeight = FontWeight.Bold,
            textAlign = TextAlign.Center,
            modifier = Modifier.width(34.dp)
        )
        Spacer(modifier = Modifier.width(8.dp))
        IconButton(
            onClick = onIncrement,
            modifier = Modifier
                .size(34.dp)
                .clip(CircleShape)
                .background(FitFlowColors.InputBorder.copy(alpha = 0.4f))
        ) {
            Icon(
                imageVector = Icons.Default.Add,
                contentDescription = "Increase",
                tint = FitFlowColors.TextPrimary,
                modifier = Modifier.size(18.dp)
            )
        }
    }
}
