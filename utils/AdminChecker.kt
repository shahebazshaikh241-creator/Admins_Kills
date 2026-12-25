package com.shieldguard.app.utils

import android.app.admin.DevicePolicyManager
import android.content.ComponentName
import android.content.Context
import android.content.pm.PackageManager
import com.shieldguard.app.data.model.ThreatAppInfo

object AdminChecker {

    fun scanForThreats(context: Context): List<ThreatAppInfo> {
        val threatList = mutableListOf<ThreatAppInfo>()
        val packageManager = context.packageManager
        val devicePolicyManager = context.getSystemService(Context.DEVICE_POLICY_MANAGER_SERVICE) as DevicePolicyManager

        val flags = PackageManager.GET_META_DATA or PackageManager.GET_PERMISSIONS
        val installedApps = packageManager.getInstalledPackages(flags)

        for (packageInfo in installedApps) {
            val packageName = packageInfo.packageName
            
            if (packageName == context.packageName) continue

            // Check if active device admin
            val isAdmin = try {
                devicePolicyManager.isAdminActive(ComponentName(packageName, ""))
            } catch (e: Exception) {
                false
            }

            val requestedPermissions = packageInfo.requestedPermissions ?: emptyArray()
            val hasDangerousPerms = requestedPermissions.any { 
                it.contains("CAMERA") || it.contains("RECORD_AUDIO") || it.contains("ACCESS_FINE_LOCATION")
            }

            if (isAdmin || hasDangerousPerms) {
                threatList.add(
                    ThreatAppInfo(
                        appName = packageInfo.applicationInfo?.loadLabel(packageManager)?.toString() ?: "Unknown App",
                        packageName = packageName,
                        isDeviceAdmin = isAdmin,
                        hasAccessibilityAccess = false,
                        threatLevel = if (isAdmin) "HIGH" else "MEDIUM"
                    )
                )
            }
        }
        return threatList
    }
}
