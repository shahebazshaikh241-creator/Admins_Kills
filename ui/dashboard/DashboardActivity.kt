package com.shieldguard.app.ui.dashboard

import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.shieldguard.app.R
import com.shieldguard.app.repository.SecurityRepository
import com.shieldguard.app.utils.PermissionHelper

class DashboardActivity : AppCompatActivity() {

    private lateinit var btnScan: Button
    private lateinit var tvStatus: TextView
    private lateinit var btnOpenSettings: Button
    private lateinit var securityRepository: SecurityRepository

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_dashboard)

        btnScan = findViewById(R.id.btnScan)
        tvStatus = findViewById(R.id.tvStatus)
        btnOpenSettings = findViewById(R.id.btnOpenDeviceAdminSettings)
        
        securityRepository = SecurityRepository(this)

        btnOpenSettings.setOnClickListener {
            PermissionHelper.openSecuritySettings(this)
        }

        btnScan.setOnClickListener {
            performScan()
        }
    }

    private fun performScan() {
        tvStatus.text = "Scanning device for hidden device admins..."
        
        val threats = securityRepository.scanDeviceForThreats()

        if (threats.isNotEmpty()) {
            val threatNames = threats.joinToString("\n") { "⚠️ ${it.appName} [${it.threatLevel}]" }
            tvStatus.text = "DANGER! Found potential security risks:\n\n$threatNames"
            btnOpenSettings.visibility = View.VISIBLE
        } else {
            tvStatus.text = "✅ No active Device Admin threats found. Device looks clean!"
            btnOpenSettings.visibility = View.GONE
        }
    }
}
