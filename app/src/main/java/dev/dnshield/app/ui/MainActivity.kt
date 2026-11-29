package dev.dnshield.app.ui

import android.Manifest
import android.content.Intent
import android.content.pm.PackageManager
import android.net.Uri
import android.net.VpnService
import android.os.Build
import android.os.Bundle
import android.os.PowerManager
import android.provider.Settings
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.contract.ActivityResultContracts
import dev.dnshield.app.engine.Engine
import dev.dnshield.app.vpn.ShieldVpnService

class MainActivity : ComponentActivity() {

    private val vpnConsent = registerForActivityResult(ActivityResultContracts.StartActivityForResult()) {
        if (it.resultCode == RESULT_OK) ShieldVpnService.start(this)
    }
    private val notifPermission = registerForActivityResult(ActivityResultContracts.RequestPermission()) {}
    private val batteryExemption = registerForActivityResult(ActivityResultContracts.StartActivityForResult()) {}

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        Engine.init(this)
        enableEdgeToEdge()
        setContent { App(onToggle = ::toggle) }
    }

    private fun toggle() {
        if (Engine.running.value) {
            ShieldVpnService.stop(this)
            return
        }
        if (Build.VERSION.SDK_INT >= 33 &&
            checkSelfPermission(Manifest.permission.POST_NOTIFICATIONS) != PackageManager.PERMISSION_GRANTED
        ) {
            notifPermission.launch(Manifest.permission.POST_NOTIFICATIONS)
        }
        // Sin esto, el sistema (no solo Xiaomi) puede matar el servicio en segundo plano y la
        // protección se apaga sola. Es el dialogo propio de Android: "permitir que ignore la
        // optimizacion de bateria", igual en cualquier marca (en MIUI ademas hay un "Inicio
        // automatico" aparte, que se ofrece en Ajustes > General porque no tiene un permiso estandar).
        requestBatteryExemption()
        val consent = VpnService.prepare(this)
        if (consent != null) vpnConsent.launch(consent) else ShieldVpnService.start(this)
    }

    private fun requestBatteryExemption() {
        val pm = getSystemService(PowerManager::class.java) ?: return
        if (pm.isIgnoringBatteryOptimizations(packageName)) return
        val intent = Intent(Settings.ACTION_REQUEST_IGNORE_BATTERY_OPTIMIZATIONS, Uri.parse("package:$packageName"))
        runCatching { batteryExemption.launch(intent) }
    }
}
