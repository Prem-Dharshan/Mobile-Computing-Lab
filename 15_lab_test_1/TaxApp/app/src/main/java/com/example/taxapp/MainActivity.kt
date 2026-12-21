package com.example.taxapp

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.AdapterView
import android.widget.ArrayAdapter
import android.widget.Spinner
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        val spinnerInput = findViewById<Spinner>(R.id.spinner)
        val regimes = arrayOf("Select Regime", "Old Regime", "New Regime")
        val adapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, regimes)
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        spinnerInput.adapter = adapter

        spinnerInput.onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
            override fun onItemSelected(
                parent: AdapterView<*>,
                view: View?,
                position: Int,
                id: Long
            ) {
                val selectedRegime = parent.getItemAtPosition(position).toString()

//                // Handle the selected regime
//                when (selectedRegime) {
//                    "Old Regime" -> {
//                        // Navigate to MainActivity2
//                        val intent = Intent(this@MainActivity, MainActivity2::class.java)
//                        startActivity(intent)
//                        Toast.makeText(this@MainActivity, "Navigating to Old Regime", Toast.LENGTH_SHORT).show()
//                    }
//                    "New Regime" -> {
//                        // Navigate to MainActivity3
//                        val intent = Intent(this@MainActivity, MainActivity3::class.java)
//                        startActivity(intent)
//                        Toast.makeText(this@MainActivity, "Navigating to New Regime", Toast.LENGTH_SHORT).show()
//                    }
//                }
            }

            override fun onNothingSelected(parent: AdapterView<*>) {
            }
        }

        val submitBtn = findViewById<View>(R.id.button)
        submitBtn.setOnClickListener {
            when (spinnerInput.selectedItemPosition) {
                1 -> {
                    // Navigate to MainActivity2
                    val intent = Intent(this@MainActivity, MainActivity2::class.java)
                    startActivity(intent)
                    Toast.makeText(
                        this@MainActivity,
                        "Navigating to Old Regime",
                        Toast.LENGTH_SHORT
                    ).show()
                }

                2 -> {
                    // Navigate to MainActivity3
                    val intent = Intent(this@MainActivity, MainActivity3::class.java)
                    startActivity(intent)
                    Toast.makeText(
                        this@MainActivity,
                        "Navigating to New Regime",
                        Toast.LENGTH_SHORT
                    ).show()
                }
            }


            ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
                val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
                v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
                insets
            }
        }
    }
}