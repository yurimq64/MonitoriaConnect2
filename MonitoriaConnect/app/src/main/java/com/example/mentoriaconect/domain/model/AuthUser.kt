package com.example.mentoriaconect.domain.model

data class AuthUser(
    val uid: String,
    val email: String?,
    val displayName: String?,
    val matricula: String? = null,
    val perfil: String? = null
)