package com.shieldguard.app.repository

import android.content.Context
import com.shieldguard.app.data.model.ThreatAppInfo
import com.shieldguard.app.utils.AdminChecker

class SecurityRepository(private val context: Context) {

    fun scanDeviceForThreats(): List<ThreatAppInfo> {
        // Calls our AdminChecker utility to fetch active threats
        return AdminChecker.scanForThreats(context)
    }
}
