package com.phoenix.challenger21promax

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.provider.Settings
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.compose.BackHandler
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Ink = Color(0xFF111216)
private val Panel = Color(0xFF242630)
private val Gold = Color(0xFFD8AC4A)
private val Silver = Color(0xFFE4E5E8)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { PhoenixApp() }
    }
}

private data class Module(val title: String, val subtitle: String, val icon: ImageVector)
private val modules = listOf(
    Module("Interface", "Launcher, wallpaper and appearance", Icons.Default.Widgets),
    Module("Intelligence", "PHOENIX AI assistant", Icons.Default.AutoAwesome),
    Module("Vision", "Camera and image tools", Icons.Default.CameraAlt),
    Module("Shield", "Privacy and security centre", Icons.Default.Security),
    Module("Control", "Device settings and shortcuts", Icons.Default.Tune),
    Module("Communication", "Calls, messages and contacts", Icons.Default.Chat),
    Module("Power", "Battery and power information", Icons.Default.BatteryChargingFull),
    Module("Storage", "Files and storage information", Icons.Default.Folder),
    Module("Sound", "Audio settings", Icons.Default.VolumeUp),
    Module("Connect", "Network and connected devices", Icons.Default.Wifi),
    Module("Market", "Apps and future PHOENIX releases", Icons.Default.Store),
    Module("Gaming", "Gaming tools", Icons.Default.SportsEsports),
    Module("Lifestyle", "Everyday tools", Icons.Default.CalendarMonth),
    Module("Studio", "Creative tools", Icons.Default.PhotoLibrary),
    Module("Evolution", "Version and update information", Icons.Default.SystemUpdate)
)

@Composable
private fun PhoenixApp() {
    var selected by remember { mutableStateOf<Module?>(null) }
    val context = LocalContext.current
    BackHandler(enabled = selected != null) { selected = null }

    MaterialTheme(colorScheme = darkColorScheme(
        background = Ink, surface = Panel, primary = Gold,
        onBackground = Silver, onSurface = Silver
    )) {
        Surface(modifier = Modifier.fillMaxSize(), color = Ink) {
            if (selected == null) {
                Dashboard(onSelect = { selected = it })
            } else {
                ModuleScreen(module = selected!!, onBack = { selected = null }, onAction = { action ->
                    try {
                        context.startActivity(action)
                    } catch (_: Exception) { }
                })
            }
        }
    }
}

@Composable
private fun Dashboard(onSelect: (Module) -> Unit) {
    Column(Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(horizontal = 18.dp)) {
        Spacer(Modifier.height(26.dp))
        Text("✦ PHOENIX", modifier = Modifier.fillMaxWidth(), color = Gold,
            fontSize = 30.sp, fontWeight = FontWeight.Black, textAlign = TextAlign.Center)
        Text("CHALLENGER 21 PRO MAX", modifier = Modifier.fillMaxWidth(), color = Silver,
            fontSize = 13.sp, fontWeight = FontWeight.Bold, letterSpacing = 2.sp, textAlign = TextAlign.Center)
        Text("RISE. EVOLVE. TRANSCEND.", modifier = Modifier.fillMaxWidth().padding(top = 8.dp),
            color = Gold, fontSize = 10.sp, fontWeight = FontWeight.Bold, letterSpacing = 2.sp, textAlign = TextAlign.Center)
        Spacer(Modifier.height(28.dp))
        Text("Your integrated Android experience", modifier = Modifier.fillMaxWidth(),
            color = Silver, fontSize = 17.sp, fontWeight = FontWeight.SemiBold, textAlign = TextAlign.Center)
        Spacer(Modifier.height(20.dp))
        LazyVerticalGrid(
            columns = GridCells.Fixed(2), modifier = Modifier.fillMaxWidth().heightIn(max = 1500.dp),
            userScrollEnabled = false, horizontalArrangement = Arrangement.spacedBy(12.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(modules) { module ->
                ModuleCard(module = module, onClick = { onSelect(module) })
            }
        }
        Spacer(Modifier.height(24.dp))
        Text("PHOENIX FOUNDATION • BUILD 0.1.0", modifier = Modifier.fillMaxWidth().padding(bottom = 24.dp),
            color = Color.Gray, fontSize = 10.sp, textAlign = TextAlign.Center)
    }
}

@Composable
private fun ModuleCard(module: Module, onClick: () -> Unit) {
    Column(
        Modifier.fillMaxWidth().height(126.dp).background(Panel, RoundedCornerShape(22.dp))
            .clickable(onClick = onClick).padding(17.dp),
        verticalArrangement = Arrangement.Center
    ) {
        Icon(module.icon, contentDescription = null, tint = Gold, modifier = Modifier.size(27.dp))
        Spacer(Modifier.height(12.dp))
        Text(module.title, color = Silver, fontWeight = FontWeight.Bold, fontSize = 16.sp)
        Text(module.subtitle, color = Color.LightGray, fontSize = 10.sp, maxLines = 2)
    }
}

@Composable
private fun ModuleScreen(module: Module, onBack: () -> Unit, onAction: (Intent) -> Unit) {
    Column(Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(20.dp)) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Text("‹  Back", color = Gold, fontWeight = FontWeight.Bold,
                modifier = Modifier.clickable { onBack() }.padding(8.dp))
        }
        Spacer(Modifier.height(26.dp))
        Icon(module.icon, contentDescription = null, tint = Gold, modifier = Modifier.size(44.dp))
        Spacer(Modifier.height(12.dp))
        Text(module.title, color = Silver, fontSize = 27.sp, fontWeight = FontWeight.Bold)
        Text(module.subtitle, color = Gold, fontSize = 13.sp)
        Spacer(Modifier.height(22.dp))
        when (module.title) {
            "Intelligence" -> InfoPanel("PHOENIX AI", "The assistant interface is reserved for the next integration. This foundation build does not yet contain an online AI service.")
            "Vision" -> {
                InfoPanel("Camera access", "Open the camera app already installed on this phone. Image quality depends on the phone's camera hardware and supported camera software.")
                ActionButton("Open camera") { onAction(Intent("android.media.action.IMAGE_CAPTURE")) }
            }
            "Control" -> {
                InfoPanel("Android settings", "Open the device settings managed by Android.")
                ActionButton("Open system settings") { onAction(Intent(Settings.ACTION_SETTINGS)) }
            }
            "Shield" -> {
                InfoPanel("Privacy and security", "Use Android's built-in security and app permission controls. PHOENIX does not claim to replace Android security.")
                ActionButton("Open app settings") { onAction(Intent(Settings.ACTION_APPLICATION_DETAILS_SETTINGS, Uri.parse("package:com.phoenix.challenger21promax"))) }
                ActionButton("Open security settings") { onAction(Intent(Settings.ACTION_SECURITY_SETTINGS)) }
            }
            "Power" -> {
                InfoPanel("Battery", "Battery optimisation and charging limits depend on the device manufacturer's Android implementation.")
                ActionButton("Open battery settings") { onAction(Intent(Settings.ACTION_BATTERY_SAVER_SETTINGS)) }
            }
            "Connect" -> {
                InfoPanel("Connections", "Manage Wi-Fi, Bluetooth and mobile network settings through Android.")
                ActionButton("Open network settings") { onAction(Intent(Settings.ACTION_WIRELESS_SETTINGS)) }
            }
            "Storage" -> {
                InfoPanel("Storage", "View storage usage and manage files using Android's system tools.")
                ActionButton("Open storage settings") { onAction(Intent(Settings.ACTION_INTERNAL_STORAGE_SETTINGS)) }
            }
            "Interface" -> InfoPanel("Launcher foundation", "This app can be selected as the default Home app. More wallpaper, icon, widget and gesture controls will be added in later builds.")
            "Evolution" -> {
    InfoPanel(
        "PHOENIX FOUNDATION 1.1",
        """
        PROJECT: PHOENIX CHALLENGER 21 PRO MAX

        MANUFACTURER: ${android.os.Build.MANUFACTURER}
        DEVICE: ${android.os.Build.MODEL}
        ANDROID: ${android.os.Build.VERSION.RELEASE}
        SDK VERSION: ${android.os.Build.VERSION.SDK_INT}
        ARCHITECTURE: ${android.os.Build.SUPPORTED_ABIS.firstOrNull() ?: "Unknown"}

        STATUS: FOUNDATION ACTIVE

        DEVELOPMENT:
        Camera integration
        Device control centre
        PHOENIX AI
        Launcher development
        Gold visual identity
        """.trimIndent()
    )
            }
            else -> InfoPanel(module.title, "This department has a working navigation screen. Its full features are planned for later development.")
        }
    }
}

@Composable
private fun InfoPanel(title: String, body: String) {
    Column(Modifier.fillMaxWidth().background(Panel, RoundedCornerShape(18.dp)).padding(18.dp)) {
        Text(title, color = Gold, fontWeight = FontWeight.Bold, fontSize = 17.sp)
        Spacer(Modifier.height(8.dp))
        Text(body, color = Silver, fontSize = 14.sp, lineHeight = 21.sp)
    }
}

@Composable
private fun ActionButton(label: String, onClick: () -> Unit) {
    Button(onClick = onClick, modifier = Modifier.fillMaxWidth().padding(top = 12.dp),
        colors = ButtonDefaults.buttonColors(containerColor = Gold, contentColor = Ink)) {
        Text(label, fontWeight = FontWeight.Bold)
    }
}
