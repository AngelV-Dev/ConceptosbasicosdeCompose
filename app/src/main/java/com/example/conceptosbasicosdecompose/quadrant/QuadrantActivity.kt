package com.example.conceptosbasicosdecompose.quadrant

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

@Composable
fun QuadrantApp() {
    Column(Modifier.fillMaxWidth()) {
        Row(Modifier.weight(1f)) {
            InfoCard("Text composable", "Displays text and follows the recommended Material Design guidelines.",
            Color(0xFFEADDFF),
            Modifier.weight(1f))
            InfoCard("Image composable", "Creates a composable that lays out and draws a given Painter class object.",
            Color(0xFFD0BCFF),
            Modifier.weight(1f))
        }
        Row(Modifier.weight(1f)) {
            InfoCard("Row composable", "A layout composable that places its children in a horizontal sequence.",
            Color(0xFFB69DF8),
            Modifier.weight(1f))
            InfoCard("Column composable", "A layout composable that places its children in a vertical sequence.",
            Color(0xFFF6EDFF),
            Modifier.weight(1f))
        }
    }
}

@Composable
private fun InfoCard(title: String, desc: String, color: Color, modifier: Modifier = Modifier) {
    Column(
        modifier = modifier.fillMaxSize().background(color).padding(16.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(text = title, fontWeight = FontWeight.Bold, modifier = Modifier.padding(bottom = 16.dp))
        Text(text = desc, textAlign = TextAlign.Justify)
    }
}

@Preview(showBackground = true)
@Composable
fun QuadrantPreview() {
    QuadrantApp()
}
