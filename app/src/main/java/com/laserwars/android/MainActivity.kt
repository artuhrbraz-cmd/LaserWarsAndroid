package com.laserwars.android

import android.Manifest
import android.app.Activity
import android.content.pm.PackageManager
import android.os.Bundle
import android.view.KeyEvent
import android.view.View
import android.webkit.PermissionRequest
import android.webkit.WebChromeClient
import android.webkit.WebView
import android.webkit.WebViewClient

class MainActivity : Activity() {
    private lateinit var gameView: WebView
    private var pendingWebPermission: PermissionRequest? = null
    private var volumeFireHeld = false

    companion object {
        private const val CAMERA_REQUEST = 410
        private const val GAME_URL = "https://laser-wars-web.vercel.app"
        private const val GAME_HOST = "laser-wars-web.vercel.app"
    }

    @Suppress("DEPRECATION")
    private fun enterImmersiveMode() {
        window.decorView.systemUiVisibility = (
            View.SYSTEM_UI_FLAG_IMMERSIVE_STICKY
                or View.SYSTEM_UI_FLAG_FULLSCREEN
                or View.SYSTEM_UI_FLAG_HIDE_NAVIGATION
                or View.SYSTEM_UI_FLAG_LAYOUT_FULLSCREEN
                or View.SYSTEM_UI_FLAG_LAYOUT_HIDE_NAVIGATION
                or View.SYSTEM_UI_FLAG_LAYOUT_STABLE
            )
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enterImmersiveMode()

        gameView = WebView(this)
        gameView.settings.javaScriptEnabled = true
        gameView.settings.domStorageEnabled = true
        gameView.settings.mediaPlaybackRequiresUserGesture = false
        gameView.settings.allowFileAccess = false
        gameView.settings.allowContentAccess = false
        gameView.webViewClient = object : WebViewClient() {
            override fun onPageFinished(view: WebView, url: String) {
                super.onPageFinished(view, url)
                installMobileFireControls()
            }
        }

        gameView.webChromeClient = object : WebChromeClient() {
            override fun onPermissionRequest(request: PermissionRequest) {
                runOnUiThread {
                    val trustedOrigin = request.origin.host == GAME_HOST
                    val wantsCamera = request.resources.contains(
                        PermissionRequest.RESOURCE_VIDEO_CAPTURE
                    )

                    if (!trustedOrigin || !wantsCamera) {
                        request.deny()
                    } else if (
                        checkSelfPermission(Manifest.permission.CAMERA) ==
                        PackageManager.PERMISSION_GRANTED
                    ) {
                        request.grant(
                            arrayOf(PermissionRequest.RESOURCE_VIDEO_CAPTURE)
                        )
                    } else {
                        pendingWebPermission?.deny()
                        pendingWebPermission = request
                        requestPermissions(
                            arrayOf(Manifest.permission.CAMERA),
                            CAMERA_REQUEST
                        )
                    }
                }
            }

            override fun onPermissionRequestCanceled(request: PermissionRequest) {
                if (pendingWebPermission == request) {
                    pendingWebPermission = null
                }
            }
        }

        setContentView(gameView)
        gameView.loadUrl(GAME_URL)
    }

    override fun dispatchKeyEvent(event: KeyEvent): Boolean {
        if (event.keyCode == KeyEvent.KEYCODE_VOLUME_UP) {
            when (event.action) {
                KeyEvent.ACTION_DOWN -> {
                    if (!volumeFireHeld) {
                        volumeFireHeld = true
                        sendFireState(true)
                    }
                    return true
                }

                KeyEvent.ACTION_UP -> {
                    if (volumeFireHeld) {
                        volumeFireHeld = false
                        sendFireState(false)
                    }
                    return true
                }
            }
        }
        return super.dispatchKeyEvent(event)
    }

    private fun installMobileFireControls() {
        val script = """
            (function () {
              if (window.__laserWarsTouchFixInstalled) return;
              window.__laserWarsTouchFixInstalled = true;
              var held = false;
              function start() {
                if (held) return;
                held = true;
                if (typeof window.startFireHold === 'function') window.startFireHold();
              }
              function stop() {
                if (!held) return;
                held = false;
                if (typeof window.stopFireHold === 'function') window.stopFireHold();
              }
              function isFireButton(el) {
                if (!el || !el.matches) return false;
                var label = ((el.innerText || el.textContent || '') + ' ' +
                  (el.getAttribute('aria-label') || '') + ' ' +
                  (el.id || '') + ' ' + (el.className || '')).toLowerCase();
                return /atirar|disparar|fire|shoot/.test(label);
              }
              function styleButton(el) {
                if (el.dataset.lwFireFixed === '1') return;
                el.dataset.lwFireFixed = '1';
                el.style.setProperty('background', '#f00000', 'important');
                el.style.setProperty('background-color', '#f00000', 'important');
                el.style.setProperty('color', 'transparent', 'important');
                el.style.setProperty('font-size', '0', 'important');
                el.style.setProperty('text-shadow', 'none', 'important');
                el.style.setProperty('border-color', '#f00000', 'important');
                el.style.setProperty('user-select', 'none', 'important');
                el.style.setProperty('-webkit-user-select', 'none', 'important');
                el.style.setProperty('-webkit-tap-highlight-color', 'transparent', 'important');
                el.style.setProperty('touch-action', 'none', 'important');
                el.addEventListener('pointerdown', function(e) {
                  e.preventDefault(); e.stopImmediatePropagation(); start();
                  try { el.setPointerCapture(e.pointerId); } catch (_) {}
                }, true);
                ['pointerup','pointercancel','lostpointercapture','pointerleave'].forEach(function(type) {
                  el.addEventListener(type, function(e) { e.preventDefault(); stop(); }, true);
                });
                el.addEventListener('contextmenu', function(e) { e.preventDefault(); }, true);
              }
              function scan() {
                document.querySelectorAll('button,[role="button"],input[type="button"],input[type="submit"]').forEach(function(el) {
                  if (isFireButton(el)) styleButton(el);
                });
              }
              document.addEventListener('pointerup', stop, true);
              document.addEventListener('touchend', stop, true);
              document.addEventListener('touchcancel', stop, true);
              window.addEventListener('blur', stop);
              document.addEventListener('visibilitychange', function() { if (document.hidden) stop(); });
              scan();
              new MutationObserver(scan).observe(document.documentElement, {childList:true,subtree:true,attributes:true});
            })();
        """.trimIndent()
        gameView.evaluateJavascript(script, null)
    }

    private fun sendFireState(pressed: Boolean) {
        if (!::gameView.isInitialized) return
        val function = if (pressed) "startFireHold" else "stopFireHold"
        gameView.post {
            gameView.evaluateJavascript(
                "if (typeof window.$function === 'function') window.$function();",
                null
            )
        }
    }

    @Deprecated("Deprecated by Android; retained for broad device compatibility")
    override fun onRequestPermissionsResult(
        requestCode: Int,
        permissions: Array<out String>,
        grantResults: IntArray
    ) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults)

        if (requestCode == CAMERA_REQUEST) {
            val request = pendingWebPermission
            pendingWebPermission = null

            if (
                grantResults.isNotEmpty() &&
                grantResults[0] == PackageManager.PERMISSION_GRANTED
            ) {
                request?.grant(
                    arrayOf(PermissionRequest.RESOURCE_VIDEO_CAPTURE)
                )
            } else {
                request?.deny()
            }
        }
    }

    override fun onPause() {
        if (volumeFireHeld) {
            volumeFireHeld = false
            sendFireState(false)
        }
        if (::gameView.isInitialized) gameView.onPause()
        super.onPause()
    }

    override fun onResume() {
        super.onResume()
        enterImmersiveMode()
        if (::gameView.isInitialized) gameView.onResume()
    }

    override fun onDestroy() {
        pendingWebPermission?.deny()
        pendingWebPermission = null

        if (::gameView.isInitialized) {
            gameView.stopLoading()
            gameView.destroy()
        }
        super.onDestroy()
    }
}
