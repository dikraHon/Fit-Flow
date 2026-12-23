package com.app.training.ui.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.ExitToApp
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.app.training.core.designsystem.R
import com.app.training.ui.theme.FitFlowColors

data class FitFlowDrawerItem(
    val id: String,
    val label: String,
    val icon: ImageVector
)

@Composable
fun FitFlowDrawerContent(
    items: List<FitFlowDrawerItem>,
    selectedId: String,
    onItemClick: (FitFlowDrawerItem) -> Unit,
    onExitClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val drawerShape = RoundedCornerShape(topEnd = 28.dp, bottomEnd = 28.dp)
    val drawerGradient = Brush.horizontalGradient(
        colorStops = arrayOf(
            0.0f to FitFlowColors.DrawerStartDark,
            0.55f to FitFlowColors.DrawerMidNavy,
            1.0f to FitFlowColors.DrawerEndBlue
        )
    )

    Column(
        modifier = modifier
            .width(290.dp)
            .fillMaxHeight()
            .clip(drawerShape)
            .background(brush = drawerGradient, shape = drawerShape)
            .statusBarsPadding()
            .navigationBarsPadding()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 20.dp, vertical = 28.dp)
    ) {
        // Brand Header
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.padding(horizontal = 4.dp)
        ) {
            Image(
                painter = painterResource(id = R.drawable.icon_logo_app),
                contentDescription = "FitFlow",
                contentScale = ContentScale.Fit,
                modifier = Modifier.size(38.dp)
            )
            Spacer(modifier = Modifier.width(12.dp))
            Column {
                Text(
                    text = buildAnnotatedString {
                        withStyle(
                            SpanStyle(
                                color = FitFlowColors.TextPrimary,
                                fontWeight = FontWeight.ExtraBold
                            )
                        ) {
                            append("Fit")
                        }
                        withStyle(
                            SpanStyle(
                                brush = Brush.horizontalGradient(
                                    listOf(FitFlowColors.BlueEnd, FitFlowColors.CyanStart)
                                ),
                                fontWeight = FontWeight.ExtraBold
                            )
                        ) {
                            append("Flow")
                        }
                    },
                    fontSize = 30.sp,
                    lineHeight = 32.sp
                )
                Text(
                    text = "Твой путь к лучшей версии",
                    color = FitFlowColors.TextSecondary.copy(alpha = 0.85f),
                    fontSize = 11.5.sp
                )
            }
        }

        Spacer(modifier = Modifier.height(40.dp))

        // Navigation Items
        Column(
            verticalArrangement = Arrangement.spacedBy(10.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            items.forEach { item ->
                val isSelected = item.id == selectedId
                FitFlowDrawerMenuItem(
                    item = item,
                    isSelected = isSelected,
                    onClick = { onItemClick(item) }
                )
            }
        }

        Spacer(modifier = Modifier.weight(1f))
        Spacer(modifier = Modifier.height(24.dp))

        // Exit Button
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(24.dp))
                .clickable(onClick = onExitClick)
                .padding(horizontal = 18.dp, vertical = 14.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                imageVector = Icons.AutoMirrored.Outlined.ExitToApp,
                contentDescription = "Выход",
                tint = FitFlowColors.DrawerInactiveContent,
                modifier = Modifier.size(22.dp)
            )
            Spacer(modifier = Modifier.width(14.dp))
            Text(
                text = "Выход",
                color = FitFlowColors.DrawerInactiveContent,
                fontSize = 16.sp,
                fontWeight = FontWeight.Medium
            )
        }
    }
}

@Composable
private fun FitFlowDrawerMenuItem(
    item: FitFlowDrawerItem,
    isSelected: Boolean,
    onClick: () -> Unit
) {
    val shape = RoundedCornerShape(30.dp)
    val contentColor = if (isSelected) {
        FitFlowColors.DrawerActiveContent
    } else {
        FitFlowColors.DrawerInactiveContent
    }

    val containerModifier = if (isSelected) {
        Modifier
            .fillMaxWidth()
            .shadow(
                elevation = 12.dp,
                shape = shape,
                ambientColor = FitFlowColors.CyanStart.copy(alpha = 0.55f),
                spotColor = FitFlowColors.CyanStart.copy(alpha = 0.55f)
            )
            .clip(shape)
            .background(color = FitFlowColors.DrawerActiveBg, shape = shape)
            .border(width = 1.2.dp, color = FitFlowColors.DrawerActiveBorder, shape = shape)
    } else {
        Modifier
            .fillMaxWidth()
            .clip(shape)
            .background(color = Color.Transparent, shape = shape)
    }

    Row(
        modifier = containerModifier
            .clickable(onClick = onClick)
            .padding(horizontal = 20.dp, vertical = 15.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            imageVector = item.icon,
            contentDescription = item.label,
            tint = contentColor,
            modifier = Modifier.size(24.dp)
        )
        Spacer(modifier = Modifier.width(16.dp))
        Text(
            text = item.label,
            color = contentColor,
            fontSize = 17.sp,
            fontWeight = if (isSelected) FontWeight.SemiBold else FontWeight.Medium
        )
    }
}
