package com.example.fitapp.data.repository

import com.example.fitapp.domain.repository.EmailVerificationRepository
import io.github.jan.supabase.SupabaseClient
import io.github.jan.supabase.auth.auth
import javax.inject.Inject

class EmailVerificationRepositoryImpl @Inject constructor(
    private val database: SupabaseClient
): EmailVerificationRepository {
    override suspend fun isEmailVerified(): Boolean {
        val user = database.auth.currentUserOrNull()
        return user?.emailConfirmedAt != null
    }
}