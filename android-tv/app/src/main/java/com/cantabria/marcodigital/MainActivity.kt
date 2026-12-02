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

        // Mantiene la pantalla del televisor siempre encendida mientras la app esté abierta
        window.addFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON)

        webView = WebView(this)
        setContentView(webView)

        webView.settings.apply {
            javaScriptEnabled = true
            domStorageEnabled = true // Necesario para guardar tus favoritos en localStorage
            mediaPlaybackRequiresUserGesture = false // Permite que la música arranque sin toque previo
            allowFileAccess = true
            allowContentAccess = true
            allowUniversalAccessFromFileURLs = true
            allowFileAccessFromFileURLs = true
            mixedContentMode = WebSettings.MIXED_CONTENT_ALWAYS_ALLOW
        }

        webView.webChromeClient = WebChromeClient()
        webView.webViewClient = WebViewClient()

        // Damos foco a la vista web para que reciba las pulsaciones del mando
        webView.requestFocus()

        // Cargamos tu index.html empaquetado dentro de la app
        webView.loadUrl("file:///android_asset/index.html")
    }

    override fun dispatchKeyEvent(event: KeyEvent): Boolean {
        // Evitamos que el botón Atrás cierre la app de golpe; si prefieres cerrar con Atrás, lo ajustamos luego
        if (event.keyCode == KeyEvent.KEYCODE_BACK && event.action == KeyEvent.ACTION_DOWN) {
            return true
        }
        return super.dispatchKeyEvent(event)
    }

    private fun pauseWebAudio() {
        val script = """
            (function() {
                document.querySelectorAll('audio, video').forEach(function(el) {
                    try {
                        el.pause();
                        el.currentTime = 0;
                    } catch (e) {}
                });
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
