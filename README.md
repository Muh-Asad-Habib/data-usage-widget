<div align="center">

**English** · [Bahasa Indonesia](README.id.md)

<picture><source media="(prefers-color-scheme: dark)" srcset="docs/banner-dark.png"><img src="docs/banner-light.png" alt="Data Watch: Wi-Fi and mobile data usage per app and per network"></picture>

# Data Watch

**See where every megabyte goes.** Wi-Fi and mobile data usage per app and per Wi-Fi network, right on your home screen.

[![Release](https://img.shields.io/badge/Release-v1.4.0-2F6BFF?style=flat-square)](https://github.com/Muh-Asad-Habib/data-usage-widget/releases/latest)
[![Downloads](https://img.shields.io/github/downloads/Muh-Asad-Habib/data-usage-widget/total?style=flat-square&color=2F6BFF&label=Downloads&cacheSeconds=3600)](https://github.com/Muh-Asad-Habib/data-usage-widget/releases)
![Android 8.0+](https://img.shields.io/badge/Android-8.0%2B-34A853?style=flat-square&logo=android&logoColor=white)
![Kotlin](https://img.shields.io/badge/Kotlin-Compose-7F52FF?style=flat-square&logo=kotlin&logoColor=white)
![No internet](https://img.shields.io/badge/Permission-No%20internet-111827?style=flat-square)
[![License: MIT](https://img.shields.io/badge/License-MIT-6B7280?style=flat-square)](LICENSE)

<a href="https://github.com/Muh-Asad-Habib/data-usage-widget/releases/download/v1.4.0/DataWatch-v1.4.0.apk"><img src="https://img.shields.io/badge/Download%20APK-v1.4.0%20%C2%B7%202.0%20MB-3478F6?style=for-the-badge&logo=android&logoColor=white" alt="Download APK" height="44"></a>

<sub>Also on your computer: <a href="https://github.com/Muh-Asad-Habib/data-watch-desktop">Data Watch Desktop</a> for Windows, Linux and macOS.</sub>
</div>

---

## What's new

<details open>
<summary><b>v1.4.0</b></summary>

- **New:** billing cycle start day, so This month and Last month match your carrier's bill (set it at the bottom of either screen)
- **New:** roaming data shown under Mobile data when you have used any
- **New:** export any range to CSV from the bottom of the period and weekly report screens
- **New:** a hint on Home when Data Saver is on, with a shortcut to its setting
- **New:** Quick Settings tile with today's usage; add it from the Widgets screen

</details>

<details>
<summary><b>v1.3.0</b></summary>

- **New:** follows your phone's language, with 79 languages available, including Arabic, Persian, Hebrew, Urdu, Chinese, Japanese, Korean, Hindi and Thai
- **New:** full right-to-left layout for Arabic, Persian, Hebrew and Urdu, including charts and the widget bar
- **Improved:** dates, numbers and percentages use your language's format, including local digits
- **Fixed:** app names update right away when you change the language

</details>

<details>
<summary><b>v1.2.7</b></summary>

- **Fixed:** text overlapping or getting cut off when the system font size is set large
- **Fixed:** widget text clipped at large font sizes; the widget title now shrinks to fit so the time is not cut off
- **Fixed:** chip labels in widget settings no longer overflow
- **Fixed:** numbers and units shown in the wrong order in right-to-left languages such as Arabic
- The permission screen is now translated into every supported language

</details>

[Full changelog](https://github.com/Muh-Asad-Habib/data-usage-widget/releases)

## Why Data Watch?

Android already tracks data usage, but it is buried deep in Settings and there is no widget for it. Data Watch brings those numbers to the surface: how much you used today, which apps used it, on which Wi-Fi network, and which apps upload data while you are not using them.

<table>
<tr>
<td width="33%" valign="top">

### At a glance
Today's total, Wi-Fi vs. mobile data, download vs. upload and top apps on one clean screen.

</td>
<td width="33%" valign="top">

### Per app, per network
Every app with Wi-Fi, mobile and upload split, plus usage for each Wi-Fi name (SSID) you connected to.

</td>
<td width="33%" valign="top">

### Spot silent uploads
Apps that send data in the background are highlighted, a useful hint when checking for spyware.

</td>
</tr>
</table>

## Screenshots

<div align="center">

<picture><source media="(prefers-color-scheme: dark)" srcset="docs/framed/home-dark.png"><img src="docs/framed/home.png" width="200" alt="Home screen with today's usage"></picture> <picture><source media="(prefers-color-scheme: dark)" srcset="docs/framed/apps-dark.png"><img src="docs/framed/apps.png" width="200" alt="Per-app usage list"></picture> <picture><source media="(prefers-color-scheme: dark)" srcset="docs/framed/dashboard-dark.png"><img src="docs/framed/dashboard.png" width="200" alt="Dashboard with weekly charts"></picture> <picture><source media="(prefers-color-scheme: dark)" srcset="docs/framed/widget-settings-dark.png"><img src="docs/framed/widget-settings.png" width="200" alt="Widget settings with live preview"></picture>

<sub>Screenshots follow your GitHub theme: switch to dark mode to see the dark theme.</sub>

</div>

## Features

<table>
<tr>
<td width="55%" valign="top">

### Dashboard
- Tap the total on Home to open the **Dashboard**
- Swipe through weeks and tap any day
- Last 7 days, this month, last month or any custom date range
- Monthly totals can follow your billing cycle start day
- Export any range to CSV
- Weekly stacked charts for total, Wi-Fi and mobile data, with top apps per day

### Apps and networks
- Per-app usage with foreground and background split
- Filter by All, Wi-Fi or Mobile data
- Roaming data shown under Mobile data when you have used any
- Usage per Wi-Fi network (SSID), recorded on the device
- Background uploads list to catch apps that quietly send data
- A hint on Home when Data Saver is on, with a shortcut to its setting

</td>
<td width="45%" align="center">
<picture><source media="(prefers-color-scheme: dark)" srcset="docs/framed/dashboard-dark.png"><img src="docs/framed/dashboard.png" width="260" alt="Dashboard with weekly charts"></picture>
</td>
</tr>
<tr>
<td width="55%" valign="top">

### Widgets that feel native
- Sizes 2x1, 2x2, 4x1 and 4x2
- One UI style settings screen with a live preview
- Pick period, network and what to show
- Background presets, custom color, gradient or your own image
- Transparency, frosted blur and corner radius
- Quick Settings tile with today's usage

### Light, fast and private
- About 2 MB, no background services eating RAM
- **No internet permission**: nothing ever leaves your phone
- Excluded from cloud backup and device transfer; Wi-Fi history is kept for 90 days, then removed automatically
- Light and dark theme
- 79 languages with full right-to-left support, follows the system language

</td>
<td width="45%" align="center">
<picture><source media="(prefers-color-scheme: dark)" srcset="docs/framed/widget-settings-dark.png"><img src="docs/framed/widget-settings.png" width="260" alt="Widget settings with live preview"></picture>
</td>
</tr>
</table>

## Install

1. [Download the APK](https://github.com/Muh-Asad-Habib/data-usage-widget/releases/download/v1.4.0/DataWatch-v1.4.0.apk) and open it (allow "Install unknown apps").
2. Open **Data Watch** and grant **Usage access**.
3. Optional: allow **Location** to show Wi-Fi names (Android needs it to read the SSID). Choose **All the time** so names are also recorded while the app is closed.
4. Long-press your home screen, tap **Widgets** and add **Data Watch**.

**Requirements:** Android 8.0 or newer (minSdk 26).

### Permissions

| Permission | Why | Required |
|---|---|---|
| Usage access | Read Android's data usage statistics | Yes |
| Query all packages | Show app names and icons in the usage list | Yes |
| Location (+ All the time) | Read the Wi-Fi name (SSID); no GPS tracking | No |
| Network and Wi-Fi state | Know whether you are on Wi-Fi or mobile data | Yes |
| Run at startup | Resume the Wi-Fi check after a reboot | Yes |

There is **no internet permission**, so the app cannot send anything off your phone.

## FAQ

<details>
<summary><b>Can this tell me if I am being spied on?</b></summary>

It cannot prove it, but it gives you strong hints. Spyware has to send what it collects somewhere, so look at the **Background uploads** section: an app you rarely open that uploads a lot in the background is worth checking or uninstalling.
</details>

<details>
<summary><b>Where does the data come from?</b></summary>

From Android's own network statistics (the same source as Settings > Connections > Data usage). Data Watch only reads and displays it.
</details>

<details>
<summary><b>Why does it need Location?</b></summary>

Android only reveals the Wi-Fi name (SSID) to apps with Location permission. It is optional; everything else works without it. Android hides the Wi-Fi name from closed apps unless Location is set to "All the time", so allow that for complete records (the app checks Wi-Fi every 15 minutes). Wi-Fi names stay on the device and are removed automatically after 90 days. If you turn Location off, Wi-Fi names are hidden (history is kept and shown again when you allow it).
</details>

<details>
<summary><b>Is my data backed up or shared?</b></summary>

No. Data Watch has no internet permission, and its data (Wi-Fi history, widget settings, images) is excluded from Google cloud backup and device-to-device transfer. Uninstalling the app removes everything.
</details>

<details>
<summary><b>Does it drain the battery?</b></summary>

No. There is no always-running service. Widgets refresh on a schedule and when you tap refresh. With Location allowed, the app checks the Wi-Fi name every 15 minutes: it takes a few milliseconds, uses no GPS or internet, and Android batches or delays it when the phone is idle or in battery saver.
</details>

## Build from source

Requires JDK 17 and the Android SDK (compileSdk 36). On Windows, use `gradlew.bat`.

```bash
git clone https://github.com/Muh-Asad-Habib/data-usage-widget.git
cd data-usage-widget
./gradlew assembleRelease
```

Release builds are signed only when `keystore.properties` exists; otherwise the APK is left unsigned. Dependencies and the Gradle distribution are checksum-verified (`gradle/verification-metadata.xml`). After changing dependencies, run `./gradlew --write-verification-metadata sha256 assembleDebug assembleRelease`.

Built with Kotlin, Jetpack Compose and RemoteViews.

## License

[MIT](LICENSE)
