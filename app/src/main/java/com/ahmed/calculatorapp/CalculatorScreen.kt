package com.ahmed.calculatorapp

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Calculate
import androidx.compose.material.icons.rounded.History
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.ahmed.calculatorapp.ui.theme.CalculatorAppTheme


@Composable
fun CalculatorScreen (viewModel: CalculatorViewModel = viewModel(), modifier: Modifier = Modifier){

    Column (
        modifier = modifier.fillMaxSize()
    ){
        Row (
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ){
            Row (verticalAlignment = Alignment.CenterVertically){
                Icon(
                    Icons.Rounded.Calculate,
                    "Calculator Icon"
                )
                Text(
                    text = "Calculator",
                    fontSize = 20.sp,
                    modifier = Modifier.padding(8.dp)
                )
            }
            IconButton(onClick = {}) {
                Icon(
                    Icons.Rounded.History,
                    "History"
                )
            }
        }
        Display(text = viewModel.displayValue)

        ButtonGrid(
            onNumberClick = { viewModel.onNumberClick(it) },
            onClearClick = { viewModel.onClearClick() },
            onBackspaceClick = { viewModel.onBackspaceClick()},
            onOperationClick = { viewModel.onOperationClick(it)},
            onEqualsClick = { viewModel.onEqualsClick() },
            onPercentageClick = { viewModel.onPercentageClick() }
        )
    }
}
@Preview(showBackground = true)
@Composable
fun CalculatorScreenPreview(){
    CalculatorAppTheme{
        CalculatorScreen()
    }
}