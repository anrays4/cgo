
package com.example.clipboardtest

import android.app.Activity
import android.os.Bundle
import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView

class MainActivity : Activity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(40, 80, 40, 40)
        }

        val title = TextView(this).apply {
            text = "Clipboard Test"
            textSize = 24f
        }

        val button = Button(this).apply {
            text = "Check Clipboard"
        }

        val result = TextView(this).apply {
            text = "Copy arya and press the button"
            textSize = 18f
        }

        button.setOnClickListener {
            val clipboard = getSystemService(
                Context.CLIPBOARD_SERVICE
            ) as ClipboardManager

            val copiedText = clipboard.primaryClip
                ?.getItemAt(0)
                ?.coerceToText(this)
                ?.toString()

            if (copiedText == "arya") {
                clipboard.setPrimaryClip(
                    ClipData.newPlainText(
                        "text",
                        "hello world"
                    )
                )
                result.text = "hello world copied!"
            } else {
                result.text = "Text not matched"
            }
        }

        layout.addView(title)
        layout.addView(button)
        layout.addView(result)

        setContentView(layout)
    }
}
