package com.example.mentoriaconect

import kotlinx.serialization.Serializable

@Serializable object Login
@Serializable object Cadastro
@Serializable data class MenuPrincipal(val isMonitor: Boolean)
@Serializable object Disciplinas
@Serializable object GestaoMonitor
@Serializable object Chat