package com.ahmed.calculatorapp

import android.util.StateSet.NOTHING
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel

class CalculatorViewModel : ViewModel() {
    private var firstOperand = ""
    private var currentOperation : String? = null
    private var isNewOperation = false
    var displayValue by mutableStateOf("0")
        private set

    fun onNumberClick(number : String){
        if (isNewOperation) {
            displayValue = number
            isNewOperation = false
            return
        }
        when{
            number == "." && displayValue.contains(".") -> Unit

            number == "." && displayValue == "0" -> {
                displayValue = "0."
            }
            number == "." && displayValue != "0" -> {
                displayValue += "."
            }
            number == "0" && displayValue == "0" -> Unit

            number == "0" && displayValue != "0" ->{
                displayValue += number
            }
            number != "." && number != "0" && displayValue == "0" -> {
                displayValue = number
            }
            number != "." && number != "0" && displayValue != "0" -> {
                displayValue += number
            }
            else -> {
                displayValue += number
            }
        }

        /*
        if (displayValue == "0"){
            displayValue = number
        } else{
            displayValue += number
        }

         */
    }

    fun onClearClick(){
        displayValue = "0"
        firstOperand = ""
        currentOperation = null
        isNewOperation = false
    }

    fun onBackspaceClick(){
        displayValue = if (displayValue.length > 1){
            displayValue.dropLast(1)
        } else{
            "0"
        }
    }

    private fun calculateAndDisplay(){
        val first = firstOperand.toDouble()
        val second = displayValue.toDouble()
        val result: Double = when (currentOperation) {
            "+" -> first + second
            "-" -> first - second
            "×" -> first * second
            "÷" -> first / second
            else -> 0.0
        }
        if (currentOperation == "÷" && second == 0.0) {
            displayValue = "Error"
            firstOperand = ""
            currentOperation = null
            isNewOperation = true
            return
        }
        displayValue = if (result % 1.0 == 0.0) {
            result.toInt().toString()
        } else {
            result.toString()
        }
    }

    fun onOperationClick(operation: String) {
        if (firstOperand.isNotEmpty() && currentOperation != null && !isNewOperation) {
            calculateAndDisplay()
        }
        firstOperand = displayValue
        currentOperation = operation
        isNewOperation = true
    }

    fun onEqualsClick() {
        if (firstOperand.isEmpty() || currentOperation == null) return
        calculateAndDisplay()
        firstOperand = ""
        currentOperation = null
        isNewOperation = true
    }

    fun onPercentageClick (){
        val value = displayValue.toDoubleOrNull() ?: return
        val result = value / 100.0
        displayValue = result.toString()
        isNewOperation = true
    }
}