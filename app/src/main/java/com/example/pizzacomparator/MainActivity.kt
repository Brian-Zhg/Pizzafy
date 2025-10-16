package com.example.pizzacomparator

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import android.widget.EditText
import android.widget.Button
import android.widget.TextView
import android.widget.Spinner
import android.widget.ArrayAdapter
import kotlin.math.*
class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)

            val number1 = findViewById<EditText>(R.id.et_simple)
            val number2 = findViewById<EditText>(R.id.et_simple1)
            val calcButton = findViewById<Button>(R.id.pizzaButton)
            val resultText = findViewById<TextView>(R.id.result)
            val spinner = findViewById<Spinner>(R.id.mySpinner)
            val numbers = (1..5).map { it.toString() } // 1,2,3,4,5
            val adapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, numbers)
            adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
            spinner.adapter = adapter

            calcButton.setOnClickListener {
                // 1️⃣ Get text input and convert to Double (safe)
                val num1 = number1.text.toString().toDoubleOrNull()
                val num2 = number2.text.toString().toDoubleOrNull()
                val selectedItem = spinner.selectedItem
                val numZas = selectedItem.toString().toDouble()


                if (num1 == null || num2 == null) {
                    resultText.text = "Please enter valid numbers!"
                    return@setOnClickListener
                }

                if (num1 < num2 ) {
                    resultText.text = "Put larger number in the first slot"
                    return@setOnClickListener
                }
                val total1 = (3.14*(num1/2).pow(2))
                val total2 = numZas*(3.14*(num2/2).pow(2))

                if(num1 == num2){resultText.text = "Result:These pizzas are the same size, you silly goose"}
                if(total1 > total2)
                {
                    val ratio = total1/total2
                    val ratioFormatted = String.format("%.2f", ratio)
                    resultText.text = "Pizza 1 is $ratioFormatted x bigger"
                }
                if(num1 < num2)
                {
                    val ratio = total2/total1
                    val ratioFormatted = String.format("%.2f", ratio)
                    resultText.text = "Pizza 2 is $ratioFormatted x bigger"
                }

            }
            insets
        }
    }
}