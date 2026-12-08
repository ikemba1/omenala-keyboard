package com.omenala.keyboard

import android.inputmethodservice.InputMethodService
import android.graphics.Color
import android.view.View
import android.widget.Button
import android.widget.LinearLayout

class OmenalaKeyboardService : InputMethodService() {

    override fun onCreateInputView(): View {
        val keyboard = LinearLayout(this)
        keyboard.orientation = LinearLayout.VERTICAL
        keyboard.setBackgroundColor(Color.LTGRAY)
        keyboard.setPadding(4, 4, 4, 4)

        val rows = listOf(
            listOf("Q","W","E","R","T","Y","U","I","O","P"),
            listOf("A","S","D","F","G","H","J","K","L"),
            listOf("Z","X","C","V","B","N","M"),
            listOf("Space","⌫","Enter")
        )

        for (row in rows) {
            val rowLayout = LinearLayout(this)
            rowLayout.orientation = LinearLayout.HORIZONTAL

            for (key in row) {
                val button = Button(this)
                button.text = key
                button.textSize = 14f

                button.setOnClickListener {
                    val input = currentInputConnection
                    when (key) {
                        "Space" -> input?.commitText(" ", 1)
                        "⌫" -> input?.deleteSurroundingText(1, 0)
                        "Enter" -> input?.commitText("\n", 1)
                        else -> input?.commitText(key, 1)
                    }
                }

                rowLayout.addView(
                    button,
                    LinearLayout.LayoutParams(
                        0,
                        55,
                        1f
                    )
                )
            }

            keyboard.addView(rowLayout)
        }

        return keyboard
    }
}
