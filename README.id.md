<div align="center">

[English](README.md) · **Bahasa Indonesia**

<picture><source media="(prefers-color-scheme: dark)" srcset="docs/banner-id-dark.png"><img src="docs/banner-id-light.png" alt="Data Watch: pemakaian Wi-Fi dan data seluler per aplikasi dan per jaringan"></picture>

# Data Watch

**Lihat ke mana setiap megabyte pergi.** Pemakaian Wi-Fi dan data seluler per aplikasi dan per jaringan Wi-Fi, langsung di layar utama.

[![Rilis](https://img.shields.io/badge/Rilis-v1.4.0-2F6BFF?style=flat-square)](https://github.com/Muh-Asad-Habib/data-usage-widget/releases/latest)
[![Unduhan](https://img.shields.io/github/downloads/Muh-Asad-Habib/data-usage-widget/total?style=flat-square&color=2F6BFF&label=Unduhan&cacheSeconds=3600)](https://github.com/Muh-Asad-Habib/data-usage-widget/releases)
![Android 8.0+](https://img.shields.io/badge/Android-8.0%2B-34A853?style=flat-square&logo=android&logoColor=white)
![Kotlin](https://img.shields.io/badge/Kotlin-Compose-7F52FF?style=flat-square&logo=kotlin&logoColor=white)
![Tanpa internet](https://img.shields.io/badge/Izin-Tanpa%20internet-111827?style=flat-square)
[![Lisensi: MIT](https://img.shields.io/badge/Lisensi-MIT-6B7280?style=flat-square)](LICENSE)

<a href="https://github.com/Muh-Asad-Habib/data-usage-widget/releases/download/v1.4.0/DataWatch-v1.4.0.apk"><img src="https://img.shields.io/badge/Unduh%20APK-v1.4.0%20%C2%B7%202.0%20MB-3478F6?style=for-the-badge&logo=android&logoColor=white" alt="Unduh APK" height="44"></a>

<sub>Ada juga untuk komputer: <a href="https://github.com/Muh-Asad-Habib/data-watch-desktop/blob/main/README.id.md">Data Watch Desktop</a> untuk Windows, Linux, dan macOS.</sub>
</div>

---

## Yang baru

<details open>
<summary><b>v1.4.0</b></summary>

- **Baru:** tanggal awal siklus tagihan, sehingga Bulan ini dan Bulan lalu sesuai tagihan operator (atur di bagian bawah kedua layar itu)
- **Baru:** data roaming tampil di bawah Data seluler bila pernah terpakai
- **Baru:** ekspor rentang mana saja ke CSV dari bagian bawah layar periode dan laporan mingguan
- **Baru:** petunjuk di Beranda saat Penghemat Data aktif, dengan pintasan ke setelannya
- **Baru:** tile Setelan Cepat berisi pemakaian hari ini; tambahkan dari layar Widget

</details>

<details>
<summary><b>v1.3.0</b></summary>

- **Baru:** mengikuti bahasa HP, tersedia 79 bahasa termasuk Arab, Persia, Ibrani, Urdu, Mandarin, Jepang, Korea, Hindi, dan Thai
- **Baru:** tata letak kanan-ke-kiri penuh untuk Arab, Persia, Ibrani, dan Urdu, termasuk grafik dan bar widget
- **Ditingkatkan:** tanggal, angka, dan persen mengikuti format bahasa, termasuk angka lokal
- **Diperbaiki:** nama aplikasi langsung berganti saat bahasa diubah

</details>

<details>
<summary><b>v1.2.7</b></summary>

- **Diperbaiki:** teks bertumpuk atau terpotong saat ukuran huruf sistem diperbesar
- **Diperbaiki:** teks widget terpotong pada huruf besar; judul widget kini mengecil otomatis agar jam tidak terpotong
- **Diperbaiki:** label pilihan di pengaturan widget tidak lagi meluber
- **Diperbaiki:** urutan angka dan satuan terbalik pada bahasa kanan-ke-kiri seperti Arab
- Layar izin kini diterjemahkan ke semua bahasa yang didukung

</details>

[Riwayat perubahan lengkap](https://github.com/Muh-Asad-Habib/data-usage-widget/releases)

## Kenapa Data Watch?

Android sebenarnya sudah mencatat pemakaian data, tetapi catatannya tersembunyi jauh di Setelan dan tidak punya widget. Data Watch menampilkan angka itu di tempat yang mudah dilihat: berapa yang terpakai hari ini, aplikasi apa yang memakainya, lewat Wi-Fi mana, dan aplikasi mana yang mengunggah data saat tidak sedang Anda buka.

<table>
<tr>
<td width="33%" valign="top">

### Sekilas pandang
Total hari ini, Wi-Fi vs. data seluler, unduh vs. unggah, dan aplikasi teratas dalam satu layar yang rapi.

</td>
<td width="33%" valign="top">

### Per aplikasi, per jaringan
Setiap aplikasi dengan rincian Wi-Fi, seluler, dan unggahan, plus pemakaian tiap nama Wi-Fi (SSID) yang pernah tersambung.

</td>
<td width="33%" valign="top">

### Deteksi unggahan diam-diam
Aplikasi yang mengirim data di latar belakang ditandai, sehingga berguna sebagai petunjuk saat memeriksa spyware.

</td>
</tr>
</table>

## Tangkapan layar

<div align="center">

<picture><source media="(prefers-color-scheme: dark)" srcset="docs/framed-id/home-dark.png"><img src="docs/framed-id/home.png" width="200" alt="Beranda dengan pemakaian hari ini"></picture> <picture><source media="(prefers-color-scheme: dark)" srcset="docs/framed-id/apps-dark.png"><img src="docs/framed-id/apps.png" width="200" alt="Daftar pemakaian per aplikasi"></picture> <picture><source media="(prefers-color-scheme: dark)" srcset="docs/framed-id/dashboard-dark.png"><img src="docs/framed-id/dashboard.png" width="200" alt="Dasbor dengan grafik mingguan"></picture> <picture><source media="(prefers-color-scheme: dark)" srcset="docs/framed-id/widget-settings-dark.png"><img src="docs/framed-id/widget-settings.png" width="200" alt="Pengaturan widget dengan pratinjau langsung"></picture>

<sub>Tangkapan layar mengikuti tema GitHub Anda: ganti ke mode gelap untuk melihat tema gelap.</sub>

</div>

## Fitur

<table>
<tr>
<td width="55%" valign="top">

### Dasbor
- Ketuk total di Beranda untuk membuka **Dasbor**
- Geser antarminggu dan ketuk hari mana saja
- 7 hari terakhir, bulan ini, bulan lalu, atau rentang tanggal sendiri
- Total bulanan bisa mengikuti tanggal awal siklus tagihan
- Ekspor rentang mana saja ke CSV
- Grafik mingguan bertumpuk untuk total, Wi-Fi, dan data seluler, dengan aplikasi teratas per hari

### Aplikasi dan jaringan
- Pemakaian per aplikasi dengan rincian latar depan dan latar belakang
- Filter Semua, Wi-Fi, atau Data seluler
- Data roaming tampil di bawah Data seluler bila pernah terpakai
- Pemakaian per jaringan Wi-Fi (SSID), dicatat di perangkat
- Daftar unggahan latar belakang untuk menemukan aplikasi yang diam-diam mengirim data
- Petunjuk di Beranda saat Penghemat Data aktif, dengan pintasan ke setelannya

</td>
<td width="45%" align="center">
<picture><source media="(prefers-color-scheme: dark)" srcset="docs/framed-id/dashboard-dark.png"><img src="docs/framed-id/dashboard.png" width="260" alt="Dasbor dengan grafik mingguan"></picture>
</td>
</tr>
<tr>
<td width="55%" valign="top">

### Widget yang terasa bawaan
- Ukuran 2x1, 2x2, 4x1, dan 4x2
- Layar pengaturan bergaya One UI dengan pratinjau langsung
- Pilih periode, jaringan, dan apa yang ditampilkan
- Preset latar, warna sendiri, gradien, atau gambar Anda
- Transparansi, efek blur, dan sudut membulat
- Tile Setelan Cepat berisi pemakaian hari ini

### Ringan, cepat, dan privat
- Sekitar 2 MB, tanpa layanan latar belakang yang memakan RAM
- **Tanpa izin internet**: tidak ada data yang keluar dari HP Anda
- Tidak ikut cadangan cloud dan transfer perangkat; riwayat Wi-Fi disimpan 90 hari lalu dihapus otomatis
- Tema terang dan gelap
- 79 bahasa dengan dukungan kanan-ke-kiri penuh, mengikuti bahasa sistem

</td>
<td width="45%" align="center">
<picture><source media="(prefers-color-scheme: dark)" srcset="docs/framed-id/widget-settings-dark.png"><img src="docs/framed-id/widget-settings.png" width="260" alt="Pengaturan widget dengan pratinjau langsung"></picture>
</td>
</tr>
</table>

## Instalasi

1. [Unduh APK](https://github.com/Muh-Asad-Habib/data-usage-widget/releases/download/v1.4.0/DataWatch-v1.4.0.apk) lalu buka (izinkan "Instal aplikasi tidak dikenal").
2. Buka **Data Watch** dan berikan **Akses penggunaan**.
3. Opsional: izinkan **Lokasi** untuk menampilkan nama Wi-Fi (Android memerlukannya untuk membaca SSID). Pilih **Sepanjang waktu** agar nama tetap tercatat saat aplikasi tertutup.
4. Tekan lama layar utama, ketuk **Widget**, lalu tambahkan **Data Watch**.

**Persyaratan:** Android 8.0 atau lebih baru (minSdk 26).

### Izin

| Izin | Kegunaan | Wajib |
|---|---|---|
| Akses penggunaan | Membaca statistik pemakaian data Android | Ya |
| Kueri semua paket | Menampilkan nama dan ikon aplikasi di daftar pemakaian | Ya |
| Lokasi (+ Sepanjang waktu) | Membaca nama Wi-Fi (SSID); tidak melacak GPS | Tidak |
| Status jaringan dan Wi-Fi | Mengetahui apakah sedang memakai Wi-Fi atau data seluler | Ya |
| Jalan saat startup | Melanjutkan pengecekan Wi-Fi setelah HP dinyalakan ulang | Ya |

**Tidak ada izin internet**, jadi aplikasi tidak bisa mengirim apa pun keluar dari HP Anda.

## Tanya jawab

<details>
<summary><b>Apakah ini bisa memberi tahu kalau saya sedang dimata-matai?</b></summary>

Aplikasi ini tidak bisa membuktikannya, tetapi bisa memberi petunjuk kuat. Spyware harus mengirim data yang dikumpulkannya ke suatu tempat, jadi lihat bagian **Upload di latar belakang**: aplikasi yang jarang Anda buka tetapi banyak mengunggah di latar belakang patut diperiksa atau dihapus.
</details>

<details>
<summary><b>Dari mana datanya?</b></summary>

Dari statistik jaringan bawaan Android (sumber yang sama dengan Setelan > Koneksi > Penggunaan data). Data Watch hanya membaca dan menampilkannya.
</details>

<details>
<summary><b>Kenapa perlu izin Lokasi?</b></summary>

Android hanya memperlihatkan nama Wi-Fi (SSID) ke aplikasi yang punya izin Lokasi. Izin ini opsional; fitur lain tetap berjalan tanpanya. Android menyembunyikan nama Wi-Fi dari aplikasi yang sedang tertutup kecuali Lokasi diatur ke "Sepanjang waktu", jadi pilih opsi itu agar catatannya lengkap (aplikasi mengecek Wi-Fi setiap 15 menit). Nama Wi-Fi hanya disimpan di perangkat dan dihapus otomatis setelah 90 hari. Jika Lokasi dimatikan, nama Wi-Fi disembunyikan, tetapi riwayatnya tetap disimpan dan muncul lagi setelah izin diberikan.
</details>

<details>
<summary><b>Apakah data saya dicadangkan atau dibagikan?</b></summary>

Tidak. Data Watch tidak punya izin internet, dan datanya (riwayat Wi-Fi, pengaturan widget, gambar) tidak ikut dicadangkan ke cloud Google maupun dipindahkan saat transfer antarperangkat. Semua data terhapus saat aplikasi di-uninstall.
</details>

<details>
<summary><b>Apakah boros baterai?</b></summary>

Tidak. Tidak ada layanan yang terus berjalan. Widget diperbarui sesuai jadwal dan saat Anda mengetuk segarkan. Dengan izin Lokasi, aplikasi mengecek nama Wi-Fi setiap 15 menit. Pengecekan ini hanya butuh beberapa milidetik, tanpa GPS atau internet, dan Android menggabungkan atau menundanya saat HP diam atau dalam mode hemat baterai.
</details>

## Build dari kode sumber

Butuh JDK 17 dan Android SDK (compileSdk 36). Di Windows, gunakan `gradlew.bat`.

```bash
git clone https://github.com/Muh-Asad-Habib/data-usage-widget.git
cd data-usage-widget
./gradlew assembleRelease
```

Build rilis hanya ditandatangani jika `keystore.properties` ada; jika tidak, APK dibiarkan tanpa tanda tangan. Dependensi dan distribusi Gradle diverifikasi dengan checksum (`gradle/verification-metadata.xml`). Setelah mengubah dependensi, jalankan `./gradlew --write-verification-metadata sha256 assembleDebug assembleRelease`.

Dibuat dengan Kotlin, Jetpack Compose, dan RemoteViews.

## Lisensi

[MIT](LICENSE)
