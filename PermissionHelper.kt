package com.shieldguard.app.utils

import android.content.Context
import android.content.Intent
import android.provider.Settings

object PermissionHelper {
    fun openSecuritySettings(context: Context) {
        val intent = Intent(Settings.ACTION_SECURITY_SETTINGS)
        context.startActivity(intent)
    }
}
