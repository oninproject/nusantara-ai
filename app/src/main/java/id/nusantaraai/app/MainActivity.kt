package id.nusantaraai.app

import android.annotation.SuppressLint
import android.app.Activity
import android.content.Context
import android.os.Bundle
import android.webkit.JavascriptInterface
import android.webkit.WebChromeClient
import android.webkit.WebView
import android.webkit.WebViewClient
import android.widget.Toast

/**
 * Fondasi native hasil rekonstruksi NusantaraAI.
 *
 * Antarmuka Kantor 3D dipulihkan dari aset APK dan dimuat di WebView.
 * Fitur backend asli belum dipulihkan; jembatan di bawah ini adalah
 * titik awal lokal yang aman untuk dikembangkan kontributor.
 */
class MainActivity : Activity() {

    private lateinit var webView: WebView

    @SuppressLint("SetJavaScriptEnabled")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        webView = WebView(this).apply {
            webViewClient = WebViewClient()
            webChromeClient = WebChromeClient()
            settings.javaScriptEnabled = true
            settings.domStorageEnabled = true
            settings.allowFileAccess = true
            settings.allowContentAccess = true
            addJavascriptInterface(KantorBridge(this@MainActivity), "KantorBridge")
            loadUrl("file:///android_asset/nusantara3d.html")
        }
        setContentView(webView)
    }

    override fun onBackPressed() {
        if (webView.canGoBack()) {
            webView.goBack()
        } else {
            super.onBackPressed()
        }
    }

    class KantorBridge(private val context: Context) {
        private val prefs = context.getSharedPreferences("nusantaraai", MODE_PRIVATE)

        @JavascriptInterface
        fun namaGedung(): String = prefs.getString("nama_gedung", "Kantor NusantaraAI") ?: "Kantor NusantaraAI"

        @JavascriptInterface
        fun simpanNamaGedung(nama: String) {
            prefs.edit().putString("nama_gedung", nama).apply()
        }

        @JavascriptInterface
        fun tambahAgen() = toast("Tambah agen: hubungkan backend milikmu untuk mengaktifkan fitur ini.")

        @JavascriptInterface
        fun kurangAgen() = toast("Kurangi agen: hubungkan backend milikmu untuk mengaktifkan fitur ini.")

        @JavascriptInterface
        fun bukaPapan() = toast("Papan tugas belum terhubung ke backend.")

        @JavascriptInterface
        fun buatTugasKe(tugas: String, agen: String) =
            toast("Tugas untuk $agen tersimpan lokal sebagai draf: $tugas")

        @JavascriptInterface
        fun rapat(aktif: Boolean) =
            toast(if (aktif) "Rapat tim dimulai (mode lokal)." else "Rapat tim selesai.")

        @JavascriptInterface
        fun putuskanTugas(id: String, diterima: Boolean) =
            toast("Tugas $id " + if (diterima) "diterima." else "ditolak.")

        private fun toast(message: String) {
            (context as? Activity)?.runOnUiThread {
                Toast.makeText(context, message, Toast.LENGTH_SHORT).show()
            }
        }
    }
}
