package com.example.mentoriaconect.data.repository

import com.example.mentoriaconect.domain.model.AuthUser
import com.example.mentoriaconect.domain.repository.AuthRepository

class FirebaseAuthRepository(
) : AuthRepository {

    override fun currentUserOrNull(): AuthUser? {
        return null
    }

    override suspend fun signUp(
        fullName: String,
        email: String,
        matricula: String,
        perfil: String,
        password: String
    ): AuthUser {
        try {

            throw NotImplementedError("Aguardando implementação do Firebase")
        } catch (e: Exception) {
            throw Exception()
        }
    }

    override suspend fun signIn(
        matricula: String,
        password: String
    ): AuthUser {
        try {

            throw NotImplementedError("Aguardando implementação do Firebase")
        } catch (e: Exception) {
            throw Exception()
        }
    }

    override suspend fun signOut() {
    }
}