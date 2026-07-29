package com.bank.userservice.web.exception.exceptions

class InvalidCredentialsException(message: String = "Невірний email або пароль"): RuntimeException(message)
class UserAlreadyExistsException(message: String = "Користувач вже існує"): RuntimeException(message)
