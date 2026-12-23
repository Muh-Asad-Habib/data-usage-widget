package io.github.asadhabib.datausage.ui

import android.appwidget.AppWidgetManager
import android.Manifest
import android.os.Build
import android.provider.Settings
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.animation.animateContentSize
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.border
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.runtime.derivedStateOf
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.Dp
import io.github.asadhabib.datausage.data.WifiLog
import kotlin.math.roundToInt
import android.content.ComponentName
import android.content.Intent
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyListScope
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.DatePickerDialog
import androidx.compose.material3.DateRangePicker
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.rememberDateRangePickerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import io.github.asadhabib.datausage.R
import io.github.asadhabib.datausage.data.AppUsage
import io.github.asadhabib.datausage.data.DayUsage
import io.github.asadhabib.datausage.data.Fmt
import io.github.asadhabib.datausage.data.L
import io.github.asadhabib.datausage.data.Net
import io.github.asadhabib.datausage.data.Period
import io.github.asadhabib.datausage.data.Periods
import io.github.asadhabib.datausage.data.Range
import io.github.asadhabib.datausage.data.UsageAccess
import io.github.asadhabib.datausage.data.UsageSummary
import io.github.asadhabib.datausage.widget.UsageWidgetProvider
import io.github.asadhabib.datausage.widget.Widget2x1
import io.github.asadhabib.datausage.widget.Widget2x2
import io.github.asadhabib.datausage.widget.Widget4x1
import io.github.asadhabib.datausage.widget.WidgetConfigActivity
import io.github.asadhabib.datausage.widget.WidgetUpdater
import java.time.Instant
import java.time.LocalDate
import java.time.ZoneOffset
import java.time.format.DateTimeFormatter
import java.time.temporal.WeekFields

internal val dayFmt: DateTimeFormatter get() = DateTimeFormatter.ofPattern("EEE", Periods.locale)
internal val dmFmt: DateTimeFormatter get() = Periods.fmt("dMMM")

@Composable
internal fun Page(
    title: String,
    onBack: (() -> Unit)? = null,
    subtitle: String? = null,
    actions: @Composable RowScope.() -> Unit = {},
    content: LazyListScope.() -> Unit,
) {
    val list = rememberLazyListState()
    val collapsed by remember { derivedStateOf { list.firstVisibleItemIndex > 0 || list.firstVisibleItemScrollOffset > 120 } }
    Column(Modifier.fillMaxSize().statusBarsPadding()) {
        // One UI style: fixed toolbar; the small title fades in once the large title scrolls away.
        Row(Modifier.fillMaxWidth().height(56.dp).padding(horizontal = 8.dp), verticalAlignment = Alignment.CenterVertically) {
            if (onBack != null) RoundButton(R.drawable.ic_back, L.s(R.string.back), onBack) else Spacer(Modifier.width(12.dp))
            Text(
                title, Modifier.weight(1f).padding(horizontal = 4.dp).alpha(if (collapsed) 1f else 0f),
                fontSize = 20.sp, fontWeight = FontWeight.SemiBold, maxLines = 1, overflow = TextOverflow.Ellipsis,
            )
            Row(content = actions)
        }
        LazyColumn(
            Modifier.fillMaxSize(),
            state = list,
            contentPadding = PaddingValues(start = 16.dp, end = 16.dp, bottom = 32.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            item {
                Column(
                    Modifier.fillMaxWidth().heightIn(min = if (onBack == null) 170.dp else 130.dp).padding(horizontal = 12.dp, vertical = 12.dp),
                    verticalArrangement = Arrangement.Center,
                    horizontalAlignment = Alignment.CenterHorizontally,
                ) {
                    Text(title, fontSize = 32.sp, lineHeight = 38.sp, fontWeight = FontWeight.Normal, maxLines = 2, overflow = TextOverflow.Ellipsis, textAlign = TextAlign.Center)
                    if (subtitle != null) Text(subtitle, Modifier.padding(top = 6.dp), fontSize = 14.sp, color = MaterialTheme.colorScheme.onSurfaceVariant, maxLines = 1)
                }
            }
            content()
            item { Spacer(Modifier.navigationBarsPadding()) }
        }
    }
}

@Composable
internal fun RoundButton(icon: Int, desc: String, onClick: () -> Unit, spin: Boolean = false) {
    val angle = if (spin) {
        val t = rememberInfiniteTransition(label = "spin")
        t.animateFloat(0f, 360f, infiniteRepeatable(tween(800, easing = LinearEasing)), label = "a").value
    } else 0f
    Box(
        Modifier.size(48.dp).clip(CircleShape)
            .semantics { contentDescription = desc }
            .clickable(onClick = onClick),
        contentAlignment = Alignment.Center,
    ) { Box(Modifier.rotate(angle)) { Ico(icon, size = 24.dp) } }
}

internal val timeFmt: DateTimeFormatter get() = DateTimeFormatter.ofPattern("HH:mm", Periods.locale)

internal fun weekLabel(s: LocalDate) = "${dmFmt.format(s)} – ${dmFmt.format(s.plusDays(6))}"

internal fun day(ms: Long) = Instant.ofEpochMilli(ms).atZone(Periods.zone).toLocalDate()

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(vm: MainViewModel) {
    var showAll by remember { mutableStateOf(false) }
    val sub = when {
        vm.loading -> L.s(R.string.updating)
        vm.updatedAt > 0 -> L.s(R.string.updated_at, Instant.ofEpochMilli(vm.updatedAt).atZone(Periods.zone).format(timeFmt))
        else -> null
    }
    Page("Data Watch", subtitle = sub, actions = {
        RoundButton(R.drawable.ic_refresh, L.s(R.string.refresh), { if (!vm.loading) vm.refresh() }, spin = vm.loading)
        RoundButton(R.drawable.ic_chart, L.s(R.string.report), { vm.open(Screen.Report) })
        RoundButton(R.drawable.ic_widgets, L.s(R.string.widgets), { vm.open(Screen.Widgets) })
    }) {
        if (!vm.granted) {
            item { PermissionCard() }
            return@Page
        }
        if (vm.dataSaver) item { DataSaverHint() }
        item { HeroCard(L.s(R.string.today), vm.summary, vm.net, vm.loading) { vm.openDashboard() } }
        item { Tiles(vm.summary, vm.net) }
        if (vm.net != Net.MOBILE) item { SsidCard(vm) }
        item { NetSelector(vm.net) { vm.net = it } }
        appList(vm.summary, vm.net, showAll, { showAll = !showAll }) { vm.open(Screen.Detail(it, L.s(R.string.today))) }
        item { BackgroundWatch(vm.summary) { vm.open(Screen.Detail(it, L.s(R.string.today))) } }
    }

}

/** Shown while the system Data Saver is on; opens its settings page. */
@Composable
private fun DataSaverHint() {
    val ctx = LocalContext.current
    Hint(L.s(R.string.data_saver_on)) {
        val pages = listOf("android.settings.DATA_SAVER_SETTINGS", Settings.ACTION_DATA_USAGE_SETTINGS, Settings.ACTION_WIRELESS_SETTINGS)
        pages.firstOrNull { a ->
            try { ctx.startActivity(android.content.Intent(a)); true } catch (_: android.content.ActivityNotFoundException) { false }
        }
    }
}

@Composable
internal fun PermissionCard() {
    val ctx = LocalContext.current
    SCard {
        Ico(R.drawable.ic_shield, MaterialTheme.colorScheme.primary, 36.dp)
        Spacer(Modifier.height(12.dp))
        Text(L.s(R.string.allow_usage_access), fontSize = 20.sp, lineHeight = 26.sp, fontWeight = FontWeight.Bold)
        Spacer(Modifier.height(6.dp))
        Text(
            L.s(R.string.per_app_wi_fi_mobile),
            color = MaterialTheme.colorScheme.onSurfaceVariant, lineHeight = 22.sp,
        )
        Spacer(Modifier.height(16.dp))
        Button({ UsageAccess.open(ctx) }, Modifier.fillMaxWidth()) { Text(L.s(R.string.open_settings)) }
    }
}

@Composable
internal fun HeroCard(label: String, s: UsageSummary, net: Net, loading: Boolean, onClick: (() -> Unit)?) {
    val total = s.of(net).total
    val apps = s.appsBy(net)
    HeroSurface(if (onClick != null) Modifier.clickable(onClick = onClick) else Modifier) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Text(label, Modifier.weight(1f), color = MaterialTheme.colorScheme.onSurfaceVariant, fontSize = 15.sp)
            if (onClick != null) Ico(R.drawable.ic_chevron, MaterialTheme.colorScheme.onSurfaceVariant, 20.dp)
        }
        Spacer(Modifier.height(4.dp))
        Row(verticalAlignment = Alignment.CenterVertically) {
            Column(Modifier.weight(1f)) {
                Text(Fmt.bytes(total), fontSize = 38.sp, fontWeight = FontWeight.ExtraBold, lineHeight = 42.sp)
                Text(L.s(when (net) { Net.ALL -> R.string.total_usage; Net.WIFI -> R.string.total_wifi; Net.MOBILE -> R.string.total_mobile }), fontSize = 13.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
            }
            Spacer(Modifier.width(12.dp))
            Box(contentAlignment = Alignment.Center) {
                Donut(apps.take(3).map { it.of(net).total }, total, Modifier.size(104.dp), stroke = 14.dp)
                Text("%d\n".format(apps.size) + L.s(R.string.apps), fontSize = 12.sp, lineHeight = 14.sp, textAlign = TextAlign.Center,
                    color = MaterialTheme.colorScheme.onSurfaceVariant, fontWeight = FontWeight.SemiBold)
            }
        }
        Spacer(Modifier.height(14.dp))
        apps.take(3).forEachIndexed { i, a -> Legend(ChartColors[i], a.label, Fmt.bytes(a.of(net).total)) }
        val rest = total - apps.take(3).sumOf { it.of(net).total }
        if (apps.size > 3 && rest > 0) Legend(OtherColor, L.s(R.string.other), Fmt.bytes(rest))
        if (loading) LinearProgressIndicator(Modifier.fillMaxWidth().padding(top = 10.dp).clip(RoundedCornerShape(2.dp)))
    }
}

@Composable
internal fun Legend(c: Color, name: String, value: String) {
    Row(Modifier.padding(vertical = 4.dp), verticalAlignment = Alignment.CenterVertically) {
        Box(Modifier.size(10.dp).clip(CircleShape).background(c))
        Text(name, Modifier.weight(1f).padding(start = 10.dp, end = 8.dp), maxLines = 2, overflow = TextOverflow.Ellipsis, fontSize = 14.sp, lineHeight = 18.sp)
        Text(value, fontWeight = FontWeight.SemiBold, fontSize = 14.sp, maxLines = 1)
    }
}

@Composable
internal fun Tiles(s: UsageSummary, net: Net) {
    val t = s.of(net)
    val all = (s.wifi.total + s.mobile.total).coerceAtLeast(1)
    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Row(Modifier.height(IntrinsicSize.Min), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            Tile(R.drawable.ic_wifi, WifiColor, "Wi-Fi", Fmt.bytes(s.wifi.total), s.wifi.total.toFloat() / all)
            Tile(R.drawable.ic_cell, MobileColor, L.s(R.string.mobile_data), Fmt.bytes(s.mobile.total), s.mobile.total.toFloat() / all,
                if (s.roaming > 0) roamingNote(s.roaming) else null)
        }
        Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            Tile(R.drawable.ic_down, ChartColors[1], L.s(R.string.download), Fmt.bytes(t.rx), null)
            Tile(R.drawable.ic_up, ChartColors[3], L.s(R.string.upload), Fmt.bytes(t.tx), null)
        }
    }
}

@Composable
internal fun roamingNote(bytes: Long) = "${L.s(R.string.roaming)} · ${Fmt.bytes(bytes)}"

@Composable
internal fun RowScope.Tile(icon: Int, c: Color, label: String, value: String, share: Float? = null, note: String? = null) {
    val shape = RoundedCornerShape(22.dp)
    Column(
        Modifier.weight(1f).fillMaxHeight().clip(shape).background(MaterialTheme.colorScheme.surface)
            .border(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = .6f), shape).padding(16.dp),
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Box(Modifier.size(36.dp).clip(RoundedCornerShape(12.dp)).background(c.copy(alpha = .16f)), contentAlignment = Alignment.Center) {
                Ico(icon, c, 18.dp)
            }
            Spacer(Modifier.weight(1f))
            if (share != null) Text("%d%%".format((share * 100).roundToInt()), fontSize = 12.sp, fontWeight = FontWeight.Bold, color = c)
        }
        Spacer(Modifier.height(12.dp))
        Text(value, fontWeight = FontWeight.Bold, fontSize = 20.sp, lineHeight = 26.sp)
        Text(label, color = MaterialTheme.colorScheme.onSurfaceVariant, fontSize = 13.sp)
        if (note != null) Text(note, color = c, fontSize = 12.sp, fontWeight = FontWeight.Medium, maxLines = 1, overflow = TextOverflow.Ellipsis)
        if (share != null) { Spacer(Modifier.weight(1f).heightIn(min = 8.dp)); Bar(share, c, 4.dp) }
    }
}

@Composable
internal fun SsidCard(vm: MainViewModel, list: List<io.github.asadhabib.datausage.data.SsidUsage> = vm.ssids) {
    val ctx = LocalContext.current
    val launcher = rememberLauncherForActivityResult(ActivityResultContracts.RequestMultiplePermissions()) { vm.refresh() }
    val bgLauncher = rememberLauncherForActivityResult(ActivityResultContracts.RequestPermission()) { vm.refresh() }
    SCard {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Box(Modifier.size(36.dp).clip(RoundedCornerShape(12.dp)).background(WifiColor.copy(alpha = .16f)), contentAlignment = Alignment.Center) {
                Ico(R.drawable.ic_wifi, WifiColor, 18.dp)
            }
            Column(Modifier.weight(1f).padding(start = 12.dp)) {
                Text(L.s(R.string.wi_fi_by_network), fontWeight = FontWeight.Bold, fontSize = 16.sp)
                Text(L.s(R.string.by_wi_fi_name_ssid), fontSize = 12.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
            }
        }
        Spacer(Modifier.height(12.dp))
        val since = WifiLog.since(ctx)
        when {
            !vm.location -> {
                Text(
                    L.s(R.string.android_only_shares_wi_fi),
                    fontSize = 13.sp, color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
                Spacer(Modifier.height(12.dp))
                Button({
                    launcher.launch(arrayOf(Manifest.permission.ACCESS_FINE_LOCATION, Manifest.permission.ACCESS_COARSE_LOCATION))
                }, Modifier.fillMaxWidth().height(48.dp)) { Text(L.s(R.string.allow_location)) }
            }
            else -> {
                if (!vm.locationOn) Hint(L.s(R.string.location_is_off_so_new)) {
                    try { ctx.startActivity(Intent(Settings.ACTION_LOCATION_SOURCE_SETTINGS)) } catch (_: Exception) {}
                }
                if (Build.VERSION.SDK_INT >= 29 && !WifiLog.hasBackground(ctx)) Hint(L.s(R.string.allow_location_all_the_time)) {
                    bgLauncher.launch(Manifest.permission.ACCESS_BACKGROUND_LOCATION)
                }
                val max = list.maxOfOrNull { it.bytes }?.coerceAtLeast(1) ?: 1
                if (list.none { it.ssid != null }) Text(L.s(R.string.no_wi_fi_records_for), fontSize = 13.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
                if (list.any { it.ssid != null }) list.take(8).forEach { u ->
                    val named = !u.ssid.isNullOrEmpty()
                    Column(Modifier.padding(vertical = 6.dp)) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text(when (u.ssid) {
                                null -> L.s(R.string.not_recorded)
                                WifiLog.UNKNOWN -> L.s(R.string.unknown_wi_fi_app_was)
                                else -> u.ssid
                            }, Modifier.weight(1f), maxLines = 1, overflow = TextOverflow.Ellipsis,
                                fontWeight = if (named) FontWeight.Medium else FontWeight.Normal,
                                color = if (named) MaterialTheme.colorScheme.onSurface else MaterialTheme.colorScheme.onSurfaceVariant)
                            Text(Fmt.bytes(u.bytes), fontWeight = FontWeight.SemiBold, fontSize = 14.sp)
                        }
                        Spacer(Modifier.height(6.dp))
                        Bar(u.bytes.toFloat() / max, if (named) WifiColor else OtherColor, 4.dp)
                    }
                }
                since?.let {
                    Spacer(Modifier.height(4.dp))
                    Text(L.s(R.string.recorded_since, Instant.ofEpochMilli(it).atZone(Periods.zone).format(Periods.fmt("dMMMyyyyHHmm"))),
                        fontSize = 12.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
                }
            }
        }
    }
}

@Composable
internal fun Hint(text: String, onClick: () -> Unit) {
    Row(
        Modifier.fillMaxWidth().padding(bottom = 10.dp).clip(RoundedCornerShape(14.dp))
            .background(ChartColors[3].copy(alpha = .12f)).clickable(onClick = onClick).padding(12.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Text(text, Modifier.weight(1f), fontSize = 13.sp)
        Ico(R.drawable.ic_chevron, ChartColors[3], 18.dp)
    }
}

@Composable
internal fun NetSelector(net: Net, onChange: (Net) -> Unit) {
    Row(
        Modifier.fillMaxWidth().height(IntrinsicSize.Min).clip(RoundedCornerShape(50)).background(MaterialTheme.colorScheme.surfaceVariant).padding(4.dp),
    ) {
        Net.entries.forEach { n ->
            val sel = n == net
            Box(
                Modifier.weight(1f).fillMaxHeight().heightIn(min = 40.dp).clip(RoundedCornerShape(50))
                    .background(if (sel) MaterialTheme.colorScheme.surface else Color.Transparent)
                    .clickable { onChange(n) }.padding(horizontal = 6.dp, vertical = 4.dp),
                contentAlignment = Alignment.Center,
            ) {
                Text(n.label, fontWeight = if (sel) FontWeight.Bold else FontWeight.Medium, fontSize = 14.sp, lineHeight = 17.sp,
                    maxLines = 2, textAlign = TextAlign.Center,
                    color = if (sel) MaterialTheme.colorScheme.onSurface else MaterialTheme.colorScheme.onSurfaceVariant)
            }
        }
    }
}

internal const val PREVIEW_APPS = 5

internal fun LazyListScope.appList(
    s: UsageSummary, net: Net, showAll: Boolean, onToggle: () -> Unit, onClick: (AppUsage) -> Unit,
) {
    val apps = s.appsBy(net)
    val max = apps.firstOrNull()?.of(net)?.total ?: 1L
    item { SectionTitle(L.s(R.string.apps_2), "%d".format(apps.size)) }
    if (apps.isEmpty()) {
        item { SCard { Text(L.s(R.string.no_usage_for_this_period), color = MaterialTheme.colorScheme.onSurfaceVariant) } }
        return
    }
    val shown = if (showAll) apps else apps.take(PREVIEW_APPS)
    item {
        val cs = MaterialTheme.colorScheme
        Column(Modifier.fillMaxWidth().clip(RoundedCornerShape(26.dp)).background(cs.surface).animateContentSize()) {
            shown.forEachIndexed { i, a ->
                if (i > 0) Box(Modifier.padding(start = 72.dp).fillMaxWidth().height(1.dp).background(cs.outline))
                AppRow(a, net, max, onClick)
            }
            if (apps.size > PREVIEW_APPS) {
                Box(Modifier.fillMaxWidth().height(1.dp).background(cs.outline))
                Text(
                    if (showAll) L.s(R.string.show_less) else L.s(R.string.see_all_count, apps.size),
                    Modifier.fillMaxWidth().clickable(onClick = onToggle).padding(vertical = 16.dp),
                    color = cs.primary, fontWeight = FontWeight.Medium, textAlign = TextAlign.Center,
                )
            }
        }
    }
}

@Composable
internal fun AppRow(a: AppUsage, net: Net, max: Long, onClick: (AppUsage) -> Unit) {
    val v = a.of(net)
    Row(
        Modifier.fillMaxWidth().clickable { onClick(a) }.padding(horizontal = 18.dp, vertical = 14.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        AppIcon(a.packageName)
        Column(Modifier.weight(1f).padding(horizontal = 12.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(a.label, Modifier.weight(1f), fontWeight = FontWeight.Medium, maxLines = 1, overflow = TextOverflow.Ellipsis)
                Text(Fmt.bytes(v.total), Modifier.padding(start = 8.dp), fontWeight = FontWeight.SemiBold, maxLines = 1)
            }
            Spacer(Modifier.height(6.dp))
            Bar(v.total.toFloat() / max)
            Spacer(Modifier.height(4.dp))
            Text(
                listOf("Wi-Fi " + Fmt.bytes(a.wifi.total), L.s(R.string.mobile) + " " + Fmt.bytes(a.mobile.total), "↑" + Fmt.bytes(v.tx))
                    .joinToString(" · ") { Fmt.ltr(it.replace(' ', '\u00A0')) },
                fontSize = 12.sp, lineHeight = 16.sp, color = MaterialTheme.colorScheme.onSurfaceVariant, maxLines = 2,
            )
        }
    }
}

@Composable
internal fun Bar(f: Float, c: Color = Accent, h: Dp = 6.dp) {
    Box(Modifier.fillMaxWidth().height(h).clip(RoundedCornerShape(50)).background(MaterialTheme.colorScheme.surfaceVariant)) {
        Box(Modifier.fillMaxWidth(f.coerceIn(0.02f, 1f)).height(h).clip(RoundedCornerShape(50)).background(c))
    }
}

@Composable
internal fun BackgroundWatch(s: UsageSummary, onClick: (AppUsage) -> Unit) {
    val list = s.apps.filter { it.background.tx > 0 }.sortedByDescending { it.background.tx }.take(5)
    SCard {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Ico(R.drawable.ic_shield, ChartColors[3])
            Text(L.s(R.string.background_uploads), Modifier.padding(start = 10.dp), fontWeight = FontWeight.Bold, fontSize = 17.sp)
        }
        Spacer(Modifier.height(6.dp))
        Text(
            L.s(R.string.apps_that_send_data_while),
            fontSize = 13.sp, color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
        Spacer(Modifier.height(8.dp))
        if (list.isEmpty()) Text(L.s(R.string.none), color = MaterialTheme.colorScheme.onSurfaceVariant)
        list.forEach { a ->
            val sus = a.background.tx > a.background.rx && a.background.tx > 20_000_000
            Row(
                Modifier.fillMaxWidth().clip(RoundedCornerShape(12.dp)).clickable { onClick(a) }.padding(vertical = 8.dp),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                AppIcon(a.packageName, 30.dp)
                Text(a.label, Modifier.weight(1f).padding(horizontal = 10.dp), maxLines = 1, overflow = TextOverflow.Ellipsis)
                if (sus) Text(L.s(R.string.check), Modifier.padding(end = 4.dp), color = Color(0xFFE5484D), fontSize = 12.sp, fontWeight = FontWeight.Bold)
                Text("↑ ${Fmt.bytes(a.background.tx)}", fontWeight = FontWeight.SemiBold)
            }
        }
    }
}

@Composable
fun DetailScreen(vm: MainViewModel, a: AppUsage, label: String) {
    val ctx = LocalContext.current
    Page(a.label, onBack = { vm.back() }) {
        item {
            SCard {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    AppIcon(a.packageName, 52.dp)
                    Column(Modifier.padding(start = 14.dp)) {
                        Text(label, color = MaterialTheme.colorScheme.onSurfaceVariant, fontSize = 14.sp)
                        Text(Fmt.bytes(a.all.total), fontSize = 30.sp, lineHeight = 36.sp, fontWeight = FontWeight.Bold)
                    }
                }
                a.packageName?.let { Text(it, fontSize = 12.sp, color = MaterialTheme.colorScheme.onSurfaceVariant, modifier = Modifier.padding(top = 8.dp)) }
            }
        }
        item {
            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    Tile(R.drawable.ic_wifi, WifiColor, "Wi-Fi", Fmt.bytes(a.wifi.total))
                    Tile(R.drawable.ic_cell, MobileColor, L.s(R.string.mobile_data), Fmt.bytes(a.mobile.total))
                }
                Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    Tile(R.drawable.ic_up, ChartColors[3], L.s(R.string.upload), Fmt.bytes(a.all.tx))
                    Tile(R.drawable.ic_down, ChartColors[2], L.s(R.string.download), Fmt.bytes(a.all.rx))
                }
            }
        }
        item {
            SCard {
                Text(L.s(R.string.foreground_vs_background), fontWeight = FontWeight.Bold, fontSize = 17.sp)
                Spacer(Modifier.height(12.dp))
                val tot = a.all.total.coerceAtLeast(1)
                Legend(Accent, L.s(R.string.while_open), Fmt.bytes(a.foreground.total))
                Bar(a.foreground.total.toFloat() / tot)
                Spacer(Modifier.height(10.dp))
                Legend(ChartColors[3], L.s(R.string.background) + " (↑ ${Fmt.bytes(a.background.tx)})", Fmt.bytes(a.background.total))
                Bar(a.background.total.toFloat() / tot, ChartColors[3])
            }
        }
        item {
            SCard {
                Text(L.s(R.string.last_14_days), fontWeight = FontWeight.Bold, fontSize = 17.sp)
                Spacer(Modifier.height(12.dp))
                if (vm.detailDays.isEmpty()) LinearProgressIndicator(Modifier.fillMaxWidth())
                else DayBars(vm.detailDays, labelEvery = 2)
            }
        }
        a.packageName?.let { pkg ->
            item {
                FilledTonalButton({ UsageAccess.openAppSettings(ctx, pkg) }, Modifier.fillMaxWidth()) {
                    Text(L.s(R.string.open_app_info_restrict_data))
                }
            }
        }
    }
}

@Composable
internal fun DayBars(days: List<DayUsage>, labelEvery: Int = 1, fmt: DateTimeFormatter = dmFmt) {
    val max = (days.maxOfOrNull { it.total } ?: 0L).coerceAtLeast(1)
    val track = MaterialTheme.colorScheme.surfaceVariant
    Text(L.s(R.string.max_value, Fmt.bytes(max)), fontSize = 12.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
    Canvas(Modifier.fillMaxWidth().height(140.dp).padding(top = 6.dp).mirrorRtl()) {
        val slot = size.width / days.size
        val bw = slot * .55f
        days.forEachIndexed { i, d ->
            val x = i * slot + (slot - bw) / 2
            drawRoundRect(track, Offset(x, 0f), Size(bw, size.height), CornerRadius(bw / 2))
            val hw = size.height * d.wifi / max
            val hm = size.height * d.mobile / max
            if (hw + hm > 0) {
                drawRoundRect(MobileColor, Offset(x, size.height - hw - hm), Size(bw, hw + hm), CornerRadius(bw / 2))
                if (hw > 0) drawRoundRect(WifiColor, Offset(x, size.height - hw), Size(bw, hw), CornerRadius(bw / 2))
            }
        }
    }
    Row(Modifier.fillMaxWidth().padding(top = 4.dp)) {
        days.forEachIndexed { i, d ->
            Text(
                if (i % labelEvery == 0) fmt.format(day(d.start)) else "",
                Modifier.weight(1f), fontSize = 10.sp, maxLines = 1,
                color = MaterialTheme.colorScheme.onSurfaceVariant, textAlign = androidx.compose.ui.text.style.TextAlign.Center,
            )
        }
    }
    Row(Modifier.padding(top = 8.dp), verticalAlignment = Alignment.CenterVertically) {
        Box(Modifier.size(10.dp).clip(CircleShape).background(WifiColor))
        Text(" Wi-Fi   ", fontSize = 12.sp)
        Box(Modifier.size(10.dp).clip(CircleShape).background(MobileColor))
        Text(" " + L.s(R.string.mobile_data), fontSize = 12.sp)
    }
}

@Composable
fun ReportScreen(vm: MainViewModel) {
    Page(L.s(R.string.weekly_report), onBack = { vm.back() }) {
        item {
            Row(
                Modifier.fillMaxWidth().height(IntrinsicSize.Min).clip(RoundedCornerShape(50)).background(MaterialTheme.colorScheme.surfaceVariant).padding(4.dp),
            ) {
                (0..3).forEach { i ->
                    val w = vm.weekStart(i).get(WeekFields.ISO.weekOfWeekBasedYear())
                    val sel = i == vm.weekIndex
                    Box(
                        Modifier.weight(1f).clip(RoundedCornerShape(50))
                            .background(if (sel) MaterialTheme.colorScheme.surface else Color.Transparent)
                            .clickable { vm.loadWeek(i) }.padding(vertical = 10.dp),
                        contentAlignment = Alignment.Center,
                    ) { Text("W$w", fontWeight = if (sel) FontWeight.Bold else FontWeight.Normal) }
                }
            }
        }
        val w = vm.week
        if (w == null || vm.weekLoading) {
            item { LinearProgressIndicator(Modifier.fillMaxWidth()) }
            if (w == null) return@Page
        }
        val total = w.days.sumOf { it.total }
        val counted = w.days.count { it.start <= System.currentTimeMillis() }.coerceAtLeast(1)
        item {
            SCard {
                Text(weekLabel(w.start), color = MaterialTheme.colorScheme.onSurfaceVariant)
                Text(Fmt.bytes(total), fontSize = 32.sp, lineHeight = 38.sp, fontWeight = FontWeight.Bold)
                Text(L.s(R.string.average_per_day, Fmt.bytes(total / counted)), fontSize = 13.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
                Spacer(Modifier.height(14.dp))
                DayBars(w.days, fmt = dayFmt)
            }
        }
        item {
            SCard {
                Text(L.s(R.string.usage_by_hour), fontWeight = FontWeight.Bold, fontSize = 17.sp)
                Spacer(Modifier.height(12.dp))
                Heatmap(w.hourly, w.start)
            }
        }
        val top = w.summary.appsBy(Net.ALL).take(3)
        if (top.isNotEmpty()) {
            item { SectionTitle(L.s(R.string.top_apps)) }
            item {
                Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    top.forEachIndexed { i, a ->
                        Column(
                            Modifier.weight(1f).clip(RoundedCornerShape(22.dp)).background(MaterialTheme.colorScheme.surface)
                                .clickable { vm.open(Screen.Detail(a, weekLabel(w.start))) }.padding(14.dp),
                            horizontalAlignment = Alignment.CenterHorizontally,
                        ) {
                            AppIcon(a.packageName, 44.dp, ChartColors[i])
                            Spacer(Modifier.height(8.dp))
                            Text(a.label, fontSize = 13.sp, maxLines = 1, overflow = TextOverflow.Ellipsis)
                            Text(Fmt.bytes(a.all.total).replace(' ', '\u00A0'), fontWeight = FontWeight.Bold, fontSize = cappedSp(15f, 1.1f), maxLines = 1, softWrap = false)
                        }
                    }
                }
            }
        }
        item { BackgroundWatch(w.summary) { vm.open(Screen.Detail(it, weekLabel(w.start))) } }
        item {
            val end = minOf(Periods.startOf(w.start.plusDays(7)), System.currentTimeMillis())
            SCard { ExportRow(vm, Range(Periods.startOf(w.start), end), w.summary) }
        }
    }
}

/** Font size that follows the system font scale only up to [cap], for labels in fixed-width slots. */
@Composable
internal fun cappedSp(base: Float, cap: Float = 1.3f): androidx.compose.ui.unit.TextUnit {
    val fs = androidx.compose.ui.platform.LocalDensity.current.fontScale
    return (base * minOf(fs, cap) / fs).sp
}

@Composable
internal fun Heatmap(m: Array<LongArray>, start: LocalDate) {
    val max = (m.maxOf { r -> r.maxOrNull() ?: 0L }).coerceAtLeast(1)
    val track = MaterialTheme.colorScheme.surfaceVariant
    Row {
        Column(Modifier.width(34.dp)) {
            (0 until 7).forEach {
                Box(Modifier.height(20.dp), contentAlignment = Alignment.CenterStart) {
                    Text(dayFmt.format(start.plusDays(it.toLong())), fontSize = cappedSp(11f, 1.2f), lineHeight = cappedSp(14f, 1.2f), maxLines = 1, softWrap = false, color = MaterialTheme.colorScheme.onSurfaceVariant)
                }
            }
        }
        Canvas(Modifier.weight(1f).height(140.dp).mirrorRtl()) {
            val cw = size.width / 24
            val ch = size.height / 7
            for (d in 0 until 7) for (h in 0 until 24) {
                val v = m[d][h]
                val c = if (v <= 0) track else Accent.copy(alpha = (0.15f + 0.85f * v / max).coerceAtMost(1f))
                drawRoundRect(c, Offset(h * cw + 1.5f, d * ch + 1.5f), Size(cw - 3f, ch - 3f), CornerRadius(4f))
            }
        }
    }
    Row(Modifier.fillMaxWidth().padding(start = 34.dp, top = 4.dp)) {
        listOf("00", "06", "12", "18").forEach {
            Text(it, Modifier.weight(1f), fontSize = cappedSp(11f, 1.3f), maxLines = 1, color = MaterialTheme.colorScheme.onSurfaceVariant)
        }
    }
}

@Composable
fun WidgetsScreen(vm: MainViewModel) {
    val ctx = LocalContext.current
    val mgr = remember { AppWidgetManager.getInstance(ctx) }
    val ids = remember(vm.stack.size) { WidgetUpdater.ids(ctx).toList() }
    Page(L.s(R.string.widgets), onBack = { vm.back() }) {
        item {
            SCard {
                Ico(R.drawable.ic_widgets, MaterialTheme.colorScheme.primary, 32.dp)
                Spacer(Modifier.height(10.dp))
                Text(L.s(R.string.data_usage_widgets), fontWeight = FontWeight.Bold, fontSize = 18.sp, lineHeight = 24.sp)
                Text(
                    L.s(R.string.set_the_period_network_content),
                    color = MaterialTheme.colorScheme.onSurfaceVariant, fontSize = 14.sp, lineHeight = 20.sp,
                )
                Spacer(Modifier.height(14.dp))
                Text(L.s(R.string.choose_a_size), fontWeight = FontWeight.SemiBold, fontSize = 14.sp)
                Spacer(Modifier.height(6.dp))
                val sizes = listOf(
                    Triple("2x1", L.s(R.string.mini_total_wi_fi_mobile), Widget2x1::class.java),
                    Triple("2x2", L.s(R.string.square_ratio_bar), Widget2x2::class.java),
                    Triple("4x1", L.s(R.string.row_total_wi_fi_mobile), Widget4x1::class.java),
                    Triple("4x2", L.s(R.string.full_app_list_donut), UsageWidgetProvider::class.java),
                )
                sizes.forEach { (size, desc, cls) ->
                    Row(
                        Modifier.fillMaxWidth().padding(vertical = 3.dp).clip(RoundedCornerShape(14.dp))
                            .background(MaterialTheme.colorScheme.surfaceVariant)
                            .clickable {
                                if (mgr.isRequestPinAppWidgetSupported)
                                    mgr.requestPinAppWidget(ComponentName(ctx, cls), null, null)
                            }.padding(horizontal = 14.dp, vertical = 12.dp),
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        Text(size, fontWeight = FontWeight.Bold, fontSize = 15.sp, maxLines = 1, softWrap = false, modifier = Modifier.widthIn(min = 44.dp).padding(end = 10.dp))
                        Text(desc, Modifier.weight(1f), fontSize = 13.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        Text("+", fontWeight = FontWeight.Bold, fontSize = 18.sp, color = MaterialTheme.colorScheme.primary)
                    }
                }
                Row(
                    Modifier.fillMaxWidth().padding(top = 9.dp).clip(RoundedCornerShape(14.dp))
                        .background(MaterialTheme.colorScheme.surfaceVariant)
                        .clickable { addQuickTile(ctx) }.padding(horizontal = 14.dp, vertical = 12.dp),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Box(Modifier.widthIn(min = 44.dp).padding(end = 10.dp)) {
                        Ico(R.drawable.ic_tile, MaterialTheme.colorScheme.onSurface, 20.dp)
                    }
                    Text(L.s(R.string.add_quick_tile), Modifier.weight(1f), fontSize = 13.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    Text("+", fontWeight = FontWeight.Bold, fontSize = 18.sp, color = MaterialTheme.colorScheme.primary)
                }
            }
        }
        if (ids.isNotEmpty()) item { SectionTitle(L.s(R.string.active_widgets)) }
        items(ids) { id ->
            Row(
                Modifier.fillMaxWidth().clip(RoundedCornerShape(20.dp)).background(MaterialTheme.colorScheme.surface)
                    .clickable {
                        ctx.startActivity(
                            Intent(ctx, WidgetConfigActivity::class.java)
                                .putExtra(AppWidgetManager.EXTRA_APPWIDGET_ID, id)
                                .putExtra(WidgetConfigActivity.EXTRA_EDIT, true),
                        )
                    }.padding(18.dp),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Text("Widget #$id", Modifier.weight(1f), fontWeight = FontWeight.Medium)
                Text(L.s(R.string.edit), color = MaterialTheme.colorScheme.primary)
                Ico(R.drawable.ic_chevron, MaterialTheme.colorScheme.primary, 18.dp)
            }
        }
    }
}

private fun addQuickTile(ctx: android.content.Context) {
    if (Build.VERSION.SDK_INT >= 33) {
        val sbm = ctx.getSystemService(android.app.StatusBarManager::class.java)
        sbm.requestAddTileService(
            ComponentName(ctx, io.github.asadhabib.datausage.widget.UsageTile::class.java),
            ctx.getString(R.string.app_name),
            android.graphics.drawable.Icon.createWithResource(ctx, R.drawable.ic_tile),
            ctx.mainExecutor,
        ) { }
    } else android.widget.Toast.makeText(ctx, L.s(R.string.quick_tile_hint), android.widget.Toast.LENGTH_LONG).show()
}
