package com.arturmaslov.speechifytraining.data

abstract class GreetingRepository(
) : GreetingData

class GreetingRepositoryImpl(
) : GreetingRepository() {

    override fun getKotlinGreeting(): String {
        return "Hello, Kotlin!"
    }

    override fun getAngryGreeting(): String {
        return "Hello, Shithole!"
    }
}

interface GreetingData {
    fun getKotlinGreeting(): String
    fun getAngryGreeting(): String
}