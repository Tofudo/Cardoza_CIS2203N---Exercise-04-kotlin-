package com.example.cardoza_exercise04

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class CalculatorActivity : AppCompatActivity() {
    var currentInput = ""
    var firstOperand = 0.0
    var currentOperator = ""

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_calculator)

        val tvDisplay = findViewById<TextView>(R.id.tv_display)

        val digitButtons = listOf(
            R.id.btn_0, R.id.btn_1, R.id.btn_2, R.id.btn_3, R.id.btn_4,
            R.id.btn_5, R.id.btn_6, R.id.btn_7, R.id.btn_8, R.id.btn_9
        )

        digitButtons.forEach { id ->
            findViewById<Button>(id).setOnClickListener {
                val button = it as Button
                currentInput += button.text
                tvDisplay.text = currentInput
            }
        }

        val operatorButtons = mapOf(
            R.id.btn_plus to "+",
            R.id.btn_minus to "-",
            R.id.btn_mul to "*",
            R.id.btn_div to "/"
        )

        operatorButtons.forEach { (id, op) ->
            findViewById<Button>(id).setOnClickListener {
                if (currentInput.isNotEmpty()) {
                    firstOperand = currentInput.toDouble()
                    currentOperator = op
                    currentInput = ""
                    tvDisplay.text = ""
                }
            }
        }

        findViewById<Button>(R.id.btn_equal).setOnClickListener {
            if (currentInput.isNotEmpty() && currentOperator.isNotEmpty()) {
                val secondOperand = currentInput.toDouble()
                val result = performOperation(secondOperand)
                tvDisplay.text = result.toString()
                currentInput = result.toString()
                currentOperator = ""
            }
        }
    }

    fun performOperation(secondOperand: Double): Double {
        return when (currentOperator) {
            "+" -> firstOperand + secondOperand
            "-" -> firstOperand - secondOperand
            "*" -> firstOperand * secondOperand
            "/" -> if (secondOperand != 0.0) firstOperand / secondOperand else 0.0
            else -> secondOperand
        }
    }
}
