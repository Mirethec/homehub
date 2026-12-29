package com.example.nesthubtablet

import android.app.Activity
import android.graphics.Color
import android.graphics.Typeface
import android.graphics.drawable.GradientDrawable
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.view.Gravity
import android.view.View
import android.view.WindowManager
import android.widget.LinearLayout
import android.widget.TextView
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class MainActivity : Activity() {
    private val handler = Handler(Looper.getMainLooper())
    private lateinit var root: LinearLayout
    private lateinit var clock: TextView
    private lateinit var date: TextView
    private lateinit var greeting: TextView
    private var dark = true

    private val ticker = object : Runnable {
        override fun run() {
            val now = Date()
            clock.text = SimpleDateFormat("HH:mm", Locale.getDefault()).format(now)
            date.text = SimpleDateFormat("EEEE, d MMMM", Locale.getDefault()).format(now)
            val hour = java.util.Calendar.getInstance().get(java.util.Calendar.HOUR_OF_DAY)
            greeting.text = when (hour) {
                in 5..11 -> "Good morning"
                in 12..17 -> "Good afternoon"
                in 18..21 -> "Good evening"
                else -> "Good night"
            }
            handler.postDelayed(this, 1000)
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        window.addFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON)
        applyImmersive()
        buildDashboard()
        handler.post(ticker)
    }

    private fun applyImmersive() {
        window.decorView.systemUiVisibility = (View.SYSTEM_UI_FLAG_FULLSCREEN
                or View.SYSTEM_UI_FLAG_HIDE_NAVIGATION
                or View.SYSTEM_UI_FLAG_IMMERSIVE_STICKY
                or View.SYSTEM_UI_FLAG_LAYOUT_STABLE
                or View.SYSTEM_UI_FLAG_LAYOUT_FULLSCREEN
                or View.SYSTEM_UI_FLAG_LAYOUT_HIDE_NAVIGATION)
    }

    private fun buildDashboard() {
        val bg = if (dark) Color.rgb(16, 24, 32) else Color.rgb(238, 242, 245)
        val fg = if (dark) Color.WHITE else Color.rgb(25, 35, 45)
        root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            setPadding(dp(28), dp(24), dp(28), dp(24))
            setBackgroundColor(bg)
        }

        val top = LinearLayout(this).apply { orientation = LinearLayout.HORIZONTAL; gravity = Gravity.CENTER_VERTICAL }
        val left = LinearLayout(this).apply { orientation = LinearLayout.VERTICAL; layoutParams = LinearLayout.LayoutParams(0, -2, 1f) }
        greeting = text("Good morning", 22f, fg, false)
        clock = text("08:30", 76f, fg, true)
        date = text("Monday, 1 January", 18f, if (dark) 0xFFB8C3CC.toInt() else 0xFF596875.toInt(), false)
        left.addView(greeting)
        left.addView(clock)
        left.addView(date)
        top.addView(left)
        val theme = text("☼", 32f, fg, true).apply {
            gravity = Gravity.CENTER
            setPadding(dp(16), dp(8), dp(16), dp(8))
            setOnClickListener { dark = !dark; buildDashboard() }
        }
        top.addView(theme)
        root.addView(top)

        val spacer = View(this)
        root.addView(spacer, LinearLayout.LayoutParams(1, 0, 0.65f))

        val row1 = LinearLayout(this).apply { orientation = LinearLayout.HORIZONTAL }
        row1.addView(tile("WEATHER", "☀", "Weather information\nNot connected yet", fg), weighted())
        row1.addView(tile("YOUR HOME", "⌂", "Smart home controls\nComing soon", fg), weighted())
        root.addView(row1)

        val row2 = LinearLayout(this).apply { orientation = LinearLayout.HORIZONTAL }
        row2.addView(tile("NOW PLAYING", "♫", "Nothing playing\nMusic service not connected", fg), weighted())
        row2.addView(tile("PHOTO FRAME", "▧", "Your memories\nSlideshow coming soon", fg), weighted())
        root.addView(row2)
        setContentView(root)
    }

    private fun weighted() = LinearLayout.LayoutParams(0, dp(150), 1f).apply {
        setMargins(dp(7), dp(7), dp(7), dp(7))
    }

    private fun tile(title: String, symbol: String, detail: String, fg: Int): LinearLayout {
        val card = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER_VERTICAL
            setPadding(dp(20), dp(14), dp(20), dp(14))
            background = GradientDrawable().apply {
                setColor(if (dark) Color.rgb(34, 47, 59) else Color.WHITE)
                cornerRadius = dp(20).toFloat()
            }
        }
        card.addView(text(title, 12f, if (dark) 0xFF9EAFBC.toInt() else 0xFF63717D.toInt(), true))
        card.addView(text(symbol, 30f, fg, true))
        card.addView(text(detail, 14f, if (dark) 0xFFD4DCE2.toInt() else 0xFF45535E.toInt(), false))
        return card
    }

    private fun text(value: String, size: Float, color: Int, bold: Boolean) =
        TextView(this).apply {
            text = value
            textSize = size
            setTextColor(color)
            typeface = if (bold) Typeface.create("sans-serif", Typeface.BOLD) else Typeface.create("sans-serif", Typeface.NORMAL)
            includeFontPadding = true
        }

    private fun dp(value: Int): Int = (value * resources.displayMetrics.density).toInt()

    override fun onWindowFocusChanged(hasFocus: Boolean) {
        super.onWindowFocusChanged(hasFocus)
        if (hasFocus) applyImmersive()
    }

    override fun onDestroy() {
        handler.removeCallbacks(ticker)
        super.onDestroy()
    }
}
