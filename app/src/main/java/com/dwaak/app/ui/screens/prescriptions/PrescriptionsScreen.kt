package com.dwaak.app.ui.screens.prescriptions

// ⚠️ انسخ الكود كامل من الرد السابق - قسم الوصفات

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.hilt.navigation.compose.hiltViewModel

@Composable
fun PrescriptionsScreen(
    onAddClick: () -> Unit,
    onPrescriptionClick: (String) -> Unit,
    onBackClick: () -> Unit,
    viewModel: PrescriptionViewModel = hiltViewModel()
) {
    // TODO: انسخ الكود كامل من الرد السابق
    Column(modifier = Modifier.fillMaxSize()) {
        Text("Prescriptions Screen")
    }
}
