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
    private val greetKeyCountMap = MutableStateFlow<Map<GreetTypeKey, Int>>(emptyMap())

    init {
        currentGreeting.value = repo.getKotlinGreeting()
        greetKeyCountMap.value = mapOf(
            GreetTypeKey.KOTLIN to 0,
            GreetTypeKey.ANGRY to 0
        )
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
                currentGreeting.value = "-"
            }
        }
    }

    fun increaseCounter(
        whichKey: GreetTypeKey
    ) {
        val currentGreetKeyCount = greetKeyCountMap.value.toMutableMap()
        currentGreetKeyCount[whichKey] = currentGreetKeyCount[whichKey]?.plus(1) ?: 0
        greetKeyCountMap.value = currentGreetKeyCount
    }

    fun currentGreeting() = currentGreeting as StateFlow<String>
    fun greetKeyCountMap() = greetKeyCountMap as StateFlow<Map<GreetTypeKey, Int>>
}
