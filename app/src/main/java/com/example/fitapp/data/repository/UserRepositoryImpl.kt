package com.example.fitapp.data.repository

import com.example.fitapp.domain.repository.UserRepository
import io.github.jan.supabase.SupabaseClient
import io.github.jan.supabase.auth.auth
import javax.inject.Inject

class UserRepositoryImpl @Inject constructor(
    private val database: SupabaseClient
): UserRepository {
    override suspend fun isUserExist(): Boolean {
        return database.auth.currentUserOrNull() != null
    }

    override suspend fun isEmailVerified(): Boolean {
        val user = database.auth.currentUserOrNull()
        return user?.emailConfirmedAt != null
    }
}