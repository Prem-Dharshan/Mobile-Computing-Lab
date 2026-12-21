package com.example.taxapp

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity2 : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main2)

        val submitBtn1 = findViewById<Button>(R.id.button1)
        submitBtn1.setOnClickListener {

            val incomeText = findViewById<EditText>(R.id.income)
            val income = incomeText.text.toString().toDouble()

            val stdDeductionText = findViewById<EditText>(R.id.stdDeduction)
            val stdDeduction = stdDeductionText.text.toString().toDouble()

            val houseIncomeText = findViewById<EditText>(R.id.houseIncome)
            val houseIncome = houseIncomeText.text.toString().toDouble()

            val otherIncomeText = findViewById<EditText>(R.id.otherIncome)
            val otherIncome = otherIncomeText.text.toString().toDouble()

            val deduction80CText = findViewById<EditText>(R.id.editTextNumberDecimal4)
            val deduction80C = deduction80CText.text.toString().toDouble()

            val deduction80DText = findViewById<EditText>(R.id.deduction80D)
            val deduction80D = deduction80DText.text.toString().toDouble()

            var taxableAmt = income - stdDeduction + houseIncome + otherIncome - deduction80C - deduction80D

            if (taxableAmt < 300000){
                taxableAmt *= 0.0
            }
            else if (taxableAmt > 300000 && taxableAmt < 600000){
                taxableAmt *= 0.05
            }
            else if (taxableAmt > 600000 && taxableAmt < 900000){
                taxableAmt *= 0.1
            }
            else if (taxableAmt > 900000 && taxableAmt < 1200000){
                taxableAmt *= 0.15
            }
            else if (taxableAmt > 1200000 && taxableAmt < 1500000){
                taxableAmt *= 0.2
            }
            else {
                taxableAmt *= 0.3
            }

            val taxText = findViewById<EditText>(R.id.taxText1)
            taxText.setText(taxableAmt.toString())
        }



        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}