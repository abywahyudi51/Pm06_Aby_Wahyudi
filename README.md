# WargaHub P06 • Aby Wahyudi

**240104040190 · TI24B · Praktikum Pemrograman Mobile · Muhayat, M.IT**<br>
16 Desember 2026 · Universitas Islam Negeri Antasari Banjarmasin

WargaHub mencatat masalah lingkungan pada satu perangkat. Dalam simulasi ini, warga hanya melihat laporannya sendiri. Petugas membaca laporan semua warga dan dapat memajukan status. Aplikasi tidak mengirimkan data ke kelurahan. Gunakan data fiktif.

[Matriks M01–M28](docs/hasil-uji.md) · [Bukti teknis](docs/bukti-uji.txt) · [Debugging](docs/debugging.md) · [Uji teman](docs/uji-teman.md)

## Tampilan

| Kampung di tepi sungai | Ringkasan warga | Laporan |
|:---:|:---:|:---:|
| <img src="screenshots/M01_depan.png" width="210" alt="Ilustrasi rumah panggung dan perahu"> | <img src="screenshots/M03_ringkasan.png" width="210" alt="Beranda Nadia"> | <img src="screenshots/M07_dua.png" width="210" alt="Dua laporan Nadia"> |

Ilustrasi rumah panggung, perahu dan sungai digambar dengan Canvas di Sungai.kt. Warna terakota dan latar krem membedakan tombol utama dari isi. Judul serif, ikon gelombang dan kartu dengan ID serta status memudahkan pembaca mengenali halaman. Tema gelap memakai latar cokelat dan teks terang. Pilihan kategori dan filter membungkus ke baris berikutnya saat lebar layar terbatas.

## Akun demo lokal

| Email | Sandi latihan | Akses |
|---|---|---|
| nadia@aby.local | AbyKota#190 | Warga Nadia |
| raka@aby.local | AbyKota#190 | Warga Raka |
| petugas@aby.local | AbyKota#190 | Petugas Demo |

Akun mengikuti peran modul dengan alamat dan sandi khusus proyek Aby. Masing-masing memiliki salt dan verifier PBKDF2 sendiri. Kredensial ini hanya untuk latihan. Peran ditentukan setelah login, tanpa pilihan peran pada formulir.

## Lingkungan dan cara menjalankan

Buka WargaHubP06 di Android Studio. Gunakan JDK 17 dan arahkan ANDROID_HOME ke SDK setempat. Proyek ini memakai Windows, Temurin 17.0.19, Gradle 8.13, AGP 8.13.1, Kotlin 2.2.21, KSP 2.3.12, Compose BOM 2025.10.01, Material 3, Navigation Compose 2.9.5, Room 3.0.3 dan sqlite-framework 2.7.1. Minimum API 26, compile dan target 36, Build Tools 36.0.0.

```powershell
.\gradlew.bat assembleDebug testDebugUnitTest assembleDebugAndroidTest lintDebug
adb devices
adb -s SERIAL install -r app/build/outputs/apk/debug/app-debug.apk
adb -s SERIAL shell am start -n id.antasari.p06.wargahub/.MainActivity
```

Ganti SERIAL dengan nomor emulator yang dipakai. Gunakan perangkat khusus proyek Aby karena contoh modul memakai applicationId yang sama, id.antasari.p06.wargahub. Pembaruan dengan -r mempertahankan data pada perangkat tersebut. APK yang dipasang pada perangkat baru dimulai dengan basis data kosong. Untuk menjalankan tes UI, gunakan satu AVD uji dan jalankan `.\gradlew.bat connectedDebugAndroidTest`.

## Alur penggunaan

1. Baca privasi, pilih Mulai dan masuk dengan akun Nadia. Beranda merangkum jumlah untuk tiap status.
2. Pilih Buat Laporan. Lengkapi judul 5–100 karakter, kategori, lokasi umum 3–80 karakter dan deskripsi 20–500 karakter. Simpan dan catat ID.
3. Di tab Laporan, cari judul atau lokasi. Pilih status atau reset kriteria. Buka kartu untuk mengubah atau menghapus laporan sendiri yang masih BARU.
4. Buka Layanan untuk panduan. Tab Akun mengelola tema, urutan, notifikasi opsional, privasi dan logout.
5. Bandingkan daftar milik Raka. Login sebagai petugas untuk memajukan status dari BARU ke DIPROSES lalu SELESAI. Petugas tidak boleh membuat laporan atau menyunting isinya.

## Arsitektur dan batas data

Compose mengirim perubahan formulir ke FormViewModel. ViewModel memvalidasi draf dan mencegah operasi yang bertumpuk. ReportRepository meminta sesi dari AuthRepository dan memeriksa Policy. DAO membatasi perubahan memakai ID, pemilik dan status. Room menyimpan tabel reports di wargahub-p06.db. Flow memperbarui daftar dan ringkasan melalui AppViewModel. [Skema versi 1](app/schemas/id.antasari.p06.wargahub.data.WargaDatabase/1.json).

Aplikasi meminta POST_NOTIFICATIONS secara kontekstual setelah pilihan di Akun diaktifkan. Pengguna dapat menunda atau menolak. Pemberitahuan berisi pesan umum. Aplikasi tidak memerlukan internet, lokasi, kamera atau kontak. Penyimpanan bersifat lokal dan tidak menjamin enkripsi.

## Delapan refleksi teknis

1. **Autentikasi, otorisasi dan izin.** Sandi memverifikasi akun. Kebijakan menentukan laporan yang boleh dibaca. Android mengatur apakah perangkat boleh menampilkan notifikasi.
2. **Sumber peran.** Hak akses mengikuti identitas yang diverifikasi. Memercayai pilihan peran dari layar atau preferensi akan mengizinkan pengguna menaikkan haknya sendiri.
3. **Manipulasi ID.** Setiap pembacaan dan penulisan tetap melalui Repository. ID 0 khusus permintaan tambah. ID negatif atau milik warga lain tidak memberikan jalan pintas.
4. **Draf dan sandi.** Draf ada di ViewModel agar bertahan saat rotasi. Sandi memakai remember untuk menghindari pemulihan melalui saved state.
5. **Siklus hidup.** Rotasi mempertahankan draf. Logout membuang sesi dan navigasi terlindungi. Force stop mengakhiri proses. Room serta tiga pilihan perangkat tetap tersimpan. Clear storage akan menghapus data sehingga tidak digunakan untuk uji persistensi.
6. **Pemberitahuan.** Transaksi diselesaikan sebelum pengiriman notifikasi. Menyamakan kegagalan notifikasi dengan kegagalan transaksi dapat memicu pengiriman laporan berulang.
7. **Material 3.** WargaTheme memusatkan warna, tipografi dan bentuk. Page, Action, InfoCard dan ReportCard membuat hierarki informasi serta tindakan konsisten.
8. **Kesiapan produksi.** Dibutuhkan verifikasi dan otorisasi server, perlindungan sesi, audit, kebijakan retensi dan pemulihan, serta pengujian bersama pengguna pada beragam perangkat fisik.

## Status pengujian

**Kandidat MVP lokal.** Pada 16 Desember 2026, 28 skenario internal lulus sesuai batas pengamatan di matriks. Sebanyak 15 tes JVM lulus. Keempat tes instrumentasi berhasil di masing-masing emulator Android 11 API 30 dan Android 17 API 37. Lint mencatat 0 kesalahan dan 3 peringatan. Tersedia 74 tangkapan layar, terdiri dari 70 bukti internal dan empat bukti uji teman. TalkBack diperiksa melalui fokus visual, tanpa evaluasi audio. Pengujian belum mencakup ponsel fisik.

**[Uji teman bersama Muhammad Zaini Arsyad](docs/uji-teman.md).** Zaini membuat UJI-ZAINI01 (Lampu, Taman Melati RT 05), mencari ZAINI dan membuka kembali [ID 7 berstatus BARU](screenshots/UT04_rincian.png). Setelah dukungan keyboard fisik emulator diaktifkan, pengetikan dan Backspace kembali berfungsi. Zaini memberi nilai **5/5 untuk kemudahan** dan **5/5 untuk aplikasi**. Ia menyukai kombinasi warna dan tidak meminta perubahan tampilan.

## Acuan

Modul Praktikum 06 WargaHub dengan Jetpack Compose, Muhayat, M.IT. Konfigurasi dan alur dasar mengikuti bagian 6, bukti uji bagian 8 dan pengumpulan bagian 9–10.
