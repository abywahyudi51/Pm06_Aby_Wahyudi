# Hasil uji WargaHub P06

**Aby Wahyudi · 240104040190 · TI24B · 16 Desember 2026**<br>
Commit kode aplikasi `459dcfa689e17cd233c37bb11858b5bc9dbe7b5c`<br>
APK debug WargaHubP06_Aby_Wahyudi_240104040190_debug.apk · 1.0 (1) · 19.252.286 byte<br>
SHA-256 `52b9497901069f65652720266cfd14f7e75ac984c1c84455cfbd6aed6be2893f`

## Keputusan

**Kandidat MVP lokal.** Seluruh 28 skenario M01–M28 lulus pada lingkungan dan batas pengamatan di bawah. Pengujian melibatkan emulator, tanpa ponsel fisik. Dalam [uji teman](uji-teman.md), Muhammad Zaini Arsyad berhasil membuat, mencari dan membuka UJI-ZAINI01, ID 7 berstatus BARU. Bantuan yang diberikan meliputi pengaturan keyboard fisik emulator dan penyiapan ulang formulir. Zaini memberi nilai 5/5 untuk kemudahan dan 5/5 untuk aplikasi. Tidak ada permintaan revisi antarmuka. Perbaikan alur reset dan pembungkusan kategori berasal dari pemeriksaan internal.

## Lingkungan dan metode

Pixel 7 virtual P06_Aby37 menjalankan Android 17 API 37. Pixel 4 virtual P06_Aby30 menjalankan Android 11 API 30 untuk notifikasi versi lama dan tes antarmuka. Pengujian memakai orientasi potret dan lanskap, skala font 100% serta 140%. Waktu yang ditampilkan emulator menggunakan UTC. Komputer menggunakan WITA. Perangkat lunak pengujian mencakup Windows, Temurin JDK 17.0.19, Gradle 8.13, AGP 8.13.1, Kotlin 2.2.21, compileSdk dan targetSdk 36, minSdk 26 serta Build Tools 36.0.0.

| Pemeriksaan | Hasil aktual |
|---|---|
| APK aplikasi dan APK tes | Berhasil dibangun dan dipasang. Skema Room versi 1 dihasilkan. |
| PolicyAndValidationTest | 5/5 lulus, aturan peran dan isian serta verifikasi sandi. |
| RepositoryTest | 6/6 lulus, termasuk akses terlarang dan persistensi. |
| ComposeHostTest | 4/4 lulus pada JVM. Total JVM 15/15. |
| NavigationUiTest | Empat tes lulus pada API 30 dan empat tes lulus pada API 37. |
| BuktiAby | Tiga tahap awal, ubah dan peran lulus pada API 37. |
| Lint | 0 kesalahan, 3 peringatan. [Penjelasan dan eksperimen](debugging.md). |

[Jejak teknis](bukti-uji.txt) memuat hasil terpisah dari setiap suite. M01–M15 menggunakan otomasi Compose melalui layar aplikasi. M16–M28 memakai ADB, UI Automator, pengaturan Android, debugger JDB, TalkBack, tes Repository dan pemeriksaan data di emulator. Sebanyak 70 tangkapan layar berasal dari pengujian internal dan empat dari sesi Zaini. Jumlah seluruhnya 74.

## Matriks bukti

| ID | Skenario | Langkah dan data | Harapan | Aktual | Status | Bukti |
|---|---|---|---|---|---|---|
| M01 | Depan dan privasi | Baca privasi, tutup lalu pilih Mulai. | Tampil batas simulasi dan login tanpa dialog izin. | Dialog dapat ditutup. Mulai membuka formulir dan Android belum meminta izin. | Lulus | [depan](../screenshots/M01_depan.png) · [privasi](../screenshots/M01_privasi.png) |
| M02 | Login salah | Isi email Nadia dan sandi yang sengaja salah. | Pesan umum tanpa membuka beranda. | Aplikasi menolak login. Tes memastikan home_title belum ada. | Lulus | [form](../screenshots/M02_form.png) · [gagal](../screenshots/M02_gagal.png) |
| M03 | Login benar | Masuk dengan Nadia. | Identitas dan navigasi sesuai. | Sapaan Nadia dan empat tab tampil. Gambar awal memperlihatkan proses memuat ringkasan. | Lulus | [beranda](../screenshots/M03_beranda.png) · [ringkasan](../screenshots/M03_ringkasan.png) |
| M04 | Navigasi | Ganti empat tab, buka dan tutup Panduan laporan, lalu kembali. | Setiap tujuan dan panduan dapat dibuka. | Layanan menampilkan dialog. Sesudah ditutup, Akun, Beranda dan Laporan dapat dibuka kembali tanpa tab ganda. | Lulus | [akun](../screenshots/M04_akun.png) · [layanan](../screenshots/M04_layanan.png) · [panduan](../screenshots/M04_panduan.png) |
| M05 | Kondisi kosong | Buka Laporan sebelum membuat data. | Pesan kosong dan aksi tambah terlihat. | Daftar Nadia kosong, tombol Tambah Laporan tersedia. | Lulus | [kosong](../screenshots/M05_kosong.png) |
| M06 | Validasi | Kirim Kota, kategori kosong, lokasi AB dan 19 angka sebagai deskripsi. | Empat kesalahan, input tetap, tidak ada baris baru. | Pesan tampil untuk keempat isian dan data masih kosong. Isian dipertahankan. | Lulus | [validasi](../screenshots/M06_validasi.png) · [log](bukti-uji.txt) |
| M07 | Tambah | Buat P06-A-001 di Gang Ulin dan P06-A-002 di Blok Anggrek. | Dua baris berbeda dan rincian benar. | ID 1 Jalan dan ID 2 Sampah, keduanya BARU. Daftar menampilkan 2 lalu 1. | Lulus | [dua](../screenshots/M07_dua.png) · [form](../screenshots/M07_form.png) |
| M08 | Cari dan filter | Cari Ulin, pilih BARU lalu reset. | Hanya hasil yang cocok, reset memulihkan daftar. | ID 1 tampil sendiri. Setelah reset, ID 2 dan 1 kembali. | Lulus | [filter](../screenshots/M08_filter.png) · [reset](../screenshots/M08_reset.png) |
| M09 | Ubah | Ubah judul ID 1 menjadi P06-A-001 diperbarui. | Judul berganti tanpa perubahan ID, waktu dan jumlah. | Repository tetap memuat dua baris dan nilai createdAt ID 1 tetap 1797419131498. Rincian memuat judul baru. | Lulus | [awal](../screenshots/M09_awal.png) · [revisi](../screenshots/M09_revisi.png) |
| M10 | Batal hapus | Buka dialog untuk ID 2 lalu Batal. | Laporan tetap ada. | Rincian P06-A-002 terbuka dan jumlah masih dua. | Lulus | [batal](../screenshots/M10_batal.png) · [dialog](../screenshots/M10_dialog.png) |
| M11 | Hapus | Konfirmasi hapus ID 2. | Hanya baris yang dipilih hilang. | Daftar kembali dengan ID 1 saja, jumlah satu. | Lulus | [sisa](../screenshots/M11_sisa.png) |
| M12 | Warga lain | Keluar, masuk Raka, buat P06-B-001 di Taman Rotan. | Data Nadia tidak dapat dilihat atau ditulis. | Daftar awal kosong lalu hanya memuat ID 3, kategori Lampu. RepositoryTest menolak akses lintas pemilik. | Lulus | [kosong](../screenshots/M12_kosong.png) · [raka](../screenshots/M12_raka.png) · [log](bukti-uji.txt) |
| M13 | Petugas | Masuk petugas dan uji tulis lewat RepositoryTest. | Baca semua, dilarang membuat, mengubah isi atau menghapus. | ID 3 dan 1 terbaca. Tombol tambah tidak ada. Ketiga operasi isi ditolak langsung. | Lulus | [semua](../screenshots/M13_semua.png) · [log](bukti-uji.txt) |
| M14 | Status | Majukan ID 1 dua kali sebagai petugas. | BARU ke DIPROSES lalu SELESAI. | Status sesuai urutan. Sesudah selesai, tidak ada tombol lanjut. Tes menolak kenaikan tambahan. | Lulus | [baru](../screenshots/M14_baru.png) · [proses](../screenshots/M14_proses.png) · [selesai](../screenshots/M14_selesai.png) · [log](bukti-uji.txt) |
| M15 | Hak pemilik | Masuk kembali sebagai Nadia dan buka ID 1. | Dapat membaca tanpa aksi ubah dan hapus. | ID 1 SELESAI terbaca tanpa tombol tersebut. Tes Repository juga menolak perubahan sejak DIPROSES. | Lulus | [pemilik](../screenshots/M15_pemilik.png) · [log](bukti-uji.txt) |
| M16 | Logout | Keluar, tekan Back dan jalankan kembali. | Halaman terlindungi tidak terbuka. | Aplikasi meminta Mulai lagi dan tidak membuka tab pengguna. | Lulus | [buka](../screenshots/M16_buka.png) · [keluar](../screenshots/M16_keluar.png) · [launcher](../screenshots/M16_launcher.png) |
| M17 | Persistensi | Hentikan paksa setelah penyimpanan, buka aplikasi dan login Nadia. | Sesi baru, data dan preferensi bertahan. | ID 1 tetap SELESAI dengan judul baru. Tema gelap dan urutan lama dahulu tetap dipilih. | Lulus | [buka](../screenshots/M17_buka.png) · [pulih](../screenshots/M17_pulih.png) · [log](bukti-uji.txt) |
| M18 | Tema dan urutan | Aktifkan tema gelap, nonaktifkan terbaru dahulu dan putar layar. | Preferensi tetap dan urutan ID sesuai. | Tema gelap bertahan setelah rotasi dan masuk kembali. Saat terdapat dua laporan Nadia, daftar mengurutkan ID 1 dahulu lalu 4. Lihat juga M19. | Lulus | [awal](../screenshots/M18_awal.png) · [pilihan](../screenshots/M18_pilihan.png) · [rotasi](../screenshots/M18_rotasi.png) · [dua ID](../screenshots/M19_laporan.png) |
| M19 | Izin ditunda dan ditolak | Pilih Nanti, ulangi lalu tolak izin pada API 37. Simpan laporan. | Penyimpanan tetap berfungsi. | Pilihan Nanti tidak memaksa pengguna. Sesudah ditolak, P06-A-003 kategori Drainase di Block Sagu tetap tersimpan sebagai ID 4. | Lulus | [alasan](../screenshots/M19_alasan.png) · [dialog](../screenshots/M19_dialog.png) · [laporan](../screenshots/M19_laporan.png) · [tolak](../screenshots/M19_tolak.png) · [tunda](../screenshots/M19_tunda.png) · [log](bukti-uji.txt) |
| M20 | Izin diizinkan | Izinkan di Android dan pilih Uji notifikasi. | Pesan umum pada panel sistem. | Sesudah izin diberikan dan pilihan aktif, panel menampilkan “Operasi lokal selesai. Buka aplikasi untuk memeriksa.” tanpa identitas atau isi laporan. | Lulus | [aktif](../screenshots/M20_aktif.png) · [pesan](../screenshots/M20_pesan.png) |
| M21 | Pencabutan | Blokir lewat setelan lalu kembali ke Akun. | Status sistem berubah dan data tetap dapat dikelola. | Android mengakhiri proses karena perubahan izin. Halaman depan tampil. Setelah masuk kembali, Akun menunjukkan notifikasi nonaktif. Pembuatan ID 5 tetap berhasil. | Lulus | [blok](../screenshots/M21_blok.png) · [kembali](../screenshots/M21_kembali.png) · [sesi](../screenshots/M21_sesi.png) |
| M22 | Android 11 | Aktifkan dan uji notifikasi pada API 30. | Tidak ada permintaan izin runtime API 33. | Pada Pixel 4 API 30 hanya muncul penjelasan aplikasi. Uji notifikasi menampilkan pesan umum di panel tanpa permintaan runtime Android. | Lulus | [aktif](../screenshots/M22_aktif.png) · [pesan](../screenshots/M22_pesan.png) · [pilihan](../screenshots/M22_pilihan.png) |
| M23 | Rotasi dan keyboard | Putar layar saat mengisi draf, buka keyboard dan perbesar font. | Isian bertahan dan tombol dapat dijangkau. | Draf P06-OFF-01 kategori Lampu bertahan di lanskap dan potret. Teks 140% terbaca, papan ketik terbuka dan tombol simpan dapat dijangkau dengan menggulir. | Lulus | [awal](../screenshots/M23_awal.png) · [keyboard](../screenshots/M23_keyboard.png) · [lanskap](../screenshots/M23_lanskap.png) · [teks](../screenshots/M23_teks.png) · [tema terang](../screenshots/M07_form.png) |
| M24 | Ketukan ganda | Kirim dua ketukan cepat saat menyimpan, menghapus dan menaikkan status. | Satu perubahan untuk setiap operasi. | ID 5 muncul satu kali dan hilang satu kali. ID 4 naik dari BARU ke DIPROSES. Ketukan cepat dikirim berpasangan lewat ADB. Waktu persis saat busy aktif tidak diukur. | Lulus | [hapus](../screenshots/M24_hapus.png) · [simpan](../screenshots/M24_simpan.png) · [status](../screenshots/M24_status.png) · [log](bukti-uji.txt) |
| M25 | ID tidak sah | Panggil get, forEdit dan save untuk -99 dan ID warga lain. | Akses ditolak tanpa baris pengganti. | RepositoryTest lulus. Permintaan ditolak dengan AccessDenied. ID 0 tetap khusus tambah. | Lulus | [log](bukti-uji.txt) |
| M26 | Privasi | Periksa manifest, log, preferensi dan pesan notifikasi. | Akses minimum, tidak ada isi laporan atau sandi di luar data privat. | Manifest sumber hanya meminta POST_NOTIFICATIONS, backup nonaktif. Log bertag aplikasi berisi kode kejadian. Preferensi perangkat hanya memuat dark, newest dan notifications. Notifikasi tidak memuat data pribadi. | Lulus | [log](bukti-uji.txt) · [notifikasi](../screenshots/M20_pesan.png) |
| M27 | Tanpa internet | Aktifkan mode pesawat. Buka empat tab, login dan jalankan CRUD serta perubahan status. | Operasi utama tetap tersedia. | Mode pesawat aktif sebelum login. Empat tab terbuka. P06-OFF-01, ID 5, dibuat, dibaca, diubah menjadi P06-OFF-01 revisi, lalu dihapus. Petugas masuk dan memproses ID 4. | Lulus | [Akun](../screenshots/M27_Akun.png) · [Beranda](../screenshots/M27_Beranda.png) · [Laporan](../screenshots/M27_Laporan.png) · [Layanan](../screenshots/M27_Layanan.png) · [ubah](../screenshots/M27_ubah.png) · [log](bukti-uji.txt) |
| M28 | Aksesibilitas | Uji fokus TalkBack, tema dan skala huruf. | Elemen, status dan urutan tab terbaca. | TalkBack aktif. Fokus berpindah dari kolom pencarian ke filter, kartu ID 1, 3 dan 4, lalu Beranda, Laporan, Layanan dan Akun. Teks besar serta kedua tema diperiksa. Hasil berdasarkan fokus visual dan label, tanpa penilaian audio. | Lulus | [akun](../screenshots/M28_akun.png) · [beranda](../screenshots/M28_beranda.png) · [cari](../screenshots/M28_cari.png) · [filter](../screenshots/M28_filter.png) · [id1](../screenshots/M28_id1.png) · [id3](../screenshots/M28_id3.png) · [id4](../screenshots/M28_id4.png) · [laporan](../screenshots/M28_laporan.png) · [layanan](../screenshots/M28_layanan.png) · [semua](../screenshots/M28_semua.png) · [log](bukti-uji.txt) · [teks besar](../screenshots/M23_teks.png) · [terang](../screenshots/M07_dua.png) |

## Menjalankan ulang pengambilan bukti

Gunakan AVD uji baru dengan basis data kosong. Jangan menjalankan skenario awal di perangkat yang berisi laporan untuk uji teman. Jalankan dari root proyek dan ganti SERIAL dengan ID emulator. Driver tambahan tidak dimasukkan ke APK pengguna atau suite reguler.

```powershell
.\gradlew.bat -I tools/bukti.gradle assembleDebug assembleDebugAndroidTest
adb -s SERIAL install -r app/build/outputs/apk/debug/app-debug.apk
adb -s SERIAL install -r app/build/outputs/apk/androidTest/debug/app-debug-androidTest.apk
foreach ($langkah in 'awal','ubah','peran') {
    adb -s SERIAL shell am instrument -w -e class "id.antasari.p06.wargahub.BuktiAby#$langkah" id.antasari.p06.wargahub.test/androidx.test.runner.AndroidJUnitRunner
}
adb -s SERIAL shell run-as id.antasari.p06.wargahub ls files
```

Bukti lanjutan diambil terpisah pada perangkat uji. Instalasi demo baru tidak memuat data dari screenshot.
