package com.dwaak.app.ui.screens.onboarding

// ⚠️ هذا الملف فيه الكود كامل فالرد السابق
// انسخو من قسم "Onboarding" - OnboardingScreen.kt
// أو طلب مني نعطيه ليك كامل

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel

@Composable
fun OnboardingScreen(
    onComplete: () -> Unit,
    viewModel: OnboardingViewModel = hiltViewModel()
) {
    // TODO: انسخ الكود كامل من الرد السابق
    // أو طلب مني نعطيه ليك
    
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp)
    ) {
        Text("Onboarding Screen", style = MaterialTheme.typography.headlineMedium)
        // Add the full onboarding UI here
    }
}
