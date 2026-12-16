# Uji teman WargaHub P06

**Pemilik aplikasi** Aby Wahyudi · 240104040190 · TI24B<br>
**Penguji** Muhammad Zaini Arsyad · 240104040057<br>
**Sesi** 16 Desember 2026 · Pixel 7 virtual P06_Aby37 · Android 17 (API 37) · akun warga Nadia

Zaini menyelesaikan tugas membuat laporan lampu padam, mencari laporan tersebut dan membuka rinciannya. Satu-satunya kendala yang ia laporkan berkaitan dengan keyboard fisik emulator.

## Alur dan bukti

| Tahap | Hasil pengamatan | Bukti |
|---|---|---|
| Mengisi formulir | Zaini memasukkan judul UJI-ZAINI01, memilih Lampu dan mengisi lokasi Taman Melati RT 05. Ia menjelaskan bahwa lampu sudah beberapa hari padam sehingga jalan gelap pada malam hari. | [Formulir](../screenshots/UT01_form.png) |
| Menyimpan | Beranda Nadia menampilkan UJI-ZAINI01 sebagai laporan terbaru, ID 7 dengan status BARU. Terdapat tiga laporan, masing-masing satu BARU, DIPROSES dan SELESAI. | [Beranda setelah simpan](../screenshots/UT02_simpan.png) |
| Mencari | Kata kunci ZAINI dengan filter SEMUA menampilkan satu kartu yang sesuai. ID, kategori dan lokasi sama dengan kartu di beranda. | [Pencarian](../screenshots/UT03_cari.png) |
| Membaca rincian | ID 7 tetap berstatus BARU. Judul, kategori, lokasi dan deskripsi sesuai dengan formulir. Waktu pembuatan pada emulator adalah 11.38 UTC. | [Rincian laporan](../screenshots/UT04_rincian.png) |

## Kendala dan tindak lanjut

Keyboard fisik awalnya tidak merespons karena dukungan keyboard pada AVD dinonaktifkan. Pengaturan P06_Aby37 diubah dari `hw.keyboard=no` menjadi `hw.keyboard=yes`, dengan `hw.keyboard.lid=no`. Emulator dimulai ulang saat formulir masih kosong. Pengetikan dan Backspace kembali merespons. Akun Nadia dan formulir kosong disiapkan kembali agar Zaini dapat melanjutkan.

Bantuan yang diberikan menyangkut perangkat dan persiapan formulir. Zaini tidak melaporkan kesulitan lain dalam menggunakan fitur aplikasi. Empat screenshot mendokumentasikan alur laporan sesudah keyboard kembali berfungsi.

## Penilaian Zaini

| Aspek | Nilai |
|---|---|
| Kemudahan penggunaan | **5/5** |
| Aplikasi secara keseluruhan | **5/5** |

Zaini menilai alur pengujian mudah, tampilan aplikasi sangat baik dan pilihan warnanya unik serta serasi. Ia tidak meminta revisi. Desain dan kode aplikasi dipertahankan. Perbaikan internal pada filter dan kategori dijelaskan terpisah dalam [catatan debugging](debugging.md).
