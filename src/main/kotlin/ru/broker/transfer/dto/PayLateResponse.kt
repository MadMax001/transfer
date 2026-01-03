package ru.broker.transfer.dto

data class PayLateResponse(
    val transactionId: String,
    val status: String,
    val message: String
)
