package com.example.mentoriaconect.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TelaGestaoMonitor(
    onBackClick: () -> Unit,
    viewModel: GestaoMonitorViewModel = viewModel()
) {
    val geds by viewModel.listaGeds.collectAsState()
    var exibirDialogoFormulario by remember { mutableStateOf(false) }
    var exibirDialogoConfirmacaoExclusao by remember { mutableStateOf(false) }
    var gedEmEdicao by remember { mutableStateOf<GedModel?>(null) }
    var gedParaExcluir by remember { mutableStateOf<GedModel?>(null) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Gestão - Monitor") },
                navigationIcon = {
                    IconButton(onClick = onBackClick) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Voltar"
                        )
                    }
                }
            )
        },
        floatingActionButton = {
            FloatingActionButton(onClick = {
                gedEmEdicao = null
                exibirDialogoFormulario = true
            }) {
                Icon(Icons.Filled.Add, contentDescription = "Adicionar GED")
            }
        }
    ) { paddingValues ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            item {
                Text("Meus Horários de Monitoria", style = MaterialTheme.typography.titleMedium)
            }
            item {
                Card(modifier = Modifier.fillMaxWidth()) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text("Segundas, 14h-16h", style = MaterialTheme.typography.bodyLarge)
                        Text("Laboratório 3", style = MaterialTheme.typography.bodyMedium)
                    }
                }
            }

            item {
                Spacer(modifier = Modifier.height(8.dp))
                Text("Grupos de Estudo Cadastrados (GED)", style = MaterialTheme.typography.titleMedium)
            }
            if (geds.isEmpty()) {
                item {
                    Text(
                        text = "Nenhum GED cadastrado ainda.",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.secondary,
                        modifier = Modifier.padding(vertical = 8.dp)
                    )
                }
            } else {
                items(geds) { ged ->
                    CardItemCRUD(
                        ged = ged,
                        onEditClick = {
                            gedEmEdicao = ged
                            exibirDialogoFormulario = true
                        },
                        onDeleteClick = {
                            gedParaExcluir = ged
                            exibirDialogoConfirmacaoExclusao = true
                        }
                    )
                }
            }
        }
    }

    if (exibirDialogoFormulario) {
        DialogoFormularioGed(
            gedOriginal = gedEmEdicao,
            onDismiss = { exibirDialogoFormulario = false },
            onConfirm = { gedSalvo ->
                if (gedEmEdicao == null) {
                    viewModel.adicionarGed(gedSalvo)
                } else {
                    viewModel.editarGed(gedSalvo)
                }
                exibirDialogoFormulario = false
            }
        )
    }

    if (exibirDialogoConfirmacaoExclusao && gedParaExcluir != null) {
        AlertDialog(
            onDismissRequest = { exibirDialogoConfirmacaoExclusao = false },
            title = { Text("Excluir GED") },
            text = { Text("Tem certeza que deseja excluir o grupo '${gedParaExcluir?.nome}'? Esta operação não pode ser desfeita.") },
            confirmButton = {
                TextButton(
                    onClick = {
                        gedParaExcluir?.let { viewModel.excluirGed(it.id) }
                        exibirDialogoConfirmacaoExclusao = false
                    },
                    colors = ButtonDefaults.textButtonColors(contentColor = MaterialTheme.colorScheme.error)
                ) {
                    Text("Excluir")
                }
            },
            dismissButton = {
                TextButton(onClick = { exibirDialogoConfirmacaoExclusao = false }) {
                    Text("Cancelar")
                }
            }
        )
    }
}

@Composable
fun CardItemCRUD(
    ged: GedModel,
    onEditClick: () -> Unit,
    onDeleteClick: () -> Unit
) {
    Card(modifier = Modifier.fillMaxWidth()) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(ged.nome, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                Text("Disciplina: ${ged.disciplina}", style = MaterialTheme.typography.bodyMedium)
                Text("Assunto: ${ged.assunto}", style = MaterialTheme.typography.bodySmall)
                Text("Local: ${ged.sala} | Horário: ${ged.horario}", style = MaterialTheme.typography.labelSmall)
            }
            Row {
                IconButton(onClick = onEditClick) {
                    Icon(Icons.Filled.Edit, contentDescription = "Editar GED")
                }
                IconButton(onClick = onDeleteClick) {
                    Icon(Icons.Filled.Delete, contentDescription = "Excluir GED", tint = MaterialTheme.colorScheme.error)
                }
            }
        }
    }
}

@Composable
fun DialogoFormularioGed(
    gedOriginal: GedModel?,
    onDismiss: () -> Unit,
    onConfirm: (GedModel) -> Unit
) {
    var nome by remember { mutableStateOf(gedOriginal?.nome ?: "") }
    var disciplina by remember { mutableStateOf(gedOriginal?.disciplina ?: "") }
    var assunto by remember { mutableStateOf(gedOriginal?.assunto ?: "") }
    var horario by remember { mutableStateOf(gedOriginal?.horario ?: "") }
    var sala by remember { mutableStateOf(gedOriginal?.sala ?: "") }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text(if (gedOriginal == null) "Novo Grupo de Estudo (GED)" else "Editar GED") },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                OutlinedTextField(value = nome, onValueChange = { nome = it }, label = { Text("Nome do Grupo") }, modifier = Modifier.fillMaxWidth())
                OutlinedTextField(value = disciplina, onValueChange = { disciplina = it }, label = { Text("Disciplina") }, modifier = Modifier.fillMaxWidth())
                OutlinedTextField(value = assunto, onValueChange = { assunto = it }, label = { Text("Assunto Principal") }, modifier = Modifier.fillMaxWidth())
                OutlinedTextField(value = horario, onValueChange = { horario = it }, label = { Text("Horários") }, modifier = Modifier.fillMaxWidth())
                OutlinedTextField(value = sala, onValueChange = { sala = it }, label = { Text("Sala/Local") }, modifier = Modifier.fillMaxWidth())
            }
        },
        confirmButton = {
            Button(
                onClick = {
                    if (nome.isNotBlank() && disciplina.isNotBlank()) {
                        val gedSalvo = gedOriginal?.copy(
                            nome = nome,
                            disciplina = disciplina,
                            assunto = assunto,
                            horario = horario,
                            sala = sala
                        ) ?: GedModel(
                            nome = nome,
                            disciplina = disciplina,
                            assunto = assunto,
                            horario = horario,
                            sala = sala
                        )
                        onConfirm(gedSalvo)
                    }
                }
            ) {
                Text("Salvar")
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text("Cancelar")
            }
        }
    )
}

@Preview(showBackground = true)
@Composable
fun PreviewTelaGestaoMonitor() {
    TelaGestaoMonitor({})
}