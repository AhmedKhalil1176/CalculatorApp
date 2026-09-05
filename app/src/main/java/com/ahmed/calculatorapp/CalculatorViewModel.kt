package com.ahmed.calculatorapp

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel

class CalculatorViewModel : ViewModel() {
    var displayValue by mutableStateOf("0")
        private set

    fun onNumberClick(number : String){
        if (displayValue == "0"){
            displayValue = number
        } else{
            displayValue += number
        }
    }
}