package ru.broker.transfer.service

import org.springframework.beans.factory.annotation.Value
import org.springframework.security.core.userdetails.User
import org.springframework.security.core.userdetails.UserDetails
import org.springframework.security.core.userdetails.UserDetailsService
import org.springframework.security.core.userdetails.UsernameNotFoundException
import org.springframework.security.crypto.password.PasswordEncoder
import org.springframework.stereotype.Service

@Service
class UserDetailsServiceImpl(
    private val passwordEncoder: PasswordEncoder
) : UserDetailsService {

    @Value("\${spring.security.user.name}")
    private lateinit var configUsername: String

    @Value("\${spring.security.user.password}")
    private lateinit var configPassword: String

    private val encodedPassword: String by lazy {
        passwordEncoder.encode(configPassword)
    }

    override fun loadUserByUsername(username: String): UserDetails {
        if (username != configUsername) {
            throw UsernameNotFoundException("User not found: $username")
        }

        return User.builder()
            .username(configUsername)
            .password(encodedPassword)
            .roles("USER")
            .build()
    }

    fun validateCredentials(username: String, password: String): Boolean {
        return username == configUsername && password == configPassword
    }
}
