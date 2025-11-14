package com.arturmaslov.speechifytraining

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.arturmaslov.speechifytraining.ui.compose.Greeting
import com.arturmaslov.speechifytraining.ui.theme.SpeechifyTrainingTheme
import com.arturmaslov.speechifytraining.utils.GreetTypeKey
import com.arturmaslov.speechifytraining.vm.MainVM
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {

    private val mainVM: MainVM by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val currentGreeting = mainVM.currentGreeting().collectAsState().value
            val greetKeyCountMap = mainVM.greetKeyCountMap().collectAsState().value

            SpeechifyTrainingTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(innerPadding),
                        verticalArrangement = Arrangement.Center,
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Greeting(
                            modifier = Modifier,
                            text = currentGreeting,
                            onButtonPress = { typeKey ->
                                mainVM.setGreeting(typeKey)
                                mainVM.increaseCounter(typeKey)
                            }
                        )
                        Spacer(modifier = Modifier.height(16.dp))

                        greetKeyCountMap.forEach { entry ->
                            Text(
                                text = "${entry.key.value} pressed: ${entry.value}"
                            )
                        }
                    }
                }
            }
        }
    }
}