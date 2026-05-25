package com.example.mentoriaconect.ui.screens

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class GestaoMonitorViewModel : ViewModel() {
    private val _listaGeds = MutableStateFlow(
        listOf(
            GedModel(
                nome = "Revisão de Cálculo I",
                disciplina = "Cálculo I",
                assunto = "Derivadas e Limites",
                horario = "Quarta-feira, 16:00",
                sala = "Laboratório 3"
            )
        )
    )
    val listaGeds: StateFlow<List<GedModel>> = _listaGeds.asStateFlow()

    fun adicionarGed(ged: GedModel) {
        _listaGeds.update { it + ged }
    }
    fun editarGed(gedAtualizado: GedModel) {
        _listaGeds.update { lista ->
            lista.map { if (it.id == gedAtualizado.id) gedAtualizado else it }
        }
    }
    fun excluirGed(id: String) {
        _listaGeds.update { lista ->
            lista.filterNot { it.id == id }
        }
    }
}