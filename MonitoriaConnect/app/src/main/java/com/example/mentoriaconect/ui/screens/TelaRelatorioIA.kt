package com.example.mentoriaconect.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Info
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TelaRelatorioIA() {
    Scaffold(
        topBar = { TopAppBar(title = { Text("Relatorio Gemeni IA") }) }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(16.dp)
        ) {
            Text("Relatório Semanal de Tendências", style = MaterialTheme.typography.headlineSmall)
            Spacer(modifier = Modifier.height(16.dp))

            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text("Tópico mais perguntado:", fontWeight = FontWeight.Bold)
                    Text("Estruturas de Repetição (For/While) - 65% das dúvidas.")
                    Spacer(modifier = Modifier.height(8.dp))
                    Text("Sugestão Pedagógica:", fontWeight = FontWeight.Bold)
                    Text("Recomenda-se focar na diferença de uso entre For e While na próxima sessão do GED.")
                }
            }

            Spacer(modifier = Modifier.weight(1f))

            //  Aviso
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.errorContainer)
            ) {
                Row(modifier = Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Filled.Info, contentDescription = "Aviso", tint = MaterialTheme.colorScheme.error)
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = "Aviso Legal: Este conteúdo é gerado por Inteligência Artificial e deve ser validado pelo monitor responsável antes da aplicação pedagógica.",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onErrorContainer
                    )
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewTelaRelatorioIA() {
    TelaRelatorioIA()
}