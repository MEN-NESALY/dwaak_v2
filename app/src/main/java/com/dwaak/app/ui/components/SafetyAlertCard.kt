package com.dwaak.app.ui.components

import androidx.compose.foundation.layout.*
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.dwaak.app.domain.model.AlertLevel
import com.dwaak.app.domain.model.SafetyAlert
import com.dwaak.app.ui.theme.*

@Composable
fun SafetyAlertCard(
    alert: SafetyAlert,
    modifier: Modifier = Modifier
) {
    val backgroundColor = when (alert.level) {
        AlertLevel.SAFE -> SuccessGreenLight
        AlertLevel.INFO -> InfoBlueLight
        AlertLevel.WARNING -> WarningAmberLight
        AlertLevel.DANGER -> DangerRedLight
    }

    val borderColor = when (alert.level) {
        AlertLevel.SAFE -> SuccessGreen
        AlertLevel.INFO -> InfoBlue
        AlertLevel.WARNING -> WarningAmber
        AlertLevel.DANGER -> DangerRed
    }

    val icon = when (alert.level) {
        AlertLevel.SAFE -> "✅"
        AlertLevel.INFO -> "ℹ️"
        AlertLevel.WARNING -> "⚠️"
        AlertLevel.DANGER -> "⛔"
    }

    Card(
        modifier = modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = backgroundColor)
    ) {
        Row(
            modifier = Modifier.padding(16.dp)
        ) {
            Text(icon, modifier = Modifier.padding(end = 12.dp))

            Column {
                Text(
                    text = alert.title,
                    fontWeight = FontWeight.Bold,
                    color = borderColor
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = alert.message,
                    style = MaterialTheme.typography.bodySmall
                )
            }
        }
    }
}
