package com.example.multiview_project2

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class ThirdActivity : AppCompatActivity() {

    private lateinit var result: TextView

    private var currentInput = ""
    private var firstNumber = 0.0
    private var operator = ""

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity3_main)

        result = findViewById(R.id.textResult3)

        val buttonIds = listOf(
            R.id.btn0, R.id.btn1, R.id.btn2,
            R.id.btn3, R.id.btn4, R.id.btn5,
            R.id.btn6, R.id.btn7, R.id.btn8,
            R.id.btn9
        )

        for(id in buttonIds){

            findViewById<Button>(id).setOnClickListener {

                val btn = findViewById<Button>(id)

                currentInput += btn.text.toString()

                result.text = currentInput
            }
        }

        findViewById<Button>(R.id.btnAdd).setOnClickListener {
            setOperator("+")
        }

        findViewById<Button>(R.id.btnSub).setOnClickListener {
            setOperator("-")
        }

        findViewById<Button>(R.id.btnMul).setOnClickListener {
            setOperator("*")
        }

        findViewById<Button>(R.id.btnDivide).setOnClickListener {
            setOperator("/")
        }

        findViewById<Button>(R.id.btnEqual).setOnClickListener {

            val secondNumber = currentInput.toDouble()

            val answer = when(operator){

                "+" -> firstNumber + secondNumber
                "-" -> firstNumber - secondNumber
                "*" -> firstNumber * secondNumber
                "/" -> firstNumber / secondNumber

                else -> 0.0
            }

            result.text = "$firstNumber $operator $secondNumber = $answer"

            currentInput = answer.toString()
        }

        findViewById<Button>(R.id.btnAC).setOnClickListener {

            currentInput = ""
            firstNumber = 0.0
            operator = ""

            result.text = "0"
        }

        findViewById<Button>(R.id.btnMain).setOnClickListener {

            startActivity(Intent(this, MainActivity::class.java))

        }

        findViewById<Button>(R.id.btnSecond).setOnClickListener {

            startActivity(Intent(this, SecondActivity::class.java))

        }
    }

    private fun setOperator(op: String){

        firstNumber = currentInput.toDouble()

        operator = op

        currentInput = ""

        result.text = "$firstNumber $operator"
    }
}