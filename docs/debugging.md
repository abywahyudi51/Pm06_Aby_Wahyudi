# Debugging dan perbaikan kegunaan

Aby Wahyudi · 240104040190 · TI24B · 16 Desember 2026

## Judul empat karakter

1. Dalam Models.kt, rentang judul sesudah trim diubah sementara dari 5..100 ke 4..100.
2. Perintah `.\gradlew.bat testDebugUnitTest --tests "*PolicyAndValidationTest.validationBoundaries"` menghasilkan satu kegagalan. AssertionError menunjuk PolicyAndValidationTest.kt baris 34.
3. Rentang Kotlin menyertakan batas bawah. Akibatnya masukan "Kota" diterima pada versi eksperimen meskipun hanya empat karakter.
4. Batas dikembalikan ke lima. Kelima belas tes JVM lulus. [M06](../screenshots/M06_validasi.png) menunjukkan pesan judul, kategori, lokasi dan deskripsi pada APK dengan batas yang benar. Daftar tetap kosong sampai laporan valid dikirim.

## Instrumentasi pada Android 17

Percobaan pertama berhenti pada inisialisasi Espresso dengan NoSuchMethodException untuk InputManager.getInstance. Kegagalan terjadi sebelum pemeriksaan halaman pertama. Dependensi androidTest kini menyebut espresso-core 3.7.0 secara eksplisit. Langkah awal dapat berjalan sesudah APK uji dibangun ulang. Hasil suite reguler dan pengambilan tangkapan layar dipisahkan di [bukti teknis](bukti-uji.txt).

Pada percobaan berikutnya pencocokan teks kategori secara persis gagal. ErrorText menambahkan kata “Perhatian” di depan pesan. Pemeriksaan tambahan kini mencari frasa pesan di dalam teks lengkap. Aplikasi tetap menolak kategori kosong.

## Perbaikan kegunaan pada filter

Pada contoh awal modul, tombol reset hanya muncul ketika pencarian tidak menghasilkan kartu. Saat satu hasil masih cocok, pengguna perlu menghapus teks dan mengubah status secara terpisah. Pada ReportsScreen.kt, tombol reset kini tersedia saat salah satu kriteria aktif. Pencarian Ulin dengan filter BARU menampilkan ID 1. Satu ketukan mengembalikan ID 2 dan 1 tanpa menghapus data.

[Hasil pencarian](../screenshots/M08_filter.png) · [Sesudah reset](../screenshots/M08_reset.png)

Pilihan kategori dan status memakai FlowRow. Pada [formulir](../screenshots/M07_form.png), kategori Lainnya tetap terlihat di baris kedua. Temuan ini berasal dari pemeriksaan internal. Hasil penggunaan oleh Zaini dicatat tersendiri.

## Pemeriksaan teknis

Lint melaporkan 0 kesalahan dan 3 peringatan. Target SDK 36 dan core-ktx 1.17.0 dipertahankan sesuai modul. Preferences memakai commit pada Dispatchers.IO supaya keberhasilan penulisan dapat diperiksa. Pemeriksaan layar menggunakan semantik Compose, UI Automator dan tangkapan layar. Android Studio Layout Inspector belum digunakan.

## Menelusuri penyimpanan ID 4

JDB pada Windows awalnya mencoba koneksi shared memory. Setelah memakai koneksi socket melalui port ADB khusus proses debug, breakpoint di ReportRepository.save baris 30 tercapai. Data yang diamati adalah id = 0, u.id = warga-a dan u.role = WARGA. Perintah next mencapai baris 31 untuk dao.insert. ID 0 menandai alur tambah. Setelah proses dilanjutkan, [daftar laporan](../screenshots/M19_laporan.png) menampilkan P06-A-003 sebagai ID 4 meski izin notifikasi ditolak. Saat eksekusi dijeda oleh debugger, Android sempat menampilkan peringatan aplikasi tidak merespons. Setelah dilanjutkan, daftar kembali dapat diakses.

## Keyboard fisik pada sesi Zaini

Fokus sudah berada di kolom Judul, tetapi emulator mengabaikan masukan keyboard fisik. Nilai hw.keyboard pada konfigurasi AVD serta hardware-qemu.ini menunjukkan dukungan keyboard nonaktif. Setelah mengatur hw.keyboard=yes dan hw.keyboard.lid=no, emulator dimulai ulang dengan formulir kosong. Pengujian masukan dari jendela Windows menghasilkan dua huruf pada kolom email kosong, lalu Backspace menghapusnya. Zaini kemudian melanjutkan [uji teman](uji-teman.md) dan berhasil menyimpan ID 7. Perubahan hanya pada AVD P06_Aby37. APK tetap sama.
