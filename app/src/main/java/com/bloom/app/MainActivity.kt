
package com.bloom.app

import android.app.Activity
import android.os.Bundle
import android.webkit.WebChromeClient
import android.webkit.WebSettings
import android.webkit.WebView

class MainActivity : Activity() {

    private lateinit var bloomWebView: WebView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_main)

        bloomWebView = findViewById(R.id.bloomWebView)

        bloomWebView.settings.apply {
            javaScriptEnabled = true
            domStorageEnabled = true
            allowFileAccess = true
            allowContentAccess = true
            loadsImagesAutomatically = true
            mixedContentMode =
                WebSettings.MIXED_CONTENT_NEVER_ALLOW
        }

        bloomWebView.webChromeClient = WebChromeClient()

        bloomWebView.webViewClient =
            android.webkit.WebViewClient()

        if (savedInstanceState != null) {
            bloomWebView.restoreState(savedInstanceState)
        } else {
            bloomWebView.loadUrl(
                "file:///android_asset/index.html"
            )
        }
    }

    override fun onSaveInstanceState(outState: Bundle) {
        bloomWebView.saveState(outState)
        super.onSaveInstanceState(outState)
    }

    @Deprecated("Deprecated in Android")
    override fun onBackPressed() {
        if (bloomWebView.canGoBack()) {
            bloomWebView.goBack()
        } else {
            super.onBackPressed()
        }
    }

    override fun onDestroy() {
        bloomWebView.destroy()
        super.onDestroy()
    }
}
