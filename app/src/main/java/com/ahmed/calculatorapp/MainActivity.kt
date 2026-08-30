package com.ahmed.calculatorapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.ahmed.calculatorapp.ui.theme.CalculatorAppTheme
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.History
import androidx.compose.material.icons.rounded.Calculate
import androidx.compose.material.icons.rounded.History
import androidx.compose.material3.Icon
import androidx.compose.ui.Alignment

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            CalculatorAppTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                  //  Greeting(
                    //    name = "Ahmed",
                     //   modifier = Modifier.padding(innerPadding)
                    //)
                    Display(text = "0",
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!",
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    CalculatorAppTheme {
        Greeting("Ahmed")
    }
}

@Composable
fun Display(
    text: String,
    modifier: Modifier = Modifier) {
    BoxWithConstraints {
        val calculatedSize = maxWidth.value / text.length
        val fontSize = when {
            calculatedSize > 48f -> 48.sp
            calculatedSize < 16f -> 16.sp
            else -> calculatedSize.sp
        }
        Text(
            modifier = modifier
                .fillMaxWidth()
                .heightIn(min = 120.dp)
                .padding(16.dp),
            textAlign = TextAlign.End,
            text = text,
            fontSize = fontSize,
            maxLines = 1,
            softWrap = false)
    }
}
@Preview(showBackground = true)
@Composable
fun DisplayPreview(){
    Display(
        text = "01244447782883783"
    )
}

@Composable
fun CalculatorButton (
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    containerColor: Color){
    Button(
        onClick = onClick,
        modifier = modifier
            .aspectRatio(1f)
            .padding(4.dp),
        shape = RoundedCornerShape(4.dp),
        colors = ButtonDefaults.buttonColors(
            containerColor = containerColor,
            contentColor = Color.Black,
        )
    ) {
        Text(text = text, fontSize = 24.sp)
    }
}

@Preview(showBackground = true)
@Composable
fun CalculatorButtonPreview(){
    CalculatorAppTheme {
        Column {
            Row {
                CalculatorButton(
                    text = "7",
                    onClick = {},
                    modifier =  Modifier.weight(1f),
                    containerColor = Color(0xFF2196F3)
                )
                CalculatorButton(
                    text ="0123",
                    onClick = {},
                    modifier =  Modifier.weight(1f),
                    containerColor = Color(0xFFCDDC39)
                )
                CalculatorButton(
                    text ="Ahmed",
                    onClick = {},
                    modifier =  Modifier.weight(1f),
                    containerColor = Color(0xFF9C27B0)
                )
                CalculatorButton(
                    text ="1976",
                    onClick = {},
                    modifier =  Modifier.weight(1f),
                    containerColor = Color(0xFFDADAD7)
                )
                CalculatorButton(
                    text ="+",
                    onClick = {},
                    modifier =  Modifier.weight(1f),
                    containerColor = Color(0xFFD7603D)
                )
            }
        }
    }
}

@Composable
fun ButtonGrid (){
    Column {
        Row{
            CalculatorButton(
                text ="AC",
                onClick = {},
                modifier =  Modifier.weight(1f),
                containerColor = Color(0xFF616161)
            )
            CalculatorButton(
                text ="⌫",
                onClick = {},
                modifier =  Modifier.weight(1f),
                containerColor = Color(0xFF616161)
            )
            CalculatorButton(
                text ="%",
                onClick = {},
                modifier =  Modifier.weight(1f),
                containerColor = Color(0xFFDADADA)
            )
            CalculatorButton(
                text ="÷",
                onClick = {},
                modifier =  Modifier.weight(1f),
                containerColor = Color(0xFFFF9800)
            )
        }
        Row{
            CalculatorButton(
                text ="7",
                onClick = {},
                modifier =  Modifier.weight(1f),
                containerColor = Color(0xFFDADADA)
            )
            CalculatorButton(
                text ="8",
                onClick = {},
                modifier =  Modifier.weight(1f),
                containerColor = Color(0xFFDADADA)
            )
            CalculatorButton(
                text ="9",
                onClick = {},
                modifier =  Modifier.weight(1f),
                containerColor = Color(0xFFDADADA)
            )
            CalculatorButton(
                text ="×",
                onClick = {},
                modifier =  Modifier.weight(1f),
                containerColor = Color(0xFFFF9800)
            )
        }
        Row{
            CalculatorButton(
                text ="4",
                onClick = {},
                modifier =  Modifier.weight(1f),
                containerColor = Color(0xFFDADADA)
            )
            CalculatorButton(
                text ="5",
                onClick = {},
                modifier =  Modifier.weight(1f),
                containerColor = Color(0xFFDADADA)
            )
            CalculatorButton(
                text ="6",
                onClick = {},
                modifier =  Modifier.weight(1f),
                containerColor = Color(0xFFDADADA)
            )
            CalculatorButton(
                text ="-",
                onClick = {},
                modifier =  Modifier.weight(1f),
                containerColor = Color(0xFFFF9800)
            )
        }
        Row{
            CalculatorButton(
                text ="1",
                onClick = {},
                modifier =  Modifier.weight(1f),
                containerColor = Color(0xFFDADADA)
            )
            CalculatorButton(
                text ="2",
                onClick = {},
                modifier =  Modifier.weight(1f),
                containerColor = Color(0xFFDADADA)
            )
            CalculatorButton(
                text ="3",
                onClick = {},
                modifier =  Modifier.weight(1f),
                containerColor = Color(0xFFDADADA)
            )
            CalculatorButton(
                text ="+",
                onClick = {},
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
                onClick = {},
                modifier =  Modifier.weight(1f),
                containerColor = Color(0xFFDADADA)
            )
            CalculatorButton(
                text =".",
                onClick = {},
                modifier =  Modifier.weight(1f),
                containerColor = Color(0xFFDADADA)
            )
            CalculatorButton(
                text ="=",
                onClick = {},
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

@Composable
fun CalculatorScreen (){

    Column (
        modifier = Modifier.fillMaxSize()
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
        Display(text = "5756789394433344355")

        ButtonGrid()
    }
}
@Preview(showBackground = true)
@Composable
fun CalculatorScreenPreview(){
    CalculatorAppTheme{
        CalculatorScreen()
    }
}