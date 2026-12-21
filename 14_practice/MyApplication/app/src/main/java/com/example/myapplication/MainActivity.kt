package com.example.myapplication

import android.content.Intent
import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.EditText
import android.widget.Spinner
import android.widget.TextView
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
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        val spinner: Spinner = findViewById(R.id.spinner)
        val options = resources.getStringArray(R.array.spinner_options)
        val adapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, options)
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        spinner.adapter = adapter

        val num1EditText = findViewById<EditText>(R.id.editTextText) // First number input
        val num2EditText = findViewById<EditText>(R.id.editTextText2) // Second number input
        val resultTextView = findViewById<TextView>(R.id.textView7) // Result display
        val multiplyButton = findViewById<Button>(R.id.button) // Multiply button
        val btn2=findViewById<Button>(R.id.btn2)
        // Button Click Listener for Multiplication
        multiplyButton.setOnClickListener {
            val num1Str = num1EditText.text.toString().trim()
            val num2Str = num2EditText.text.toString().trim()

            if (num1Str.isEmpty() || num2Str.isEmpty()) {
                Toast.makeText(this, "Please enter both numbers", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val num1 = num1Str.toInt()
            val num2 = num2Str.toInt()

            if (num1 == null || num2 == null) {
                Toast.makeText(this, "Invalid input. Enter valid numbers.", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val result = num1 - num2
            resultTextView.text ="       $result"
        }
        val result1=resultTextView.text.toString()
        val result=result1
        val type1 = spinner.selectedItem.toString()
        btn2.setOnClickListener {
            var cost=0
            if(type1=="Domestic")
            {
                if(result.toInt()<=100)
                {
                    cost=0
                }
                if(result.toInt()>100 && result.toInt()<=200)
                    cost=5*(result.toInt()-100)
                if(result.toInt()>200 && result.toInt()<=300)
                    cost=10*(result.toInt()-200)+500
                if(result.toInt()>300)
                    cost=30*(result.toInt()-300)+1500
            }
            if(type1=="Commercial")
            {
                if(result.toInt()<=100)
                {
                    cost=10
                }
                if(result.toInt()>100 && result.toInt()<=200)
                    cost=15*(result.toInt()-100)+100
                if(result.toInt()>200 && result.toInt()<=300)
                    cost=20*(result.toInt()-200)+300
                if(result.toInt()>300)
                    cost=30*(result.toInt()-300)+600

            }
                val result1=cost.toString()
                //Display in next activity
               // val intent= Intent(this,MainActivity2::class.java).apply {
               //     putExtra("result", result1)
                //}
                //startActivity(intent)
            //display
            val relutview1=findViewById<TextView>(R.id.textView8)
            relutview1.text="Rs. $result1"

        }

    }
}