package com.bank.userservice.core.service

import com.bank.userservice.api.dto.AuthResponse
import com.bank.userservice.api.dto.UserLoginRequest
import com.bank.userservice.infastructure.jwt.JwtService
import com.bank.userservice.web.exception.exceptions.InvalidCredentialsException
import org.springframework.security.authentication.AuthenticationManager
import org.springframework.security.authentication.BadCredentialsException
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken
import org.springframework.security.core.userdetails.UsernameNotFoundException
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional

@Service
class AuthService(
    private val jwtService: JwtService,
    private val authenticationManager: AuthenticationManager
) {
    @Transactional
    fun login(request: UserLoginRequest): AuthResponse {

        try {
            authenticationManager.authenticate(
                UsernamePasswordAuthenticationToken(
                    request.email, request.password
                )
            )
            val token = jwtService.generateToken(request.email)

            return AuthResponse(token)
        } catch (ex: BadCredentialsException) {
            throw InvalidCredentialsException()
        } catch (ex: UsernameNotFoundException) {
            throw InvalidCredentialsException()
        }
    }
}