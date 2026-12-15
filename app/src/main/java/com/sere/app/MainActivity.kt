package com.sere.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ChatBubbleOutline
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.PersonOutline
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.unit.LayoutDirection

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        val prefs = Prefs(applicationContext)
        setContent { SereApp(prefs) }
    }
}

private data class TabItem(val label: String, val icon: ImageVector)

@Composable
fun SereApp(prefs: Prefs) {
    var dark by remember { mutableStateOf(prefs.dark) }
    var username by remember { mutableStateOf(prefs.username) }
    var profileColor by remember { mutableIntStateOf(prefs.profileColor) }
    var displayName by remember { mutableStateOf(prefs.displayName) }
    val appContext = androidx.compose.ui.platform.LocalContext.current.applicationContext
    var photo by remember { mutableStateOf(loadPhoto(appContext)) }

    // ترتیب در حالت راست‌به‌چپ: اولین مورد سمت راست قرار می‌گیرد
    // (پروفایل، تنظیمات، مخاطبان، گفتگوها)
    val tabs = listOf(
        TabItem("پروفایل", Icons.Filled.Person),
        TabItem("تنظیمات", Icons.Filled.Settings),
        TabItem("مخاطبان", Icons.Filled.PersonOutline),
        TabItem("گفتگوها", Icons.Filled.ChatBubbleOutline)
    )
    var selected by remember { mutableIntStateOf(3) } // پیش‌فرض: گفتگوها

    CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Rtl) {
        SereTheme(dark = dark) {
            Scaffold(
                bottomBar = {
                    NavigationBar {
                        tabs.forEachIndexed { index, tab ->
                            NavigationBarItem(
                                selected = selected == index,
                                onClick = { selected = index },
                                icon = { Icon(tab.icon, contentDescription = tab.label) },
                                label = { Text(tab.label) }
                            )
                        }
                    }
                }
            ) { inner ->
                val mod = Modifier.padding(inner)
                when (selected) {
                    0 -> ProfileScreen(
                        modifier = mod,
                        displayName = displayName,
                        username = username,
                        profileColor = profileColor,
                        photo = photo,
                        onColor = { profileColor = it; prefs.profileColor = it },
                        onUsername = { username = it; prefs.username = it },
                        onName = { displayName = it; prefs.displayName = it },
                        onPhoto = { uri -> savePhoto(appContext, uri)?.let { photo = it } },
                        onOpenSettings = { selected = 1 }
                    )
                    1 -> SettingsScreen(modifier = mod, displayName = displayName, username = username, profileColor = profileColor, photo = photo)
                    2 -> ContactsScreen(modifier = mod)
                    else -> ChatsScreen(
                        modifier = mod,
                        dark = dark,
                        onToggleTheme = { dark = !dark; prefs.dark = dark }
                    )
                }
            }
        }
    }
}
