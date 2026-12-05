
package com.jarvis.ai

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.view.Gravity
import android.widget.TextView
import android.widget.LinearLayout

class MainActivity : Activity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val layout = LinearLayout(this)
        layout.orientation = LinearLayout.VERTICAL
        layout.gravity = Gravity.CENTER
        layout.setBackgroundColor(Color.rgb(5, 12, 28))
        layout.setPadding(30, 30, 30, 30)

        val title = TextView(this)
        title.text = "J.A.R.V.I.S."
        title.textSize = 36f
        title.setTextColor(Color.CYAN)
        title.gravity = Gravity.CENTER

        val status = TextView(this)
        status.text = "\nYOUR PERSONAL AI ASSISTANT\n\nHello! I am JARVIS.\n\nVoice system coming soon."
        status.textSize = 18f
        status.setTextColor(Color.WHITE)
        status.gravity = Gravity.CENTER

        layout.addView(title)
        layout.addView(status)

        setContentView(layout)
    }
}
