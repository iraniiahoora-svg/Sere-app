package com.sere.app

import android.graphics.Bitmap
import android.widget.Toast
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.ui.layout.ContentScale
import androidx.compose.material.icons.filled.AddAPhoto
import androidx.compose.material.icons.filled.Settings
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.filled.DarkMode
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Group
import androidx.compose.material.icons.filled.GroupAdd
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material.icons.filled.Palette
import androidx.compose.material.icons.filled.QrCode
import androidx.compose.material.icons.filled.WbSunny
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.google.zxing.BarcodeFormat
import com.google.zxing.EncodeHintType
import com.google.zxing.MultiFormatWriter

private fun toast(context: android.content.Context, msg: String) {
    Toast.makeText(context, msg, Toast.LENGTH_SHORT).show()
}

/* ------------------------------------------------------------------ */
/*  صفحه گفتگوها                                                       */
/* ------------------------------------------------------------------ */

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ChatsScreen(modifier: Modifier, dark: Boolean, onToggleTheme: () -> Unit) {
    val context = LocalContext.current
    var menuOpen by remember { mutableStateOf(false) }

    Box(modifier.fillMaxSize()) {
        Column(Modifier.fillMaxSize()) {
            TopAppBar(
                title = { Text("سِرِه", fontWeight = FontWeight.Bold) },
                // در حالت راست‌به‌چپ: عنوان سمت راست، سه‌نقطه سمت چپ
                actions = {
                    Box {
                        IconButton(onClick = { menuOpen = true }) {
                            Icon(Icons.Filled.MoreVert, contentDescription = "منو")
                        }
                        DropdownMenu(expanded = menuOpen, onDismissRequest = { menuOpen = false }) {
                            DropdownMenuItem(
                                text = { Text(if (dark) "حالت روز" else "حالت شب") },
                                leadingIcon = {
                                    Icon(if (dark) Icons.Filled.WbSunny else Icons.Filled.DarkMode, null)
                                },
                                onClick = { menuOpen = false; onToggleTheme() }
                            )
                            DropdownMenuItem(
                                text = { Text("گروه جدید") },
                                leadingIcon = { Icon(Icons.Filled.Group, null) },
                                onClick = { menuOpen = false; toast(context, "ساخت گروه در مرحله بعد اضافه می‌شود") }
                            )
                            DropdownMenuItem(
                                text = { Text("پیام‌های ذخیره‌شده") },
                                leadingIcon = { Icon(Icons.Filled.Bookmark, null) },
                                onClick = { menuOpen = false; toast(context, "پیام‌های ذخیره‌شده در مرحله بعد اضافه می‌شود") }
                            )
                        }
                    }
                },
                windowInsets = WindowInsets(0, 0, 0, 0),
                colors = TopAppBarDefaults.topAppBarColors(containerColor = MaterialTheme.colorScheme.background)
            )

            Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                Text(
                    "هنوز گفتگویی ندارید.\nبا دکمه پایین یک گفتگوی تازه شروع کنید.",
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    textAlign = TextAlign.Center
                )
            }
        }

        FloatingActionButton(
            onClick = { toast(context, "گفتگوی جدید در مرحله بعد اضافه می‌شود") },
            modifier = Modifier.align(Alignment.BottomEnd).padding(20.dp),
            containerColor = MaterialTheme.colorScheme.primary
        ) {
            Icon(Icons.Filled.Edit, contentDescription = "گفتگوی جدید")
        }
    }
}

/* ------------------------------------------------------------------ */
/*  صفحه مخاطبان                                                       */
/* ------------------------------------------------------------------ */

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ContactsScreen(modifier: Modifier) {
    val context = LocalContext.current
    Column(modifier.fillMaxSize()) {
        TopAppBar(
            title = { Text("مخاطبان", fontWeight = FontWeight.Bold) },
            windowInsets = WindowInsets(0, 0, 0, 0),
            colors = TopAppBarDefaults.topAppBarColors(containerColor = MaterialTheme.colorScheme.background)
        )
        Card(
            modifier = Modifier.fillMaxWidth().padding(horizontal = 12.dp, vertical = 8.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainer),
            shape = RoundedCornerShape(20.dp)
        ) {
            SimpleRow(Icons.Filled.GroupAdd, "گروه جدید", null, MaterialTheme.colorScheme.primary) {
                toast(context, "ساخت گروه در مرحله بعد اضافه می‌شود")
            }
        }
        Text(
            "مخاطبان شما که سِرِه دارند",
            color = MaterialTheme.colorScheme.primary,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(horizontal = 20.dp, vertical = 12.dp)
        )
        Box(Modifier.fillMaxSize(), contentAlignment = Alignment.TopCenter) {
            Text(
                "در مرحله بعد، مخاطبان گوشی شما بررسی می‌شوند و کسانی که این پیام‌رسان را دارند اینجا نشان داده می‌شوند.",
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                textAlign = TextAlign.Center,
                modifier = Modifier.padding(24.dp)
            )
        }
    }
}

/* ------------------------------------------------------------------ */
/*  صفحه تنظیمات                                                       */
/* ------------------------------------------------------------------ */

@Composable
fun SettingsScreen(modifier: Modifier, displayName: String, username: String, profileColor: Int, photo: Bitmap?) {
    val context = LocalContext.current
    val items = listOf(
        Triple("حساب", "نام شما و نام کاربری", Color(0xFF3390EC)),
        Triple("تنظیمات گفت‌وگو", "پس‌زمینه، حالت شب، انیمیشن‌ها", Color(0xFFF5A623)),
        Triple("حریم خصوصی و امنیت", "آخرین بازدید، کاربران مسدودشده", Color(0xFF34C759)),
        Triple("اعلان‌ها", "صداها، نشان‌ها", Color(0xFFE5484D)),
        Triple("داده و ذخیره‌سازی", "تنظیمات دانلود رسانه", Color(0xFF4F6BED)),
        Triple("ارتباط آفلاین", "وای‌فای مستقیم و بلوتوث", Color(0xFF8E5CF0)),
        Triple("زبان", "فارسی", Color(0xFFB45CF0))
    )

    LazyColumn(modifier.fillMaxSize()) {
        item {
            Column(
                Modifier.fillMaxWidth().padding(top = 32.dp, bottom = 16.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Avatar(displayName, Color(profileColor), 96.dp, photo)
                Spacer(Modifier.height(12.dp))
                Text(displayName, fontSize = 22.sp, fontWeight = FontWeight.Bold)
                Text(
                    if (username.isNotEmpty()) "@$username" else "نام کاربری تعیین نشده",
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
        item {
            Card(
                modifier = Modifier.fillMaxWidth().padding(12.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainer),
                shape = RoundedCornerShape(20.dp)
            ) {
                Column {
                    items.forEach { (title, sub, color) ->
                        SimpleRow(null, title, sub, color) {
                            toast(context, "«$title» در مرحله‌های بعد کامل می‌شود")
                        }
                    }
                }
            }
        }
        item {
            Text(
                "سِرِه نسخه ۰٫۱٫۰",
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                textAlign = TextAlign.Center,
                modifier = Modifier.fillMaxWidth().padding(16.dp)
            )
        }
    }
}

/* ------------------------------------------------------------------ */
/*  صفحه پروفایل                                                       */
/* ------------------------------------------------------------------ */

private val profileColors = listOf(
    0xFF3390EC, 0xFFE5484D, 0xFF34C759, 0xFFF5A623,
    0xFF8E5CF0, 0xFFEC4899, 0xFF14B8A6, 0xFF64748B
)

private val usernameRegex = Regex("^[A-Za-z][A-Za-z0-9_]{2,31}$")

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProfileScreen(
    modifier: Modifier,
    displayName: String,
    username: String,
    profileColor: Int,
    photo: Bitmap?,
    onColor: (Int) -> Unit,
    onUsername: (String) -> Unit,
    onName: (String) -> Unit,
    onPhoto: (android.net.Uri) -> Unit,
    onOpenSettings: () -> Unit
) {
    var menuOpen by remember { mutableStateOf(false) }
    var showColors by remember { mutableStateOf(false) }
    var showUsername by remember { mutableStateOf(false) }
    var showQr by remember { mutableStateOf(false) }
    var showEditName by remember { mutableStateOf(false) }

    val photoPicker = rememberLauncherForActivityResult(ActivityResultContracts.GetContent()) { uri ->
        if (uri != null) onPhoto(uri)
    }

    Column(modifier.fillMaxSize()) {
        TopAppBar(
            title = {},
            // سه‌نقطه سمت راست بالا
            navigationIcon = {
                Box {
                    IconButton(onClick = { menuOpen = true }) {
                        Icon(Icons.Filled.MoreVert, contentDescription = "منو")
                    }
                    DropdownMenu(expanded = menuOpen, onDismissRequest = { menuOpen = false }) {
                        DropdownMenuItem(
                            text = { Text("تغییر رنگ پروفایل") },
                            leadingIcon = { Icon(Icons.Filled.Palette, null) },
                            onClick = { menuOpen = false; showColors = true }
                        )
                        DropdownMenuItem(
                            text = { Text("تعیین نام کاربری") },
                            leadingIcon = { Icon(Icons.Filled.Edit, null) },
                            onClick = { menuOpen = false; showUsername = true }
                        )
                    }
                }
            },
            // آیکن QR سمت چپ بالا؛ فقط بعد از تعیین نام کاربری نشان داده می‌شود
            actions = {
                if (username.isNotEmpty()) {
                    IconButton(onClick = { showQr = true }) {
                        Icon(Icons.Filled.QrCode, contentDescription = "QR کد")
                    }
                }
            },
            windowInsets = WindowInsets(0, 0, 0, 0),
            colors = TopAppBarDefaults.topAppBarColors(containerColor = MaterialTheme.colorScheme.background)
        )

        Column(
            Modifier.fillMaxWidth().padding(top = 16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Avatar(displayName, Color(profileColor), 130.dp, photo)
            Spacer(Modifier.height(16.dp))
            Text(displayName, fontSize = 26.sp, fontWeight = FontWeight.Bold)
            Text("آنلاین", color = MaterialTheme.colorScheme.onSurfaceVariant)
        }

        // سه دکمه وسط؛ در حالت راست‌به‌چپ از راست: تنظیمات، ویرایش اطلاعات، تنظیم عکس
        Row(
            Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 20.dp),
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            ActionTile(Modifier.weight(1f), Icons.Filled.Settings, "تنظیمات", onOpenSettings)
            ActionTile(Modifier.weight(1f), Icons.Filled.Edit, "ویرایش اطلاعات") { showEditName = true }
            ActionTile(Modifier.weight(1f), Icons.Filled.AddAPhoto, "تنظیم عکس") { photoPicker.launch("image/*") }
        }

        Card(
            modifier = Modifier.fillMaxWidth().padding(16.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainer),
            shape = RoundedCornerShape(20.dp)
        ) {
            Column(Modifier.padding(16.dp)) {
                Text(
                    if (username.isNotEmpty()) username else "تعیین نشده",
                    fontSize = 18.sp
                )
                Text("نام کاربری", color = MaterialTheme.colorScheme.onSurfaceVariant)
            }
        }
    }

    if (showEditName) {
        var nameText by remember { mutableStateOf(displayName) }
        AlertDialog(
            onDismissRequest = { showEditName = false },
            title = { Text("ویرایش اطلاعات") },
            text = {
                OutlinedTextField(
                    value = nameText,
                    onValueChange = { nameText = it },
                    singleLine = true,
                    label = { Text("نام شما") }
                )
            },
            confirmButton = {
                TextButton(
                    enabled = nameText.isNotBlank(),
                    onClick = { onName(nameText.trim()); showEditName = false }
                ) { Text("ذخیره") }
            },
            dismissButton = { TextButton(onClick = { showEditName = false }) { Text("لغو") } }
        )
    }

    if (showColors) {
        AlertDialog(
            onDismissRequest = { showColors = false },
            title = { Text("رنگ پروفایل") },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    profileColors.chunked(4).forEach { rowColors ->
                        Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                            rowColors.forEach { c ->
                                val selected = c.toInt() == profileColor
                                Box(
                                    Modifier
                                        .size(48.dp)
                                        .clip(CircleShape)
                                        .background(Color(c))
                                        .clickable { onColor(c.toInt()); showColors = false },
                                    contentAlignment = Alignment.Center
                                ) {
                                    if (selected) Text("✓", color = Color.White, fontSize = 20.sp)
                                }
                            }
                        }
                    }
                }
            },
            confirmButton = { TextButton(onClick = { showColors = false }) { Text("بستن") } }
        )
    }

    if (showUsername) {
        var text by remember { mutableStateOf(username) }
        val valid = usernameRegex.matches(text)
        AlertDialog(
            onDismissRequest = { showUsername = false },
            title = { Text("تعیین نام کاربری") },
            text = {
                Column {
                    OutlinedTextField(
                        value = text,
                        onValueChange = { text = it.trim() },
                        singleLine = true,
                        label = { Text("نام کاربری (انگلیسی)") },
                        isError = text.isNotEmpty() && !valid
                    )
                    Text(
                        "حرف اول باید انگلیسی باشد؛ حرف انگلیسی، عدد و _ مجاز است (۳ تا ۳۲ نویسه).",
                        fontSize = 12.sp,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.padding(top = 8.dp)
                    )
                }
            },
            confirmButton = {
                TextButton(
                    enabled = valid,
                    onClick = { onUsername(text); showUsername = false }
                ) { Text("ذخیره") }
            },
            dismissButton = { TextButton(onClick = { showUsername = false }) { Text("لغو") } }
        )
    }

    if (showQr && username.isNotEmpty()) {
        val bitmap = remember(username) { makeQr("sere://user/$username") }
        AlertDialog(
            onDismissRequest = { showQr = false },
            title = { Text("QR کد من") },
            text = {
                Column(Modifier.fillMaxWidth(), horizontalAlignment = Alignment.CenterHorizontally) {
                    Image(
                        bitmap = bitmap.asImageBitmap(),
                        contentDescription = "QR کد",
                        modifier = Modifier.size(240.dp).clip(RoundedCornerShape(12.dp))
                    )
                    Spacer(Modifier.height(12.dp))
                    Text("@$username", fontSize = 18.sp, fontWeight = FontWeight.Bold)
                }
            },
            confirmButton = { TextButton(onClick = { showQr = false }) { Text("بستن") } }
        )
    }
}

/* ------------------------------------------------------------------ */
/*  اجزای مشترک                                                        */
/* ------------------------------------------------------------------ */

@Composable
fun Avatar(name: String, color: Color, size: androidx.compose.ui.unit.Dp, photo: Bitmap? = null) {
    Box(
        Modifier.size(size).clip(CircleShape).background(color),
        contentAlignment = Alignment.Center
    ) {
        if (photo != null) {
            Image(
                bitmap = photo.asImageBitmap(),
                contentDescription = "عکس پروفایل",
                contentScale = ContentScale.Crop,
                modifier = Modifier.fillMaxSize()
            )
        } else {
            Text(
                name.trim().firstOrNull()?.toString() ?: "؟",
                color = Color.White,
                fontSize = (size.value * 0.42f).sp,
                fontWeight = FontWeight.Bold
            )
        }
    }
}

@Composable
fun ActionTile(modifier: Modifier, icon: ImageVector, label: String, onClick: () -> Unit) {
    Column(
        modifier
            .clip(RoundedCornerShape(20.dp))
            .background(MaterialTheme.colorScheme.surfaceContainerHigh)
            .clickable(onClick = onClick)
            .padding(vertical = 18.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Icon(icon, contentDescription = label, tint = MaterialTheme.colorScheme.onSurface)
        Spacer(Modifier.height(8.dp))
        Text(label, fontSize = 13.sp)
    }
}

@Composable
fun SimpleRow(
    icon: ImageVector?,
    title: String,
    subtitle: String?,
    color: Color,
    onClick: () -> Unit
) {
    Row(
        Modifier.fillMaxWidth().clickable(onClick = onClick).padding(horizontal = 16.dp, vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            Modifier.size(40.dp).clip(RoundedCornerShape(12.dp)).background(color),
            contentAlignment = Alignment.Center
        ) {
            if (icon != null) Icon(icon, null, tint = Color.White)
            else Text(title.first().toString(), color = Color.White, fontWeight = FontWeight.Bold)
        }
        Column(Modifier.padding(start = 16.dp)) {
            Text(title, fontSize = 16.sp, fontWeight = FontWeight.Medium)
            if (subtitle != null) {
                Text(subtitle, fontSize = 13.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
            }
        }
    }
}

fun makeQr(text: String, size: Int = 720): Bitmap {
    val hints = mapOf<EncodeHintType, Any>(EncodeHintType.MARGIN to 1)
    val matrix = MultiFormatWriter().encode(text, BarcodeFormat.QR_CODE, size, size, hints)
    val bmp = Bitmap.createBitmap(size, size, Bitmap.Config.ARGB_8888)
    for (x in 0 until size) {
        for (y in 0 until size) {
            bmp.setPixel(x, y, if (matrix[x, y]) android.graphics.Color.BLACK else android.graphics.Color.WHITE)
        }
    }
    return bmp
}
