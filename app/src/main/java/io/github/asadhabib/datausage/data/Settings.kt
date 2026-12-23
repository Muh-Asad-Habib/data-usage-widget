package io.github.asadhabib.datausage.data

import android.content.Context
import io.github.asadhabib.datausage.App

object Settings {
    private val prefs get() = App.instance.getSharedPreferences("settings", Context.MODE_PRIVATE)

    /** Day of the month the mobile plan resets (1 = calendar month). */
    var cycleDay: Int
        get() = prefs.getInt("cycle_day", 1).coerceIn(1, 31)
        set(v) { prefs.edit().putInt("cycle_day", v.coerceIn(1, 31)).apply() }
}
