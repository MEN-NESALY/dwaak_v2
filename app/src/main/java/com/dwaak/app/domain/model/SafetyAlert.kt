package com.dwaak.app.domain.model

data class SafetyAlert(
    val level: AlertLevel,
    val title: String,
    val message: String
)

enum class AlertLevel {
    SAFE,
    INFO,
    WARNING,
    DANGER
}
