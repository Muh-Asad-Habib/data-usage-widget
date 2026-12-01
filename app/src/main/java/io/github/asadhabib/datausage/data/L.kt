package io.github.asadhabib.datausage.data

import androidx.annotation.StringRes
import io.github.asadhabib.datausage.App

/** UI text from string resources, so it follows the phone language (values-xx). */
object L {
    fun s(@StringRes id: Int): String = App.instance.getString(id)
    fun s(@StringRes id: Int, vararg args: Any): String = App.instance.getString(id, *args)
}
