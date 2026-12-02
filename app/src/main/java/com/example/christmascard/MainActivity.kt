package com.example.christmascard

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.christmascard.ui.theme.ChristmasCardTheme
import androidx.compose.ui.Alignment
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.BiasAlignment
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.material3.IconButton
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.graphics.Color


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ChristmasCardTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    HolidayCardScreen(
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun HolidayCardScreen(modifier: Modifier = Modifier) {

    var selectedCard by remember { mutableStateOf("") }
    when (selectedCard) {
        "christmas" -> {
            GreetingImage(message = "Merry Christmas!", image = R.drawable.winter_japan,onBack = { selectedCard = "" })
            return
        }

        "new_year" -> {
            GreetingImage(message = "Happy New Year!", image = R.drawable.new_year,onBack = { selectedCard = "" })
            return
        }
    }
    Box(
        modifier = modifier.fillMaxSize(),
    ) {
        Image(
            modifier = Modifier.fillMaxSize(),
            contentScale = ContentScale.Crop,
            painter = painterResource(R.drawable.bamboo_forest_default),
            contentDescription = null
        )
        Card(modifier = modifier.fillMaxWidth()) {
            Column(modifier, horizontalAlignment = Alignment.CenterHorizontally) {
                Text("Fancy a bit of Christmas or a spot of New Year?")
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 12.dp),
                    horizontalArrangement = Arrangement.SpaceEvenly
                ) {
                    Button(onClick = { selectedCard = "christmas" }) { Text("Christmas") }
                    Button(onClick = { selectedCard = "new_year" }) { Text("New Year") }
                }
            }
        }
    }
}

@Composable
fun GreetingImage(
    modifier: Modifier = Modifier, message: String, image: Int, onBack: () -> Unit = {}
) {
    Box(
        modifier = modifier.fillMaxSize(),
        contentAlignment = BiasAlignment(
            horizontalBias = 0f,
            verticalBias = if (image == R.drawable.new_year) 0.5f else -0.8f
        )
    ) {
        Image(
            painter = painterResource(image),
            contentDescription = null,
            modifier = Modifier.matchParentSize(),
            contentScale = ContentScale.Crop
        )

        ChristmasCardGreeting(message = message, modifier = Modifier.padding(24.dp))
        IconButton(
            onClick = onBack,
            modifier = Modifier
                .align(Alignment.TopStart)
                .safeDrawingPadding()
                .padding(start = 16.dp)
                .semantics { contentDescription = "Back to picker" }
        ) {
            Text("‹", fontSize = 28.sp,
                color = if (image == R.drawable.new_year) Color.White else Color.Black
            )
        }
    }
}

@Composable
fun ChristmasCardGreeting(message: String, modifier: Modifier = Modifier) {
    var japaneseQuote by remember { mutableStateOf("") }
    LaunchedEffect(Unit) { japaneseQuote = getJapaneseRandamQuote() }

    Card(modifier = modifier.fillMaxWidth()) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Text(text = message, fontSize = 30.sp, textAlign = TextAlign.Center)

            Text(
                text = japaneseQuote.ifEmpty { "🎅" },
                fontSize = 20.sp,
                textAlign = TextAlign.Center
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun HolidayCardScreenPreview() {
    ChristmasCardTheme { HolidayCardScreen() }
}

@Preview(showBackground = true)
@Composable
fun ChristmasCardGreetingPreview() {
    ChristmasCardTheme {
        ChristmasCardGreeting(message = "Merry Christmas!")
    }
}

@Preview(showBackground = true)
@Composable
fun ChristmasCardGreetingImagePreview() {
    ChristmasCardTheme {
        GreetingImage(message = "Merry Christmas!", image = R.drawable.winter_japan)
    }
}