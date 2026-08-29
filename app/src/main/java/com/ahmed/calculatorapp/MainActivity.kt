package com.ahmed.calculatorapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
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
fun Display(text: String, modifier: Modifier = Modifier) {
    Text(
        modifier = modifier
        .fillMaxWidth()
        .padding(16.dp),
        textAlign = TextAlign.End,
        text = text,
        fontSize = 48.sp)
}
@Preview(showBackground = true)
@Composable
fun DisplayPreview(){
    Display(
        text = "0123"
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
            .fillMaxWidth()
            .aspectRatio(1f)
            .padding(4.dp),
        colors = ButtonDefaults.buttonColors(
            containerColor = containerColor,
            contentColor = Color.Black
        )
    ) {
        Text(text = text, fontSize = 24.sp)
    }
}

@Preview(showBackground = true)
@Composable
fun CalculatorButtonPreview(){
    CalculatorAppTheme {
        Row {
            CalculatorButton(
                text = "7",
                onClick = {},
                containerColor = Color(0xFF2196F3)
            )
            CalculatorButton(
                text ="0123",
                onClick = {},
                containerColor = Color(0xFFCDDC39)
            )
            CalculatorButton(
                text ="Ahmed",
                onClick = {},
                containerColor = Color(0xFF9C27B0)
            )
            CalculatorButton(
                text ="1976",
                onClick = {},
                containerColor = Color(0xFFDADAD7)
            )
            CalculatorButton(
                text ="+",
                onClick = {},
                containerColor = Color(0xFFD7603D)
            )
        }
    }
}