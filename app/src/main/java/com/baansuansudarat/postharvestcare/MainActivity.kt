package com.baansuansudarat.postharvestcare

import android.annotation.SuppressLint
import android.os.Bundle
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

        webView.settings.javaScriptEnabled = true
        webView.settings.domStorageEnabled = true

        webView.webViewClient = object : WebViewClient() {
            override fun onPageFinished(view: WebView?, url: String?) {
                super.onPageFinished(view, url)
                swipeRefresh.isRefreshing = false
            }
        }

        // 🔴 ตรงนี้สำคัญมาก: ต้องเป็นลิงก์ Google Apps Script ของคุณจริงๆ ห้ามลืม https://
        // ตัวอย่าง: webView.loadUrl("https://script.google.com/macros/s/AKfycb.../exec")
        webView.loadUrl("https://script.google.com/macros/s/AKfycbxXWNKWPN9PYctNLT5Jfl_AuaOCvgAnBrCqqppXaoB-jfcaYFk9cx7W8AWlNCasEcrV/exec")

        swipeRefresh.setDistanceToTriggerSync(320)
        swipeRefresh.setOnRefreshListener {
            webView.reload()
        }
    }

    @Deprecated("Deprecated in Java")
    override fun onBackPressed() {
        if (webView.canGoBack()) {
            webView.goBack()
        } else {
            super.onBackPressed()
        }
    }
}
