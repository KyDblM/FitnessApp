package com.example.fitapp.domain.usecases

import com.example.fitapp.domain.repository.EmailVerificationRepository
import javax.inject.Inject

class CheckIsEmailVerifiedUseCase @Inject constructor(
    private val emailVerificationRepository: EmailVerificationRepository
) {
    suspend fun execute(): Boolean {
        return emailVerificationRepository.isEmailVerified()
    }
}