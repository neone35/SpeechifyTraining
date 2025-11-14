package com.arturmaslov.speechifytraining.ui.compose

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.arturmaslov.speechifytraining.ui.theme.SpeechifyTrainingTheme
import com.arturmaslov.speechifytraining.utils.GreetTypeKey

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    SpeechifyTrainingTheme {
        Greeting(
            text = "Android",
            onButtonPress = {}
        )
    }
}

@Composable
fun Greeting(
    modifier: Modifier = Modifier,
    text: String,
    onButtonPress: (GreetTypeKey) -> Unit
) {
    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = text,
            modifier = modifier
        )
        Button(
            onClick = {
                onButtonPress(GreetTypeKey.ANGRY)
            },
            modifier = modifier
        ) {
            Text(text = "Change to angry")
        }
        Button(
            onClick = {
                onButtonPress(GreetTypeKey.KOTLIN)
            },
            modifier = modifier
        ) {
            Text(text = "Change to kotlin")
        }
    }
}