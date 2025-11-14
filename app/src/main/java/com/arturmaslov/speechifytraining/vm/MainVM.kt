package com.arturmaslov.speechifytraining.vm

import androidx.lifecycle.ViewModel
import com.arturmaslov.speechifytraining.data.GreetingRepository
import com.arturmaslov.speechifytraining.utils.GreetTypeKey
import dagger.hilt.android.lifecycle.HiltViewModel
import jakarta.inject.Inject
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

@HiltViewModel
class MainVM @Inject constructor(
    private val repo: GreetingRepository
) : ViewModel() {

    private val currentGreeting = MutableStateFlow("")

    init {
        currentGreeting.value = repo.getKotlinGreeting()
    }

    fun setGreeting(whichKey: GreetTypeKey) {
        when (whichKey) {
            GreetTypeKey.KOTLIN -> {
                currentGreeting.value = repo.getKotlinGreeting()
            }
            GreetTypeKey.ANGRY -> {
                currentGreeting.value = repo.getAngryGreeting()
            }
            else -> {
                currentGreeting.value = ""
            }
        }
    }

    fun currentGreeting() = currentGreeting as StateFlow<String>
}
