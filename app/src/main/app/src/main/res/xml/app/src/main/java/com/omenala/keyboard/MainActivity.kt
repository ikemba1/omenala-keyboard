
package com.omenala.keyboard

import android.app.Activity
import android.os.Bundle
import android.content.Intent
import android.provider.Settings
import android.view.inputmethod.InputMethodManager
import android.content.Context
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView

class MainActivity : Activity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val layout = LinearLayout(this)
        layout.orientation = LinearLayout.VERTICAL
        layout.setPadding(40, 40, 40, 40)

        val title = TextView(this)
        title.text = "Omenala Keyboard\nOur Culture, Our Pride"
        title.textSize = 24f

        val enableButton = Button(this)
        enableButton.text = "Enable Omenala Keyboard"
        enableButton.setOnClickListener {
            startActivity(Intent(Settings.ACTION_INPUT_METHOD_SETTINGS))
        }

        val chooseButton = Button(this)
        chooseButton.text = "Choose Omenala Keyboard"
        chooseButton.setOnClickListener {
            val imm = getSystemService(Context.INPUT_METHOD_SERVICE) as InputMethodManager
            imm.showInputMethodPicker()
        }

        layout.addView(title)
        layout.addView(enableButton)
        layout.addView(chooseButton)

        setContentView(layout)
    }
}
