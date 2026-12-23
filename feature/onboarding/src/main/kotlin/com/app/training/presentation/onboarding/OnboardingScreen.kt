package com.app.training.presentation.onboarding

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardCapitalization
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.app.training.ui.components.FitFlowGradientButton
import com.app.training.ui.components.FitFlowTextField
import com.app.training.ui.components.FitFlowTopBrandBar
import com.app.training.ui.theme.FitFlowColors
import org.koin.androidx.compose.koinViewModel

@Composable
fun OnboardingScreen(
    onNavigateToMainMenu: () -> Unit,
    viewModel: OnboardingViewModel = koinViewModel()
) {
    val state by viewModel.uiState.collectAsStateWithLifecycle()

    LaunchedEffect(viewModel) {
        viewModel.events.collect { event ->
            when (event) {
                OnboardingEvent.NavigateToMainMenu -> onNavigateToMainMenu()
            }
        }
    }

    if (state.isCheckingProfile) {
        Box(modifier = Modifier.fillMaxSize())
        return
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .statusBarsPadding()
            .navigationBarsPadding()
            .imePadding()
            .verticalScroll(rememberScrollState()),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        FitFlowTopBrandBar(
            onMenuClick = null,
            onNotificationsClick = {},
            showNotificationBadge = true
        )

        Spacer(modifier = Modifier.weight(0.28f))

        Column(
            modifier = Modifier
                .widthIn(max = 460.dp)
                .fillMaxWidth()
                .padding(horizontal = 24.dp),
            verticalArrangement = Arrangement.Center
        ) {
            Text(
                text = "Welcome!",
                color = FitFlowColors.TextPrimary,
                fontSize = 30.sp,
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(6.dp))

            Text(
                text = "Enter your name and start your workout",
                color = FitFlowColors.TextSecondary,
                fontSize = 16.sp
            )

            Spacer(modifier = Modifier.height(28.dp))

            FitFlowTextField(
                value = state.name,
                onValueChange = viewModel::onNameChanged,
                placeholder = "Alex",
                keyboardOptions = KeyboardOptions(
                    capitalization = KeyboardCapitalization.Words,
                    imeAction = ImeAction.Done
                ),
                keyboardActions = KeyboardActions(
                    onDone = { viewModel.onContinueClicked() }
                )
            )

            Spacer(modifier = Modifier.height(24.dp))

            FitFlowGradientButton(
                text = "Continue",
                onClick = viewModel::onContinueClicked,
                enabled = state.canContinue
            )
        }

        Spacer(modifier = Modifier.weight(0.72f))
    }
}
