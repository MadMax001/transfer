package ru.broker.transfer.controller

import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController
import ru.broker.transfer.dto.AuthRequest
import ru.broker.transfer.dto.AuthResponse
import ru.broker.transfer.service.TokenService
import ru.broker.transfer.service.UserDetailsServiceImpl

@RestController
@RequestMapping("/v1/transfer")
class AuthController(
    private val tokenService: TokenService,
    private val userDetailsService: UserDetailsServiceImpl
) {

    @PostMapping("/auth")
    fun authenticate(@RequestBody request: AuthRequest): ResponseEntity<AuthResponse> {
        // Проверка credentials из spring.security.user конфигурации
        if (userDetailsService.validateCredentials(request.username, request.password)) {
            val token = tokenService.generateToken(request.username)
            val response = AuthResponse(
                accessToken = token,
                expiresIn = tokenService.getExpirationTimeInSeconds()
            )
            return ResponseEntity.ok(response)
        }

        return ResponseEntity.status(401).build()
    }
}
