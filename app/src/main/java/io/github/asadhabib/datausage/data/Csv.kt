package io.github.asadhabib.datausage.data

/** Plain CSV of a range: one row per day, then one row per app. Values are bytes so spreadsheets can sum them. */
object Csv {
    fun fileName(r: Range) = "data-watch_${date(r.start)}_${date(r.end - 1)}.csv"

    fun build(days: List<DayUsage>, s: UsageSummary): String = buildString {
        line("Date", "Wi-Fi (bytes)", "Mobile (bytes)", "Total (bytes)")
        days.forEach { line(date(it.start), it.wifi, it.mobile, it.wifi + it.mobile) }
        append("\r\n")
        line("App", "Package", "Wi-Fi (bytes)", "Mobile (bytes)", "Total (bytes)", "Foreground (bytes)", "Background (bytes)")
        s.apps.forEach { line(it.label, it.packageName.orEmpty(), it.wifi.total, it.mobile.total, it.all.total, it.foreground.total, it.background.total) }
        if (s.roaming > 0) { append("\r\n"); line("Roaming (bytes)", s.roaming) }
    }

    private fun date(ms: Long) = Periods.day(ms).toString()

    private fun StringBuilder.line(vararg v: Any) {
        v.joinTo(this, ",") { cell(it.toString()) }
        append("\r\n")
    }

    // Text starting with = + - @ would run as a formula in spreadsheets, so it is prefixed with '.
    private fun cell(raw: String): String {
        val s = if (raw.firstOrNull()?.let { it in "=+-@\t" } == true) "'$raw" else raw
        return if (s.any { it == ',' || it == '"' || it == '\n' || it == '\r' }) "\"${s.replace("\"", "\"\"")}\"" else s
    }
}
