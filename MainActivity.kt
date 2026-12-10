
/*
 * Student: Todd Upshaw
 * Date: November 22, 2026
 * Project: Temperature Conversion App
 */

package com.toddupshaw.temperatureconversion

import android.app.Activity
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast

class MainActivity : Activity() {

    private lateinit var temperatureInput: EditText
    private lateinit var resultText: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        temperatureInput = findViewById(R.id.temperatureInput)
        resultText = findViewById(R.id.resultText)

        findViewById<Button>(R.id.fahrenheitToCelsiusButton)
            .setOnClickListener {
                convertFahrenheitToCelsius()
            }

        findViewById<Button>(R.id.celsiusToFahrenheitButton)
            .setOnClickListener {
                convertCelsiusToFahrenheit()
            }

        findViewById<Button>(R.id.clearButton)
            .setOnClickListener {
                temperatureInput.text.clear()
                resultText.text = "--"
            }
    }

    private fun getTemperature(): Double? {
        val input = temperatureInput.text.toString().trim()

        if (input.isEmpty()) {
            Toast.makeText(
                this,
                "Please enter a temperature.",
                Toast.LENGTH_SHORT
            ).show()
            return null
        }

        val temperature = input.toDoubleOrNull()

        if (temperature == null) {
            Toast.makeText(
                this,
                "Please enter a valid number.",
                Toast.LENGTH_SHORT
            ).show()
            return null
        }

        return temperature
    }

    private fun convertFahrenheitToCelsius() {
        val fahrenheit = getTemperature() ?: return

        if (fahrenheit < -100 || fahrenheit > 250) {
            Toast.makeText(
                this,
                "Enter Fahrenheit between -100 and 250.",
                Toast.LENGTH_LONG
            ).show()
            return
        }

        val celsius = (fahrenheit - 32) * 5.0 / 9.0

        resultText.text = getString(
            R.string.conversion_result,
            celsius,
            "°C"
        )
    }

    private fun convertCelsiusToFahrenheit() {
        val celsius = getTemperature() ?: return

        if (celsius < -75 || celsius > 125) {
            Toast.makeText(
                this,
                "Enter Celsius between -75 and 125.",
                Toast.LENGTH_LONG
            ).show()
            return
        }

        val fahrenheit = (celsius * 9.0 / 5.0) + 32

        resultText.text = getString(
            R.string.conversion_result,
            fahrenheit,
            "°F"
        )
    }
}
