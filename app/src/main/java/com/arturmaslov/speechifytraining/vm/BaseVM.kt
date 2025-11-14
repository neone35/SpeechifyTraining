package com.arturmaslov.speechifytraining.vm

import androidx.lifecycle.ViewModel
import com.arturmaslov.speechifytraining.data.GreetingRepository
import com.arturmaslov.speechifytraining.utils.LoadStatus
import dagger.hilt.android.lifecycle.HiltViewModel
import jakarta.inject.Inject
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

@HiltViewModel
class BaseVM @Inject constructor(
    private val repo: GreetingRepository
) : ViewModel() {

    private val baseLoadStatus = MutableStateFlow(LoadStatus.DONE)

    fun baseLoadStatus() = baseLoadStatus as StateFlow<LoadStatus>
}