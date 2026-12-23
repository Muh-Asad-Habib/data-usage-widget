package io.github.asadhabib.datausage.widget

import android.annotation.SuppressLint
import android.app.PendingIntent
import android.content.Intent
import android.os.Build
import android.service.quicksettings.Tile
import android.service.quicksettings.TileService
import io.github.asadhabib.datausage.R
import io.github.asadhabib.datausage.data.Fmt
import io.github.asadhabib.datausage.data.Period
import io.github.asadhabib.datausage.data.Periods
import io.github.asadhabib.datausage.data.UsageAccess
import io.github.asadhabib.datausage.data.UsageRepository
import io.github.asadhabib.datausage.ui.MainActivity

/** Quick Settings tile showing today's total; tap opens the app. */
class UsageTile : TileService() {
    override fun onStartListening() {
        val t = qsTile ?: return
        Thread {
            val label = if (UsageAccess.granted(this))
                runCatching { Fmt.bytes(UsageRepository(this).total(Periods.range(Period.TODAY))) }
                    .getOrDefault(getString(R.string.today))
            else getString(R.string.grant_access)
            t.label = label
            t.state = Tile.STATE_ACTIVE
            if (Build.VERSION.SDK_INT >= 29) t.subtitle = getString(R.string.today)
            t.updateTile()
        }.start()
    }

    @SuppressLint("StartActivityAndCollapseDeprecated")
    override fun onClick() {
        val i = Intent(this, MainActivity::class.java).addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
        if (Build.VERSION.SDK_INT >= 34)
            startActivityAndCollapse(PendingIntent.getActivity(this, 0, i, PendingIntent.FLAG_IMMUTABLE))
        else @Suppress("DEPRECATION") startActivityAndCollapse(i)
    }
}
