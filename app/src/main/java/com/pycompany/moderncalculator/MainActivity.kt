package com.pycompany.moderncalculator

import android.graphics.Color
import android.graphics.Typeface
import android.graphics.drawable.GradientDrawable
import android.os.Bundle
import android.view.View
import android.widget.LinearLayout
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import java.text.DecimalFormat

class MainActivity : AppCompatActivity() {

    private lateinit var display: TextView
    private lateinit var expression: TextView

    private var current = "0"
    private var first = 0.0
    private var operator = ""
    private var fresh = true

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        display = findViewById(R.id.display)
        expression = findViewById(R.id.expression)

        val keypad = findViewById<LinearLayout>(R.id.keypad)

        val keys = listOf(
            "AC", "±", "%", "÷",
            "7", "8", "9", "×",
            "4", "5", "6", "−",
            "1", "2", "3", "+",
            "⌫", "0", ".", "="
        )

        keys.chunked(4).forEach { rowKeys ->

            val row = LinearLayout(this)
            row.orientation = LinearLayout.HORIZONTAL

            keypad.addView(
                row,
                LinearLayout.LayoutParams(-1, 0, 1f)
            )

            rowKeys.forEach { key ->

                val button = TextView(this)

                val params = LinearLayout.LayoutParams(
                    0, -1, 1f
                )
                params.setMargins(dp(5), dp(5), dp(5), dp(5))

                button.text = key
                button.textSize = 25f
                button.gravity = android.view.Gravity.CENTER
                button.setTextColor(Color.WHITE)
                button.typeface = Typeface.DEFAULT_BOLD

                val bg = when (key) {
                    "÷", "×", "−", "+", "=" -> "#8B5CF6"
                    "AC", "±", "%", "⌫" -> "#34334D"
                    else -> "#222536"
                }

                val shape = GradientDrawable()
                shape.setColor(Color.parseColor(bg))
                shape.cornerRadius = dp(20).toFloat()

                button.background = shape

                button.setOnClickListener {
                    handleKey(key)
                }

                row.addView(button, params)
            }
        }
    }

    private fun dp(value: Int): Int {
        return (value * resources.displayMetrics.density).toInt()
    }

    private fun format(value: Double): String {
        if (!value.isFinite()) return "Error"
        return DecimalFormat("0.########").format(value)
    }

    private fun handleKey(key: String) {

        when (key) {

            "AC" -> {
                current = "0"
                first = 0.0
                operator = ""
                fresh = true
                expression.text = ""
            }

            "⌫" -> {
                current = if (current.length > 1) {
                    current.dropLast(1)
                } else "0"

                if (current == "-") current = "0"
            }

            "±" -> {
                current = format(-(current.toDoubleOrNull() ?: 0.0))
            }

            "%" -> {
                current = format((current.toDoubleOrNull() ?: 0.0) / 100)
            }

            "+", "−", "×", "÷" -> {
                if (operator.isNotEmpty() && !fresh) {
                    calculate()
                }

                first = current.toDoubleOrNull() ?: 0.0
                operator = key
                expression.text = "$current $key"
                fresh = true
            }

            "=" -> {
                if (operator.isNotEmpty()) {
                    expression.text = "$first $operator $current ="
                    calculate()
                    operator = ""
                    fresh = true
                }
            }

            "." -> {
                if (fresh || current == "Error") {
                    current = "0."
                    fresh = false
                } else if (!current.contains(".")) {
                    current += "."
                }
            }

            else -> {
                if (fresh || current == "0" || current == "Error") {
                    current = key
                    fresh = false
                } else if (current.length < 14) {
                    current += key
                }
            }
        }

        display.text = current
    }

    private fun calculate() {

        val second = current.toDoubleOrNull() ?: 0.0

        val result = when (operator) {
            "+" -> first + second
            "−" -> first - second
            "×" -> first * second
            "÷" -> if (second != 0.0) first / second else Double.NaN
            else -> second
        }

        current = format(result)
    }
}