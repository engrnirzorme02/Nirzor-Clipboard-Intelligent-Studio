package com.example.service

import android.annotation.SuppressLint
import android.app.Notification
import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.PendingIntent
import android.app.Service
import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import android.content.Intent
import android.content.pm.ServiceInfo
import android.graphics.PixelFormat
import android.os.Build
import android.os.Handler
import android.os.IBinder
import android.os.Looper
import android.provider.Settings
import android.view.Gravity
import android.view.MotionEvent
import android.view.WindowManager
import android.widget.TextView
import androidx.core.app.NotificationCompat
import com.example.MainActivity
import com.example.R
import com.example.speech.SpeechEngine

class FloatingBubbleService : Service() {
  companion object {
    const val CHANNEL_ID = "nirzor_floating_bubble"
    const val NOTIFICATION_ID = 4401
    const val ACTION_START = "com.example.action.START_FLOATING_BUBBLE"
    const val ACTION_STOP = "com.example.action.STOP_FLOATING_BUBBLE"

    fun start(context: Context) {
      val intent = Intent(context, FloatingBubbleService::class.java).setAction(ACTION_START)
      if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
        context.startForegroundService(intent)
      } else {
        context.startService(intent)
      }
    }

    fun stop(context: Context) {
      context.startService(Intent(context, FloatingBubbleService::class.java).setAction(ACTION_STOP))
    }
  }

  private var windowManager: WindowManager? = null
  private var bubble: TextView? = null
  private var speechEngine: SpeechEngine? = null
  private var isListening = false
  private val handler = Handler(Looper.getMainLooper())

  override fun onBind(intent: Intent?): IBinder? = null

  override fun onCreate() {
    super.onCreate()
    windowManager = getSystemService(WINDOW_SERVICE) as WindowManager
    speechEngine = SpeechEngine(this)
    createNotificationChannel()
  }

  override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
    if (intent?.action == ACTION_STOP) {
      stopForeground(STOP_FOREGROUND_REMOVE)
      stopSelf()
      return START_NOT_STICKY
    }

    val notification = createNotification()
    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
      startForeground(
        NOTIFICATION_ID,
        notification,
        ServiceInfo.FOREGROUND_SERVICE_TYPE_MICROPHONE
      )
    } else {
      startForeground(NOTIFICATION_ID, notification)
    }

    if (Settings.canDrawOverlays(this)) {
      showBubble()
    } else {
      stopForeground(STOP_FOREGROUND_REMOVE)
      stopSelf()
    }
    return START_STICKY
  }

  private fun createNotificationChannel() {
    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
      val manager = getSystemService(NotificationManager::class.java)
      manager.createNotificationChannel(
        NotificationChannel(
          CHANNEL_ID,
          "NIRZOR Floating Bubble",
          NotificationManager.IMPORTANCE_LOW
        ).apply { description = "Keeps the user-enabled floating voice action available" }
      )
    }
  }

  private fun createNotification(): Notification {
    val openIntent = PendingIntent.getActivity(
      this,
      0,
      Intent(this, MainActivity::class.java).apply {
        flags = Intent.FLAG_ACTIVITY_SINGLE_TOP or Intent.FLAG_ACTIVITY_CLEAR_TOP
      },
      PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
    )
    val stopIntent = PendingIntent.getService(
      this,
      1,
      Intent(this, FloatingBubbleService::class.java).setAction(ACTION_STOP),
      PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
    )
    return NotificationCompat.Builder(this, CHANNEL_ID)
      .setSmallIcon(android.R.drawable.ic_btn_speak_now)
      .setContentTitle("NIRZOR floating action")
      .setContentText("Tap the bubble to dictate text")
      .setContentIntent(openIntent)
      .addAction(android.R.drawable.ic_menu_close_clear_cancel, "Stop", stopIntent)
      .setOngoing(true)
      .setPriority(NotificationCompat.PRIORITY_LOW)
      .build()
  }

  @SuppressLint("ClickableViewAccessibility")
  private fun showBubble() {
    if (bubble != null) return
    val size = (56 * resources.displayMetrics.density).toInt()
    val view = TextView(this).apply {
      text = "N"
      textSize = 18f
      gravity = Gravity.CENTER
      setTextColor(android.graphics.Color.WHITE)
      setBackgroundResource(android.R.drawable.presence_online)
      setPadding(0, 0, 0, 0)
    }
    val type = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
      WindowManager.LayoutParams.TYPE_APPLICATION_OVERLAY
    } else {
      @Suppress("DEPRECATION")
      WindowManager.LayoutParams.TYPE_PHONE
    }
    val params = WindowManager.LayoutParams(
      size,
      size,
      type,
      WindowManager.LayoutParams.FLAG_NOT_FOCUSABLE,
      PixelFormat.TRANSLUCENT
    ).apply {
      gravity = Gravity.TOP or Gravity.END
      x = (12 * resources.displayMetrics.density).toInt()
      y = (120 * resources.displayMetrics.density).toInt()
    }

    var initialX = 0
    var initialY = 0
    var touchX = 0f
    var touchY = 0f
    view.setOnTouchListener { _, event ->
      when (event.action) {
        MotionEvent.ACTION_DOWN -> {
          initialX = params.x
          initialY = params.y
          touchX = event.rawX
          touchY = event.rawY
          true
        }
        MotionEvent.ACTION_MOVE -> {
          params.x = initialX - (event.rawX - touchX).toInt()
          params.y = initialY + (event.rawY - touchY).toInt()
          windowManager?.updateViewLayout(view, params)
          true
        }
        MotionEvent.ACTION_UP -> {
          if (kotlin.math.abs(event.rawX - touchX) < 12 &&
            kotlin.math.abs(event.rawY - touchY) < 12
          ) {
            toggleListening(view)
          }
          true
        }
        else -> false
      }
    }
    bubble = view
    windowManager?.addView(view, params)
  }

  private fun toggleListening(view: TextView) {
    if (isListening) {
      speechEngine?.stop()
      isListening = false
      view.text = "N"
      return
    }
    if (speechEngine?.isAvailable() != true) {
      view.text = "!"
      handler.postDelayed({ view.text = "N" }, 1500)
      return
    }
    isListening = true
    view.text = "..."
    speechEngine?.start(
      languageTag = java.util.Locale.getDefault().toLanguageTag(),
      onPartial = { partial -> view.text = if (partial.length > 3) "..." else "N" },
      onResult = { text ->
        val clipboard = getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager
        clipboard.setPrimaryClip(ClipData.newPlainText("NIRZOR dictated text", text))
        view.text = "✓"
        isListening = false
        handler.postDelayed({ view.text = "N" }, 1500)
      },
      onError = {
        view.text = "!"
        isListening = false
        handler.postDelayed({ view.text = "N" }, 1500)
      }
    )
  }

  override fun onDestroy() {
    speechEngine?.stop()
    bubble?.let { windowManager?.removeView(it) }
    bubble = null
    super.onDestroy()
  }
}
