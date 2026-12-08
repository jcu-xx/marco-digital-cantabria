package com.cantabria.marcodigital

import android.annotation.SuppressLint
import android.os.Bundle
import android.view.KeyEvent
import android.view.WindowManager
import android.webkit.WebChromeClient
import android.webkit.WebSettings
import android.webkit.WebView
import android.webkit.WebViewClient
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private lateinit var webView: WebView

    @SuppressLint("SetJavaScriptEnabled")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        window.addFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON)

        webView = WebView(this)
        setContentView(webView)

        webView.settings.apply {
            javaScriptEnabled = true
            domStorageEnabled = true
            mediaPlaybackRequiresUserGesture = false
            allowFileAccess = true
            allowContentAccess = true
            allowUniversalAccessFromFileURLs = true
            allowFileAccessFromFileURLs = true
            mixedContentMode = WebSettings.MIXED_CONTENT_ALWAYS_ALLOW
        }

        webView.webChromeClient = WebChromeClient()
        webView.webViewClient = WebViewClient()
        webView.requestFocus()
        webView.loadUrl("file:///android_asset/index.html")
    }

    override fun dispatchKeyEvent(event: KeyEvent): Boolean {
        if (event.keyCode == KeyEvent.KEYCODE_BACK && event.action == KeyEvent.ACTION_DOWN) {
            return true
        }
        return super.dispatchKeyEvent(event)
    }

    private fun pauseWebAudio() {
        val script = """
            (function() {
                if (typeof window.pausarMusicaApp === 'function') {
                    window.pausarMusicaApp();
                }
                document.querySelectorAll('audio, video').forEach(function(el) {
                    try {
                        el.pause();
                    } catch (e) {}
                });
            })();
        """.trimIndent()
        webView.evaluateJavascript(script, null)
    }

    private fun resumeWebAudio() {
        val script = """
            (function() {
                if (typeof window.reanudarMusicaApp === 'function') {
                    window.reanudarMusicaApp();
                }
            })();
        """.trimIndent()
        webView.evaluateJavascript(script, null)
    }

    override fun onPause() {
        pauseWebAudio()
        super.onPause()
        webView.onPause()
        webView.pauseTimers()
    }

    override fun onResume() {
        super.onResume()
        webView.resumeTimers()
        webView.onResume()
        resumeWebAudio()
    }

    override fun onStop() {
        pauseWebAudio()
        super.onStop()
        webView.onPause()
        webView.pauseTimers()
    }

    override fun onDestroy() {
        pauseWebAudio()
        webView.stopLoading()
        webView.loadUrl("about:blank")
        webView.clearHistory()
        webView.removeAllViews()
        webView.destroy()
        super.onDestroy()
    }
}
