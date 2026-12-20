package com.baansuansudarat.postharvestcare

import android.annotation.SuppressLint
import android.os.Bundle
import android.view.ViewGroup
import android.webkit.RenderProcessGoneDetail
import android.webkit.WebView
import android.webkit.WebViewClient
import androidx.appcompat.app.AppCompatActivity
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout

class MainActivity : AppCompatActivity() {

    private lateinit var webView: WebView
    private lateinit var swipeRefresh: SwipeRefreshLayout

    @SuppressLint("SetJavaScriptEnabled")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        webView = findViewById(R.id.webView)
        swipeRefresh = findViewById(R.id.swipeRefresh)

        // ตั้งค่า WebView ให้ทำงานกับเว็บแอปได้ครบ
        webView.settings.javaScriptEnabled = true
        webView.settings.domStorageEnabled = true
        webView.settings.databaseEnabled = true

        // จัดการเหตุการณ์โหลดหน้าเว็บ
        webView.webViewClient = object : WebViewClient() {

            override fun onPageFinished(view: WebView?, url: String?) {
                super.onPageFinished(view, url)
                swipeRefresh.isRefreshing = false
            }

            // ป้องกันแอปเด้งเมื่อ WebView process ถูกระบบปิด (พบบ่อยบน Android 14/15)
            override fun onRenderProcessGone(
                view: WebView?,
                detail: RenderProcessGoneDetail?
            ): Boolean {
                view?.let {
                    (it.parent as? ViewGroup)?.removeView(it)
                    it.destroy()
                }
                return true // คืนค่า true เพื่อไม่ให้ระบบปิดแอปทั้งตัว
            }
        }

        // 🔴 จุดที่ต้องแก้สำคัญที่สุด: ใส่ลิงก์เว็บแอปจริงของคุณ (ต้องมี https://)
        // ตัวอย่าง: webView.loadUrl("https://script.google.com/macros/s/AKfycb.../exec")
        webView.loadUrl("https://script.google.com/macros/s/AKfycbxXWNKWPN9PYctNLT5Jfl_AuaOCvgAnBrCqqppXaoB-jfcaYFk9cx7W8AWlNCasEcrV/exec")

        // ตั้งค่าระยะการปัดลงเพื่อรีเฟรช
        swipeRefresh.setDistanceToTriggerSync(320)
        swipeRefresh.setOnRefreshListener {
            webView.reload()
        }
    }

    // กดปุ่ม Back เพื่อย้อนกลับหน้าเว็บก่อน ถ้าอยู่หน้าแรกสุดจึงออกแอป
    @Deprecated("Deprecated in Java")
    override fun onBackPressed() {
        if (webView.canGoBack()) {
            webView.goBack()
        } else {
            super.onBackPressed()
        }
    }
}
