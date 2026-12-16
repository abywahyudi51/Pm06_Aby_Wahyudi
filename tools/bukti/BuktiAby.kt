package id.antasari.p06.wargahub

import android.graphics.Bitmap
import androidx.compose.ui.test.*
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.test.platform.app.InstrumentationRegistry
import java.io.File
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.runBlocking
import org.junit.Rule
import org.junit.Test

// Jalankan per tahap pada AVD khusus dengan urutan yang ditulis dalam docs/hasil-uji.md.
class BuktiAby {
    @get:Rule val rule = createAndroidComposeRule<MainActivity>()
    private val app get() = rule.activity.application as WargaHubApp
    private fun data() = runBlocking { app.reports.observe().first() }
    private fun node(s:String)=rule.onNodeWithTag(s)
    private fun settle() {
        rule.mainClock.advanceTimeBy(600)
        rule.waitForIdle()
        Thread.sleep(140)
    }
    private fun ready(s:String) {
        rule.waitUntil(20000) { rule.onAllNodesWithTag(s).fetchSemanticsNodes().isNotEmpty() }
        settle()
    }
    private fun closeIme() {
        rule.runOnIdle {
            val w=rule.activity.window
            androidx.core.view.WindowCompat.getInsetsController(w,w.decorView)
                .hide(androidx.core.view.WindowInsetsCompat.Type.ime())
        }
        settle()
    }
    private fun hit(s:String) {
        if (rule.onAllNodesWithTag(s).fetchSemanticsNodes().isEmpty()) ready(s)
        val target=node(s)
        if (!s.startsWith("nav_") && !s.endsWith("_konfirmasi")) target.performScrollTo()
        target.assertIsDisplayed().performClick()
        settle()
    }
    private fun choose(s:String) { rule.onNodeWithText(s).performClick(); settle() }
    private fun fill(tag:String,v:String) { node(tag).performScrollTo().performTextReplacement(v) }
    private fun snap(s:String) {
        settle()
        val bitmap=InstrumentationRegistry.getInstrumentation().uiAutomation.takeScreenshot()
        File(app.filesDir, "$s.png").outputStream().use { bitmap.compress(Bitmap.CompressFormat.PNG,100,it) }
        bitmap.recycle()
    }
    private fun login(user:String, first:Boolean=false) {
        ready("welcome")
        if(first){
            snap("M01_depan"); choose("Baca privasi aplikasi"); snap("M01_privasi"); choose("Tutup")
        }
        hit("mulai"); ready("email")
        if(first) snap("M02_form")
        fill("email","$user@aby.local")
        if(first) {
            fill("password","uji-gagal");closeIme();hit("masuk");ready("login_error")
            node("home_title").assertDoesNotExist()
            snap("M02_gagal")
        }
        fill("password","AbyKota#190");closeIme();hit("masuk");ready("home_title")
    }
    private fun out(){hit("nav_account");hit("keluar");hit("keluar_konfirmasi");ready("welcome")}
    private fun back(){rule.onNodeWithContentDescription("Kembali").performClick();settle()}
    private fun list(){hit("nav_reports");ready("reports_title")}
    private fun save() {
        closeIme();hit("simpan")
        rule.waitUntil(15000) { rule.onAllNodesWithText("Laporan tersimpan pada perangkat.").fetchSemanticsNodes().isEmpty() }
        settle()
    }
    private fun add(id:String,kind:String,place:String,body:String,invalid:Boolean=false) {
        hit("tambah");ready("judul")
        if(invalid){
            fill("judul","Kota");fill("lokasi","AB");fill("deskripsi","1234567890123456789")
            closeIme();hit("simpan");node("judul").performScrollTo();settle()
            rule.onNodeWithText("Judul 5–100 karakter.").assertExists()
            rule.onNodeWithText("Pilih kategori laporan.",substring=true).assertExists()
            check(data().isEmpty());snap("M06_validasi")
        }
        fill("judul",id);closeIme();hit("kategori_$kind")
        fill("lokasi",place);fill("deskripsi",body);closeIme()
        if(invalid){node("judul").performScrollTo();snap("M07_form")}
        save();ready("reports_title")
        check(data().count { it.title==id }==1)
    }
    @Test fun awal() {
        login("nadia",true);snap("M03_beranda")
        list();hit("nav_services");ready("services_title");snap("M04_layanan")
        choose("Panduan laporan");snap("M04_panduan");choose("Tutup")
        hit("nav_account");ready("account_title");snap("M04_akun")
        hit("nav_home");list();ready("tambah");check(data().isEmpty());snap("M05_kosong")
        add("P06-A-001","Jalan","Gang Ulin","Aspal di dekat taman simulasi berlubang.",true)
        add("P06-A-002","Sampah","Blok Anggrek","Sampah menumpuk di dekat halte fiktif.")
        check(data().size==2);snap("M07_dua")
    }
    @Test fun ubah() {
        login("nadia");list()
        val a=data().first{it.title=="P06-A-001"}
        val b=data().first{it.title=="P06-A-002"}
        fill("search","Ulin");closeIme();rule.onAllNodesWithText("BARU")[0].performClick();settle();ready("reset")
        node("report_${a.id}").assertExists()
        node("report_${b.id}").assertDoesNotExist()
        snap("M08_filter");hit("reset");snap("M08_reset")
        hit("report_${a.id}");ready("ubah");snap("M09_awal");hit("ubah")
        ready("judul");fill("judul","P06-A-001 diperbarui");save();ready("ubah")
        check(data().size==2 && data().first{it.id==a.id}.createdAt==a.createdAt)
        snap("M09_revisi");back()
        hit("report_${b.id}");hit("hapus");snap("M10_dialog");choose("Batal");snap("M10_batal")
        check(data().size==2);hit("hapus");hit("hapus_konfirmasi");ready("reports_title")
        check(data().single().id==a.id);snap("M11_sisa")
    }
    @Test fun peran() {
        login("raka");list();check(data().isEmpty());snap("M12_kosong")
        add("P06-B-001","Lampu","Taman Rotan","Lampu di jalur pejalan kaki simulasi padam.")
        check(data().size==1);snap("M12_raka");out()
        login("petugas");list();check(data().size==2);node("tambah").assertDoesNotExist()
        snap("M13_semua")
        val id=data().first{it.title.startsWith("P06-A-001")}.id
        hit("report_$id");ready("status");snap("M14_baru");hit("status")
        check(data().first{it.id==id}.status=="DIPROSES");snap("M14_proses");hit("status")
        check(data().first{it.id==id}.status=="SELESAI");snap("M14_selesai");back();out()
        login("nadia");list();hit("report_$id");settle()
        node("ubah").assertDoesNotExist();node("hapus").assertDoesNotExist()
        snap("M15_pemilik");back();out();snap("M16_keluar")
    }
}
