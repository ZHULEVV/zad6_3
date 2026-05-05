package com.example.zad6_3.domain.usecase

import com.example.zad6_3.domain.model.User
import com.example.zad6_3.domain.repository.AuthRepository

class GetUserByIdUseCase(private val repository: AuthRepository) {
    suspend operator fun invoke(id: Int): Result<User> = repository.getUserById(id)
}
