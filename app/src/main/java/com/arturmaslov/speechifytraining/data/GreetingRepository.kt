package com.arturmaslov.speechifytraining.data

abstract class GreetingRepository(
) : GreetingData

class GreetingRepositoryImpl(
) : GreetingRepository() {

    override fun getGreeting(): String {
        return "Hello, Kotlin!"
    }
}

interface GreetingData {
    fun getGreeting(): String
}