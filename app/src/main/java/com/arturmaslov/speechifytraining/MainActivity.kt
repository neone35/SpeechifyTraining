package com.arturmaslov.speechifytraining

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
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

            SpeechifyTrainingTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Greeting(
                        modifier = Modifier.padding(innerPadding),
                        text = currentGreeting,
                        onGreetingChange = { typeKey ->
                            mainVM.setGreeting(typeKey)
                        }
                    )
                }
            }
        }
    }
}