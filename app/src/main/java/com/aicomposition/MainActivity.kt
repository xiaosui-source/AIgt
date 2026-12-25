package com.aicomposition

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.ui.graphics.Color
import com.aicomposition.ui.AICompositionApp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme(colorScheme = darkColorScheme(
                primary = Color(0xFFB8D5FF), secondary = Color(0xFF9CC7B4),
                background = Color(0xFF101318), surface = Color(0xFF191E25)
            )) { AICompositionApp() }
        }
    }
}
