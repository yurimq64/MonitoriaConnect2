package com.example.mentoriaconect.ui.screens

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
data class CadastroUiState(
    val nome: String = "",
    val email: String = "",
    val matricula: String = "",
    val senha: String = "",
    val perfilSelecionado: String = "Aluno"
)

class CadastroViewModel : ViewModel() {

    private val _uiState = MutableStateFlow(CadastroUiState())
    val uiState: StateFlow<CadastroUiState> = _uiState.asStateFlow()

    fun onNomeChanged(novoNome: String) {
        _uiState.update { it.copy(nome = novoNome) }
    }

    fun onEmailChanged(novoEmail: String) {
        _uiState.update { it.copy(email = novoEmail) }
    }

    fun onMatriculaChanged(novaMatricula: String) {
        _uiState.update { it.copy(matricula = novaMatricula) }
    }

    fun onSenhaChanged(novaSenha: String) {
        _uiState.update { it.copy(senha = novaSenha) }
    }

    fun onPerfilChanged(novoPerfil: String) {
        _uiState.update { it.copy(perfilSelecionado = novoPerfil) }
    }
    fun efetuarCadastro(onSucesso: () -> Unit) {
        val dados = _uiState.value
        println("Simulando Firebase -> Nome: ${dados.nome}, Matrícula: ${dados.matricula}, Perfil: ${dados.perfilSelecionado}")
        onSucesso()
    }
}