package com.example.fitapp.domain.repository

interface EmailVerificationRepository {
    suspend fun isEmailVerified(): Boolean
}