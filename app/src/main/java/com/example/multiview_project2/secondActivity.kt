package com.example.multiview_project2

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class SecondActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity2_main)

        val number = findViewById<EditText>(R.id.editNumber2)
        val result = findViewById<TextView>(R.id.textResult2)

        val checkButton = findViewById<Button>(R.id.buttonCheck)
        val backButton = findViewById<Button>(R.id.buttonBack)
        val thirdButton = findViewById<Button>(R.id.buttonThird2)

        checkButton.setOnClickListener {

            val n = number.text.toString().toInt()

            if(n % 2 == 0){
                result.text = "$n is Even"
            }
            else{
                result.text = "$n is Odd"
            }

        }

        backButton.setOnClickListener {

            startActivity(Intent(this, MainActivity::class.java))

        }

        thirdButton.setOnClickListener {

            startActivity(Intent(this, ThirdActivity::class.java))

        }
    }
}