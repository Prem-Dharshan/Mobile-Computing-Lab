package com.example.allinone

import android.os.Bundle
import android.view.View
import android.widget.AdapterView
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.RadioButton
import android.widget.RadioGroup
import android.widget.Spinner
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity(), AdapterView.OnItemSelectedListener {

    private lateinit var occupationSpinner: Spinner
    private val occupationItems: Array<String> = arrayOf("Select an option", "Engineer", "Doctor", "Artist", "Teacher", "Developer")

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        occupationSpinner = findViewById(R.id.spinner)
        val occupationAdapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, occupationItems)
        occupationAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        occupationSpinner.adapter = occupationAdapter
        occupationSpinner.setSelection(0) // This sets the default selection to "Select an option"
        occupationSpinner.onItemSelectedListener = this

        val genderGroup = findViewById<RadioGroup>(R.id.genderGroup)
        val submitButton = findViewById<Button>(R.id.button)

        submitButton.setOnClickListener {

            val selectedId = genderGroup.checkedRadioButtonId

            if (selectedId != -1) {
                val selectedRadioBtn = findViewById<RadioButton>(selectedId)
                Toast.makeText(this, "Selected: ${selectedRadioBtn.text}", Toast.LENGTH_SHORT).show()
            }
            else {
                Toast.makeText(this, "Please select an option", Toast.LENGTH_SHORT).show()
            }
        }

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }

    override fun onItemSelected(parent: AdapterView<*>, view: View, position: Int, id: Long) {
        if (position == 0) {
            Toast.makeText(this, "Please select a valid option", Toast.LENGTH_SHORT).show()
            return
        }

        val selectedItem = parent.getItemAtPosition(position).toString()
        Toast.makeText(this, "Selected: $selectedItem", Toast.LENGTH_SHORT).show()
    }

    override fun onNothingSelected(parent: AdapterView<*>?) {
        // Optional: Handle case when nothing is selected if needed
    }
}
