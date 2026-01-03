package ru.broker.transfer.dto

data class AuthResponse(
    val accessToken: String,
    val tokenType: String = "Bearer",
    val expiresIn: Long // в секундах
)
