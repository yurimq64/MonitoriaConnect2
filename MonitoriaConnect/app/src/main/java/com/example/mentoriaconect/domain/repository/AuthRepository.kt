package com.example.mentoriaconect.domain.repository

import com.example.mentoriaconect.domain.model.AuthUser

interface AuthRepository {

    fun currentUserOrNull(): AuthUser?

    suspend fun signUp(
        fullName: String,
        email: String,
        matricula: String,
        perfil: String,
        password: String
    ): AuthUser

    suspend fun signIn(
        matricula: String,
        password: String
    ): AuthUser

    suspend fun signOut()
}