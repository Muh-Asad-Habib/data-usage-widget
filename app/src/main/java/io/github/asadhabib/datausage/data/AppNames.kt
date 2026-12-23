package io.github.asadhabib.datausage.data

import io.github.asadhabib.datausage.R
import android.app.usage.NetworkStats
import android.content.Context
import android.graphics.drawable.Drawable

object AppNames {
    private val cache = HashMap<Int, Pair<String, String?>>()
    private var cacheLocale: String? = null

    @Synchronized
    fun resolve(ctx: Context, uid: Int): Pair<String, String?> {
        val tag = ctx.resources.configuration.locales.toLanguageTags()
        if (tag != cacheLocale) { cache.clear(); cacheLocale = tag }
        return cache.getOrPut(uid) { load(ctx, uid) }
    }

    private fun load(ctx: Context, uid: Int): Pair<String, String?> {
        val pm = ctx.packageManager
        return when (uid) {
            NetworkStats.Bucket.UID_REMOVED -> L.s(R.string.removed_apps) to null
            NetworkStats.Bucket.UID_TETHERING -> L.s(R.string.hotspot_tethering) to null
            0 -> L.s(R.string.system_root) to null
            1000 -> L.s(R.string.android_system) to "android"
            else -> {
                val pkgs = pm.getPackagesForUid(uid).orEmpty()
                val main = pkgs.firstOrNull { p ->
                    try { pm.getLaunchIntentForPackage(p) != null } catch (_: Exception) { false }
                } ?: pkgs.firstOrNull()
                if (main == null) {
                    (system(uid) ?: pm.getNameForUid(uid) ?: "UID $uid") to null
                } else {
                    val label = try {
                        pm.getApplicationLabel(pm.getApplicationInfo(main, 0)).toString()
                    } catch (_: Exception) { main }
                    (if (pkgs.size > 1) "$label +" + "%d".format(pkgs.size - 1) else label) to main
                }
            }
        }
    }

    /** Android reserved UIDs (AOSP android_filesystem_config.h) that have no package. */
    private fun system(uid: Int): String? = when (uid) {
        1001 -> L.s(R.string.phone_service)
        1002 -> "Bluetooth"
        1010 -> L.s(R.string.wi_fi_service)
        1013 -> L.s(R.string.media_server)
        1016 -> "VPN"
        1019, 1031 -> L.s(R.string.drm_protected_media)
        1020 -> L.s(R.string.network_discovery_mdns)
        1021 -> "GPS"
        1029 -> L.s(R.string.mobile_network_clat)
        1051, 1052 -> L.s(R.string.dns_resolver)
        1061 -> L.s(R.string.system_updates_ota)
        1066 -> L.s(R.string.statistics_service)
        1073 -> L.s(R.string.network_stack)
        else -> if (uid in 1001..9999) L.s(R.string.system_service_uid, uid) else null
    }

    fun icon(ctx: Context, pkg: String?): Drawable? = try {
        if (pkg == null) null else ctx.packageManager.getApplicationIcon(pkg)
    } catch (_: Exception) { if (Demo.on(ctx)) Demo.icon(ctx, pkg) else null }
}
