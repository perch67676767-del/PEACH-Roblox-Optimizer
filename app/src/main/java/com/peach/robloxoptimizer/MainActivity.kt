package com.peach.robloxoptimizer

import android.app.Activity
import android.os.Bundle
import android.content.Intent
import android.net.Uri
import android.provider.Settings
import android.app.ActivityManager
import android.content.Context
import android.graphics.Color
import android.view.Gravity
import android.view.View
import android.widget.*

class MainActivity : Activity() {

    private val bg = Color.rgb(12, 14, 18)
    private val green = Color.rgb(70, 220, 140)
    private val white = Color.WHITE

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(24, 30, 24, 24)
            setBackgroundColor(bg)
        }

        val title = TextView(this).apply {
            text = "PEACH"
            textSize = 32f
            setTextColor(green)
            gravity = Gravity.CENTER
        }

        val subtitle = TextView(this).apply {
            text = "ROBLOX OPTIMIZER"
            textSize = 14f
            setTextColor(white)
            gravity = Gravity.CENTER
        }

        val ram = TextView(this).apply {
            textSize = 17f
            setTextColor(white)
            gravity = Gravity.CENTER
            setPadding(0, 35, 0, 35)
            text = getRamInfo()
        }

        val launch = Button(this).apply {
            text = "OPEN ROBLOX"
            setOnClickListener { openRoblox() }
        }

        val settings = Button(this).apply {
            text = "BATTERY SETTINGS"
            setOnClickListener {
                startActivity(Intent(Settings.ACTION_BATTERY_SAVER_SETTINGS))
            }
        }

        val refresh = Button(this).apply {
            text = "REFRESH RAM"
            setOnClickListener {
                ram.text = getRamInfo()
            }
        }

        root.addView(title)
        root.addView(subtitle)
        root.addView(ram)
        root.addView(launch)
        root.addView(refresh)
        root.addView(settings)

        setContentView(root)
    }

    private fun getRamInfo(): String {
        val manager =
            getSystemService(Context.ACTIVITY_SERVICE) as ActivityManager

        val info = ActivityManager.MemoryInfo()
        manager.getMemoryInfo(info)

        val free = info.availMem / (1024 * 1024)
        val total = info.totalMem / (1024 * 1024)

        return "Available RAM: ${free} MB\nTotal RAM: ${total} MB"
    }

    private fun openRoblox() {
        val intent = packageManager
            .getLaunchIntentForPackage("com.roblox.client")

        if (intent != null) {
            startActivity(intent)
        } else {
            Toast.makeText(
                this,
                "Roblox not found",
                Toast.LENGTH_SHORT
            ).show()

            startActivity(
                Intent(
                    Intent.ACTION_VIEW,
                    Uri.parse("https://play.google.com/store/apps/details?id=com.roblox.client")
                )
            )
        }
    }
}
