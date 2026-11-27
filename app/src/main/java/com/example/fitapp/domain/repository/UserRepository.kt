package com.example.fitapp.domain.repository

interface UserRepository {
    suspend fun isUserExist(): Boolean

    suspend fun isEmailVerified(): Boolean
}