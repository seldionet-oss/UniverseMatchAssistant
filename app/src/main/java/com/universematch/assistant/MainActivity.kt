
package com.universematch.assistant

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.view.Gravity
import android.widget.*

class MainActivity : Activity() {

    private lateinit var status: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            setPadding(24, 30, 24, 30)
            setBackgroundColor(Color.rgb(18, 22, 35))
        }

        fun addText(value: String, size: Float) {
            layout.addView(TextView(this).apply {
                text = value
                textSize = size
                setTextColor(Color.WHITE)
                gravity = Gravity.CENTER
                setPadding(8, 12, 8, 12)
            })
        }

        fun addButton(value: String, action: () -> Unit) {
            layout.addView(Button(this).apply {
                text = value
                setOnClickListener { action() }
            })
        }

        addText("UNIVERSE MATCH", 25f)
        addText("ASSISTANT", 16f)

        status = TextView(this).apply {
            text = "Status: STOPPED"
            textSize = 18f
            gravity = Gravity.CENTER
            setTextColor(Color.GREEN)
            setPadding(10, 25, 10, 25)
        }

        layout.addView(status)

        addButton("START") {
            status.text = "Status: STARTED"
        }

        addButton("PAUSE") {
            status.text = "Status: PAUSED"
        }

        addButton("STOP") {
            status.text = "Status: STOPPED"
        }

        addButton("AUTO TAP") {
            status.text = "Auto Tap: Belum diaktifkan"
        }

        addButton("AUTO CLAIM") {
            status.text = "Claim: Menunggu tindakan manual"
        }

        addButton("WITHDRAW MANUAL") {
            status.text = "Silakan lakukan Withdraw secara manual di game"
        }

        setContentView(layout)
    }
}
