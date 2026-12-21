package com.example.temp_converter

import android.annotation.SuppressLint
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    @SuppressLint("MissingInflatedId")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        val farF = findViewById<EditText>(R.id.editTextText)
        val button = findViewById<Button>(R.id.button)
        val celF = findViewById<EditText>(R.id.editTextText2)


        button.setOnClickListener(){
            val far = farF.text.toString()
            val cel = celF.text.toString()
            if (far.isNotEmpty()){
                val celF.text = far.toDouble() + 10
            }
            if (){

            }
            else{
                Toast.makeText(this, "olungaana value ah enter panra venna", Toast.LENGTH_SHORT).show()
            }

        }



        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}