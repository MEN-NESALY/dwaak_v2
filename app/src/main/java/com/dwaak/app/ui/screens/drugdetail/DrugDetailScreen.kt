package com.dwaak.app.ui.screens.drugdetail

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.dwaak.app.ui.components.SafetyAlertCard

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DrugDetailScreen(
    onBackClick: () -> Unit,
    viewModel: DrugDetailViewModel = hiltViewModel()
) {
    val drug by viewModel.drug.collectAsState()
    val safetyAlerts by viewModel.safetyAlerts.collectAsState()
    val isLoading by viewModel.isLoading.collectAsState()

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(drug?.name ?: "تفاصيل الدواء") },
                navigationIcon = {
                    IconButton(onClick = onBackClick) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "رجوع")
                    }
                }
            )
        }
    ) { padding ->
        if (isLoading) {
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                CircularProgressIndicator()
            }
        } else {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding)
                    .verticalScroll(rememberScrollState())
                    .padding(16.dp)
            ) {
                Text(
                    "🔍 التحقق الذكي من السلامة",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold
                )
                Spacer(modifier = Modifier.height(8.dp))

                safetyAlerts.forEach { alert ->
                    SafetyAlertCard(alert = alert)
                    Spacer(modifier = Modifier.height(8.dp))
                }

                Spacer(modifier = Modifier.height(16.dp))

                drug?.let { d ->
                    Text(
                        "📋 معلومات الدواء",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(modifier = Modifier.height(8.dp))

                    InfoRow("المادة الفعالة", d.activeIngredient)
                    InfoRow("الجرعة", d.dosage)
                    InfoRow("الثمن", d.price)
                    InfoRow("الوصفة", if (d.requiresPrescription) "ضرورية 🔴" else "بدون وصفة 🟢")
                    InfoRow("التخزين", d.storage)

                    Spacer(modifier = Modifier.height(16.dp))

                    Text(
                        "💊 دواعي الاستعمال",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    d.indications.forEach { indication ->
                        Text("• $indication", modifier = Modifier.padding(start = 8.dp))
                    }

                    Spacer(modifier = Modifier.height(16.dp))

                    Text(
                        "⚠️ الأعراض الجانبية",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    d.sideEffects.forEach { effect ->
                        Text("• $effect", modifier = Modifier.padding(start = 8.dp))
                    }

                    Spacer(modifier = Modifier.height(16.dp))

                    Text(
                        "🔄 البدائل المتاحة",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    d.alternatives.forEach { alt ->
                        Card(modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp)) {
                            Row(
                                modifier = Modifier.padding(12.dp),
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Column {
                                    Text(alt.name, fontWeight = FontWeight.Medium)
                                    Text(
                                        if (alt.inStock) "✅ متوفر" else "❌ غير متوفر",
                                        style = MaterialTheme.typography.bodySmall
                                    )
                                }
                                Text(alt.price, color = MaterialTheme.colorScheme.primary)
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun InfoRow(label: String, value: String) {
    Card(
        modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp)
    ) {
        Row(
            modifier = Modifier.padding(12.dp),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(label, color = MaterialTheme.colorScheme.onSurfaceVariant)
            Text(value, fontWeight = FontWeight.Medium)
        }
    }
}
