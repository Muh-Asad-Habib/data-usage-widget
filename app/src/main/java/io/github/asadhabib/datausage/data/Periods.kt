package io.github.asadhabib.datausage.data

import android.text.format.DateFormat
import io.github.asadhabib.datausage.R
import java.time.LocalDate
import java.time.ZoneId
import java.time.format.DateTimeFormatter
import java.util.Locale

enum class Period(@androidx.annotation.StringRes private val res: Int) {
    TODAY(R.string.today),
    YESTERDAY(R.string.yesterday),
    LAST_7(R.string.last_7_days),
    THIS_MONTH(R.string.this_month),
    LAST_MONTH(R.string.last_month),
    CUSTOM(R.string.period_custom);
    val label get() = L.s(res)
}

data class Range(val start: Long, val end: Long)

object Periods {
    val zone: ZoneId get() = ZoneId.systemDefault()
    val locale: Locale get() = Locale.getDefault()

    fun startOf(d: LocalDate) = d.atStartOfDay(zone).toInstant().toEpochMilli()

    fun range(p: Period, customStart: Long = 0, customEnd: Long = 0, now: Long = System.currentTimeMillis()): Range {
        val today = LocalDate.now(zone)
        return when (p) {
            Period.TODAY -> Range(startOf(today), now)
            Period.YESTERDAY -> Range(startOf(today.minusDays(1)), startOf(today))
            Period.LAST_7 -> Range(startOf(today.minusDays(6)), now)
            Period.THIS_MONTH -> Range(startOf(today.withDayOfMonth(1)), now)
            Period.LAST_MONTH -> {
                val first = today.withDayOfMonth(1)
                Range(startOf(first.minusMonths(1)), startOf(first))
            }
            Period.CUSTOM -> {
                if (customStart <= 0 || customEnd <= 0) Range(startOf(today), now)
                else Range(customStart, minOf(customEnd, now))
            }
        }
    }

    /** Locale-correct pattern for the given skeleton (e.g. "dMMM" → "MMM d" in en, "M月d日" in zh). */
    fun fmt(skeleton: String): DateTimeFormatter =
        DateTimeFormatter.ofPattern(DateFormat.getBestDateTimePattern(locale, skeleton), locale)

    private val dm get() = fmt("dMMM")
    private val my get() = fmt("MMMMyyyy")

    fun describe(p: Period, r: Range): String {
        val s = java.time.Instant.ofEpochMilli(r.start).atZone(zone).toLocalDate()
        val e = java.time.Instant.ofEpochMilli(r.end - 1).atZone(zone).toLocalDate()
        return when (p) {
            Period.TODAY, Period.YESTERDAY -> "${p.label}, ${dm.format(s)}"
            Period.LAST_MONTH, Period.THIS_MONTH -> my.format(s).replaceFirstChar { it.uppercase() }
            else -> if (s == e) dm.format(s) else "${dm.format(s)} – ${dm.format(e)}"
        }
    }
}
