package com.arturmaslov.speechifytraining.vm

import androidx.lifecycle.ViewModel
import com.arturmaslov.speechifytraining.data.GreetingRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import jakarta.inject.Inject
import kotlinx.coroutines.flow.MutableStateFlow

@HiltViewModel
class MainVM @Inject constructor(
    private val repo: GreetingRepository
) : ViewModel() {

    private val currentGreeting = MutableStateFlow("")

    init {
        currentGreeting.value = repo.getGreeting()
    }

    fun currentGreeting() = currentGreeting.value
}
