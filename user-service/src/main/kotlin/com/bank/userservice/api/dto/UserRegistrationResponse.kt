package com.bank.userservice.api.dto

data class UserRegistrationResponse(
    val id: String,
    val firstName: String,
    val lastName: String,
    val email: String,
    val phoneNumber: String,
    val birthday: String,
    val createdAt: String
)
