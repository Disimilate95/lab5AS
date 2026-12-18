package com.example.fff

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            val text = "Hello, World!".filter { it.isLetter() }

            val firstRow = text.take(5) // Hello
            val secondRow = text.takeLast(5) // World

            val words = listOf(firstRow, secondRow)

            Greeting(words = words)
        }
    }
}

@Composable
fun Greeting(words: List<String>, modifier: Modifier = Modifier) {
    Column(
        modifier = modifier
            .padding(top = 48.dp)
            .fillMaxWidth()
            .background(Color.Magenta)
            .padding(8.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        words.forEachIndexed { index, word ->
            // index с нуля: 0 -> 1-я строка (нечётная), 1 -> 2-я (чётная)
            val isEvenRow = (index + 1) % 2 == 0

            val rowColor = if (isEvenRow) {
                Color.Gray
            } else {
                MaterialTheme.colorScheme.primary
            }

            // Случайные буквы для жёлтого фона (только в чётных строках).
            // remember, чтобы выбор не менялся при каждой перерисовке.
            val yellowIndices = remember(word, isEvenRow) {
                if (isEvenRow && word.isNotEmpty()) {
                    val count = (1..word.length).random()
                    word.indices.shuffled().take(count).toSet()
                } else {
                    emptySet()
                }
            }

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(rowColor)
                    .padding(4.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                word.forEachIndexed { i, letter ->
                    Box(
                        modifier = Modifier
                            .background(
                                color = if (i in yellowIndices) Color.Yellow else Color.Green
                            )
                            .weight(1f)
                            .aspectRatio(1f),
                        contentAlignment = Alignment.Center,
                    ) {
                        Text(
                            text = letter.toString(),
                            textAlign = TextAlign.Center,
                            color = Color.Blue,
                            fontWeight = FontWeight.Bold,
                            fontSize = 20.sp
                        )
                    }
                }
            }
        }
    }
}