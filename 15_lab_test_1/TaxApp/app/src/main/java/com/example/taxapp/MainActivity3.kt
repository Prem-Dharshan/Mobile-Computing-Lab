package com.example.taxapp

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import kotlin.time.times

class MainActivity3 : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main3)

        val submitBtn3 = findViewById<Button>(R.id.button2)
        submitBtn3.setOnClickListener {

            val incomeText = findViewById<EditText>(R.id.newIncomeEditText)
            val income = incomeText.text.toString().toDouble()

            var taxAmt = 0.0
            var remaining = income

            if (remaining > 2400000) {
                taxAmt += (remaining - 2400000) * 0.3
                remaining = 2400000.0
            }
            if (remaining > 2000000) {
                taxAmt += (remaining - 2000000) * 0.25
                remaining = 2000000.0
            }
            if (remaining > 1600000) {
                taxAmt += (remaining - 1600000) * 0.2
                remaining = 1600000.0
            }
            if (remaining > 1200000) {
                taxAmt += (remaining - 1200000) * 0.15
                remaining = 1200000.0
            }
            if (remaining > 800000) {
                taxAmt += (remaining - 800000) * 0.1
                remaining = 800000.0
            }
            if (remaining > 400000) {
                taxAmt += (remaining - 400000) * 0.05
            }

            val taxText = findViewById<EditText>(R.id.taxText2)
            taxText.setText(taxAmt.toString())
        }

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}