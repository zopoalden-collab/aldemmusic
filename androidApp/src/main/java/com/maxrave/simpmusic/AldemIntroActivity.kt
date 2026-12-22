package com.maxrave.simpmusic

import android.annotation.SuppressLint
import android.app.Activity
import android.content.Intent
import android.graphics.Color
import android.os.Build
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.view.View
import android.view.WindowInsets
import android.view.WindowInsetsController
import android.webkit.JavascriptInterface
import android.webkit.WebChromeClient
import android.webkit.WebView
import android.webkit.WebViewClient

class AldemIntroActivity : Activity() {
    private var hasNavigated = false
    private var webView: WebView? = null
    private val handler = Handler(Looper.getMainLooper())
    private val fallbackRunnable = Runnable { openMain() }

    @SuppressLint("SetJavaScriptEnabled")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        window.decorView.setBackgroundColor(Color.parseColor("#05070B"))

        val wv = WebView(this).apply {
            setBackgroundColor(Color.parseColor("#05070B"))
            webViewClient = WebViewClient()
            webChromeClient = WebChromeClient()
            settings.javaScriptEnabled = true
            settings.domStorageEnabled = true
            settings.mediaPlaybackRequiresUserGesture = false
            addJavascriptInterface(IntroBridge(), "AldemBridge")
            loadUrl("file:///android_asset/aldem_intro.html")
        }
        webView = wv
        setContentView(wv)
        hideSystemBars()

        handler.postDelayed(fallbackRunnable, 4600L)
    }

    private fun hideSystemBars() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.R) {
            window.setDecorFitsSystemWindows(false)
            window.insetsController?.let { controller ->
                controller.hide(WindowInsets.Type.statusBars() or WindowInsets.Type.navigationBars())
                controller.systemBarsBehavior =
                    WindowInsetsController.BEHAVIOR_SHOW_TRANSIENT_BARS_BY_SWIPE
            }
        } else {
            @Suppress("DEPRECATION")
            window.decorView.systemUiVisibility = (
                View.SYSTEM_UI_FLAG_FULLSCREEN
                    or View.SYSTEM_UI_FLAG_HIDE_NAVIGATION
                    or View.SYSTEM_UI_FLAG_IMMERSIVE_STICKY
            )
        }
    }

    private fun openMain() {
        if (hasNavigated || isFinishing || isDestroyed) return
        hasNavigated = true
        handler.removeCallbacks(fallbackRunnable)
        startActivity(Intent(this, MainActivity::class.java))
        @Suppress("DEPRECATION")
        overridePendingTransition(android.R.anim.fade_in, android.R.anim.fade_out)
        finish()
    }

    override fun onDestroy() {
        handler.removeCallbacks(fallbackRunnable)
        webView?.let {
            it.removeJavascriptInterface("AldemBridge")
            it.stopLoading()
            it.destroy()
        }
        webView = null
        super.onDestroy()
    }

    inner class IntroBridge {
        @JavascriptInterface
        fun finishIntro() {
            runOnUiThread { openMain() }
        }
    }
}

