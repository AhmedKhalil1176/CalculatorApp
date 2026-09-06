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
}