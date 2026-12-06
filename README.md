# WA Auto Sender

Proyek Android Studio sederhana (Kotlin) untuk menyiapkan pesan WhatsApp.

## Fitur
- Input nomor dengan kode negara (contoh `62812...`)
- Input isi pesan
- Menentukan jumlah pesan yang ingin disiapkan (1–50)
- Membuka chat WhatsApp dengan teks terisi
- Setiap pesan harus ditinjau dan dikirim manual oleh pengguna

## Batasan
WhatsApp tidak menyediakan cara resmi bagi aplikasi Android biasa untuk mengirim pesan pribadi secara diam-diam/otomatis. Aplikasi ini tidak mengklik tombol Kirim atau mengirim pesan berulang tanpa tindakan pengguna. Gunakan hanya untuk nomor sendiri atau penerima yang menyetujui.

## Build APK tanpa Android Studio (GitHub Actions)
1. Buat repository baru di GitHub.
2. Upload seluruh isi folder proyek ini ke repository (termasuk folder `.github`).
3. Buka tab **Actions** dan pilih workflow **Build Android APK**.
4. Klik **Run workflow** jika workflow belum berjalan otomatis.
5. Setelah selesai, buka hasil run dan unduh artifact **WA-Auto-Sender-debug-apk**.

## Build APK dengan Android Studio
1. Buka folder proyek melalui Android Studio.
2. Tunggu Gradle Sync selesai.
3. Pilih **Build > Build Bundle(s) / APK(s) > Build APK(s)**.
4. APK debug tersedia di `app/build/outputs/apk/debug/app-debug.apk`.
