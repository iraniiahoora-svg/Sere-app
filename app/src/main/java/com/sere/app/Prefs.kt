package com.sere.app

import android.content.Context

/** ذخیره‌سازی ساده تنظیمات کاربر روی گوشی */
class Prefs(context: Context) {
    private val sp = context.getSharedPreferences("sere_prefs", Context.MODE_PRIVATE)

    var dark: Boolean
        get() = sp.getBoolean("dark", true)
        set(v) = sp.edit().putBoolean("dark", v).apply()

    var username: String
        get() = sp.getString("username", "") ?: ""
        set(v) = sp.edit().putString("username", v).apply()

    var displayName: String
        get() = sp.getString("display_name", "کاربر سِرِه") ?: "کاربر سِرِه"
        set(v) = sp.edit().putString("display_name", v).apply()

    var profileColor: Int
        get() = sp.getInt("profile_color", 0xFF3390EC.toInt())
        set(v) = sp.edit().putInt("profile_color", v).apply()
}
