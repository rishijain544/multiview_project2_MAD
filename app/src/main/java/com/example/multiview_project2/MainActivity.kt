package com.example.multiview_project2

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val number = findViewById<EditText>(R.id.editNumber)
        val result = findViewById<TextView>(R.id.textResult)

        val factorialButton = findViewById<Button>(R.id.buttonFactorial)
        val nextButton = findViewById<Button>(R.id.buttonNext)
        val thirdButton = findViewById<Button>(R.id.buttonThird)

        factorialButton.setOnClickListener {

            val n = number.text.toString().toInt()

            var fact = 1

            for(i in 1..n){
                fact *= i
            }

            result.text = "Factorial = $fact"
        }

        nextButton.setOnClickListener {

            val intent = Intent(this, SecondActivity::class.java)
            startActivity(intent)

        }

        thirdButton.setOnClickListener {

            val intent = Intent(this, ThirdActivity::class.java)
            startActivity(intent)

        }
    }
}