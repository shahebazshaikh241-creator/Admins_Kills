package com.shieldguard.app.data.model

data class ThreatAppInfo(
    val appName: String,
    val packageName: String,
    val isDeviceAdmin: Boolean,
    val hasAccessibilityAccess: Boolean,
    val threatLevel: String
)
