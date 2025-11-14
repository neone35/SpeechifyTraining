package com.arturmaslov.speechifytraining.utils

enum class LoadStatus {
    LOADING,
    ERROR,
    DONE
}

enum class GreetTypeKey(val value: String) {
    NONE("none"),
    KOTLIN("kotlin"),
    ANGRY("angry"),
}