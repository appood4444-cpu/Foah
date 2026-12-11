package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.SystemBarStyle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.toArgb
import com.example.calculator.CalculatorScreen
import com.example.ui.theme.HeaderBlue
import com.example.ui.theme.PageBackground
import com.example.ui.theme.WaterReviewTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge(
            statusBarStyle = SystemBarStyle.dark(HeaderBlue.toArgb()),
            navigationBarStyle = SystemBarStyle.light(
                PageBackground.toArgb(),
                PageBackground.toArgb(),
            ),
        )
        setContent {
            WaterReviewTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = PageBackground,
                ) {
                    CalculatorScreen()
                }
            }
        }
    }
}
