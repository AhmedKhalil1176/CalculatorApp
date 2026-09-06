package com.ahmed.calculatorapp

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import com.ahmed.calculatorapp.ui.theme.CalculatorAppTheme


@Composable
fun ButtonGrid (
    onNumberClick: (String) -> Unit = {},
    onClearClick: () -> Unit = {},
    onBackspaceClick: () -> Unit = {},
    onOperationClick: (String) -> Unit = {},
    onEqualsClick: () -> Unit = {},
    onPercentageClick: () -> Unit = {}
){
    Column {
        Row{
            CalculatorButton(
                text ="AC",
                onClick = {onClearClick()},
                modifier =  Modifier.weight(1f),
                containerColor = Color(0xFF616161)
            )
            CalculatorButton(
                text ="⌫",
                onClick = {onBackspaceClick()},
                modifier =  Modifier.weight(1f),
                containerColor = Color(0xFF616161)
            )
            CalculatorButton(
                text ="%",
                onClick = {onPercentageClick()},
                modifier =  Modifier.weight(1f),
                containerColor = Color(0xFFDADADA)
            )
            CalculatorButton(
                text ="÷",
                onClick = { onOperationClick("÷")},
                modifier =  Modifier.weight(1f),
                containerColor = Color(0xFFFF9800)
            )
        }
        Row{
            CalculatorButton(
                text ="7",
                onClick = { onNumberClick("7")},
                modifier =  Modifier.weight(1f),
                containerColor = Color(0xFFDADADA)
            )
            CalculatorButton(
                text ="8",
                onClick = {onNumberClick("8")},
                modifier =  Modifier.weight(1f),
                containerColor = Color(0xFFDADADA)
            )
            CalculatorButton(
                text ="9",
                onClick = {onNumberClick("9")},
                modifier =  Modifier.weight(1f),
                containerColor = Color(0xFFDADADA)
            )
            CalculatorButton(
                text ="×",
                onClick = {onOperationClick("×")},
                modifier =  Modifier.weight(1f),
                containerColor = Color(0xFFFF9800)
            )
        }
        Row{
            CalculatorButton(
                text ="4",
                onClick = {onNumberClick("4")},
                modifier =  Modifier.weight(1f),
                containerColor = Color(0xFFDADADA)
            )
            CalculatorButton(
                text ="5",
                onClick = {onNumberClick("5")},
                modifier =  Modifier.weight(1f),
                containerColor = Color(0xFFDADADA)
            )
            CalculatorButton(
                text ="6",
                onClick = {onNumberClick("6")},
                modifier =  Modifier.weight(1f),
                containerColor = Color(0xFFDADADA)
            )
            CalculatorButton(
                text ="-",
                onClick = {onOperationClick("-")},
                modifier =  Modifier.weight(1f),
                containerColor = Color(0xFFFF9800)
            )
        }
        Row{
            CalculatorButton(
                text ="1",
                onClick = {onNumberClick("1")},
                modifier =  Modifier.weight(1f),
                containerColor = Color(0xFFDADADA)
            )
            CalculatorButton(
                text ="2",
                onClick = {onNumberClick("2")},
                modifier =  Modifier.weight(1f),
                containerColor = Color(0xFFDADADA)
            )
            CalculatorButton(
                text ="3",
                onClick = {onNumberClick("3")},
                modifier =  Modifier.weight(1f),
                containerColor = Color(0xFFDADADA)
            )
            CalculatorButton(
                text ="+",
                onClick = {onOperationClick("+")},
                modifier =  Modifier.weight(1f),
                containerColor = Color(0xFFFF9800)
            )
        }
        Row{
            CalculatorButton(
                text ="(  )",
                onClick = {},
                modifier =  Modifier.weight(1f),
                containerColor = Color(0xFFDADADA)
            )
            CalculatorButton(
                text ="0",
                onClick = {onNumberClick("0")},
                modifier =  Modifier.weight(1f),
                containerColor = Color(0xFFDADADA)
            )
            CalculatorButton(
                text =".",
                onClick = {onNumberClick(".")},
                modifier =  Modifier.weight(1f),
                containerColor = Color(0xFFDADADA)
            )
            CalculatorButton(
                text ="=",
                onClick = {onEqualsClick()},
                modifier =  Modifier.weight(1f),
                containerColor = Color(0xFF2196F3)
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun ButtonGridPreview(){
    CalculatorAppTheme {
        ButtonGrid()
    }
}
