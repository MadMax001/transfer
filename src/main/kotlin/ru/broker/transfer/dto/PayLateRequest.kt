package ru.broker.transfer.dto

import java.math.BigDecimal

data class PayLateRequest(
    val amount: BigDecimal,
    val accountNumber: String,
    val description: String?
)
