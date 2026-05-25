package com.example.mentoriaconect.ui.screens

import java.util.UUID

data class GedModel(
    val id: String = UUID.randomUUID().toString(),
    val nome: String,
    val disciplina: String,
    val assunto: String,
    val horario: String,
    val sala: String
)