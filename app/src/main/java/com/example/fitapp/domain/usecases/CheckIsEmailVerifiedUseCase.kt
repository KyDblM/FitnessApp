package com.example.fitapp.domain.usecases

import com.example.fitapp.domain.repository.UserRepository
import javax.inject.Inject

class CheckIsEmailVerifiedUseCase @Inject constructor(
    private val userRepository: UserRepository
) {
    suspend fun execute(): Boolean {
        return userRepository.isEmailVerified()
    }
}