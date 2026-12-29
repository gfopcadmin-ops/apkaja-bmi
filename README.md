# Kalkulator BMI & Kalori — APK Aja

Aplikasi Android offline buatan [APK Aja](https://apkaja.com/apk/kalkulator-bmi/). Hasil adalah perkiraan untuk edukasi, bukan diagnosis medis. Tanpa iklan, tanpa pelacakan.

## Fitur

- Menghitung **BMI (indeks massa tubuh)** dari berat (kg) dan tinggi (cm), lengkap dengan kategori versi Asia-Pasifik: kurang (<18,5), ideal (18,5–22,9), kelebihan (23–24,9), obesitas I (25–29,9), obesitas II (≥30).
- Menampilkan **rentang berat sehat** untuk tinggi badanmu (BMI 18,5–22,9) dan **berat badan ideal** rumus Broca ((TB − 100) − 10% pria, − 15% wanita).
- Menghitung **BMR** (Mifflin-St Jeor) dan **TDEE** dari 5 tingkat aktivitas (jarang sampai sangat berat).
- Memberi **target kalori harian**: defisit −500 kkal (turun ±0,5 kg/minggu), jaga berat, atau surplus +300 kkal.
- Pria/wanita, umur, tinggi, berat, dan tingkat aktivitas tersimpan otomatis; **tanpa iklan, tanpa izin, tanpa internet**.

## Patokan perhitungan

| Bagian | Patokan |
|---|---|
| BMI | berat (kg) ÷ tinggi (m)² |
| Kategori BMI | Asia-Pasifik: <18,5 kurang; 18,5–22,9 ideal; 23–24,9 kelebihan; 25–29,9 obesitas I; ≥30 obesitas II |
| Berat ideal (Broca) | pria: (TB − 100) − 10%; wanita: (TB − 100) − 15% |
| BMR | Mifflin-St Jeor: pria 10B + 6,25T − 5U + 5; wanita 10B + 6,25T − 5U − 161 |
| Faktor aktivitas | 1,2 jarang; 1,375 ringan (1–3×/minggu); 1,55 sedang (3–5×/minggu); 1,725 berat (6–7×/minggu); 1,9 sangat berat |
| Target kalori | turun: TDEE − 500 kkal; jaga: TDEE; naik: TDEE + 300 kkal |

Aplikasi ini alat bantu edukasi, **bukan pengganti** pemeriksaan dokter/bidan atau USG.

## Unduh

APK resmi hanya dirilis lewat **GitHub Releases** repositori ini:

- [Rilis terbaru](../../releases/latest) — `apkaja-bmi-1.0.0.apk` + `.sha256`
- Halaman informasi & tautan: https://apkaja.com/apk/kalkulator-bmi/

Verifikasi file setelah diunduh:

```bash
sha256sum apkaja-bmi-1.0.0.apk
```

Bandingkan dengan isi `apkaja-bmi-1.0.0.apk.sha256` di halaman rilis.

## Kompatibilitas

| | |
|---|---|
| Paket | `com.apkaja.bmi` |
| Versi | 1.0.0 (versionCode 1) |
| Android minimal | 7.0 (API 24) |
| Target SDK | 35 (Android 15) |
| Lisensi | MIT |
| Izin | tidak ada |
| Ukuran APK | lihat aset rilis |

## Privasi

Semua isian disimpan lokal memakai `SharedPreferences`. Aplikasi tidak punya izin apa pun (termasuk internet) dan tidak mengirim data ke mana pun.

## Struktur proyek

```
AndroidManifest.xml          manifest
app.json                     metadata build (versionCode/versionName/minSdk/targetSdk)
res/values/strings.xml       nama aplikasi
res/mipmap-*/ic_launcher.png ikon peluncur
src/com/apkaja/bmi/MainActivity.java
```

Aplikasi ini ditulis dengan **Java 8 murni + Android framework** (tanpa AndroidX, tanpa Gradle) agar mudah diaudit dan APK-nya kecil. UI disusun programatik di `MainActivity.java`.

## Cara build

Prasyarat: JDK 17, Android SDK build-tools 35.0.0 + platform `android-35`. Skrip yang dipakai APK Aja ada di `tools/build_apk.py` (aapt2 → javac → d8 → zipalign → apksigner):

```bash
python build_apk.py path/ke/proyek-ini
# hasil: dist/bmi-1.0.0.apk + dist/bmi-1.0.0.apk.sha256
```

APK publik ditandatangani dengan kunci rilis APK Aja (bukan kunci debug). Jika kamu build sendiri, tanda tangan akan berbeda sehingga harus uninstall dulu sebelum memasang build lain.

## English

**BMI & Calorie Calculator** — offline Android app for BMI (Asia-Pacific categories), healthy weight range, Broca ideal weight, BMR (Mifflin-St Jeor), TDEE and daily calorie targets. No ads, no permissions, no internet. MIT.

## Lisensi

[MIT](LICENSE) © 2026 APK Aja (apkaja.com)
