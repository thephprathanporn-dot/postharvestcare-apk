package com.baansuansudarat.postharvestcare

import android.os.Bundle
import android.webkit.WebView
import android.webkit.WebViewClient
import androidx.appcompat.app.AppCompatActivity
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout

class MainActivity : AppCompatActivity() {
    private lateinit var webView: WebView
    private lateinit var swipeRefresh: SwipeRefreshLayout

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        swipeRefresh = findViewById(R.id.swipeRefresh)
        webView = findViewById(R.id.webview)

        webView.settings.javaScriptEnabled = true
        webView.settings.domStorageEnabled = true
        webView.webViewClient = object : WebViewClient() {
            override fun shouldOverrideUrlLoading(view: WebView?, url: String?): Boolean {
                if (!url.isNullOrEmpty()) {
                    view?.loadUrl(url)
                }
                return true
            }

            override fun onPageFinished(view: WebView?, url: String?) {
                swipeRefresh.isRefreshing = false
            }
        }

        // จุดที่แก้: ใส่ลิงก์ Google Apps Script ของคุณตรงนี้ที่เดียว
        webView.loadUrl("https://script.google.com/macros/s/AKfycbxXWNKWPN9PYctNLT5Jfl_AuaOCvgAnBrCqqppXaoB-jfcaYFk9cx7W8AWlNCasEcrV/exec")

        // จุดที่แก้ได้: ระยะปัดลงขั้นต่ำ (เลขมาก = ลากยาวขึ้น ลดการเผลอรีเฟรช)
        swipeRefresh.setDistanceToTriggerSync(320)

        // กันเผลอรีเฟรช: ถ้าหน้าเว็บไม่ได้อยู่บนสุด (scrollY > 0) จะไม่ให้ปัดรีเฟรช
        swipeRefresh.setOnChildScrollUpCallback { _, _ ->
            webView.scrollY > 0
        }

        swipeRefresh.setOnRefreshListener {
            webView.reload()
        }
    }

    override fun onBackPressed() {
        if (webView.canGoBack()) {
            webView.goBack()
        } else {
            super.onBackPressed()
        }
    }
}