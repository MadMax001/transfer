package ru.broker.transfer.controller

import org.springframework.http.ResponseEntity
import org.springframework.security.core.Authentication
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController
import ru.broker.transfer.dto.PayLateRequest
import ru.broker.transfer.dto.PayLateResponse
import java.util.*

@RestController
@RequestMapping("/v1/transfer")
class TransferController {

    @PostMapping("/paylate")
    fun payLate(
        @RequestBody request: PayLateRequest,
        authentication: Authentication
    ): ResponseEntity<PayLateResponse> {
        // Логика обработки платежа
        val transactionId = UUID.randomUUID().toString()
        val username = authentication.name

        val response = PayLateResponse(
            transactionId = transactionId,
            status = "SUCCESS",
            message = "Payment processed successfully for user: $username"
        )

        return ResponseEntity.ok(response)
    }
}
