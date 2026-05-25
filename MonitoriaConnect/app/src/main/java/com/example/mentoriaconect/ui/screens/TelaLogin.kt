package com.example.mentoriaconect.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

@Composable
fun TelaLogin(
    onLoginSuccess: (String) -> Unit,
    onNavigateToCadastro: () -> Unit
) {

    var matricula by remember { mutableStateOf("") }
    var senha by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text("Monitoria Connect", style = MaterialTheme.typography.headlineLarge)
        Spacer(modifier = Modifier.height(32.dp))

        OutlinedTextField(
            value = matricula,
            onValueChange = { matricula = it },
            label = { Text("Matrícula") },
            modifier = Modifier.fillMaxWidth(),
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number)
        )
        Spacer(modifier = Modifier.height(16.dp))

        OutlinedTextField(
            value = senha,
            onValueChange = { senha = it },
            label = { Text("Senha") },
            modifier = Modifier.fillMaxWidth(),
            visualTransformation = PasswordVisualTransformation(),
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password)
        )

        // Botão Esqueceu a senha (Atende ao RF01/RF08)
        TextButton(
            onClick = { /* Lógica de recuperação futuramente */ },
            modifier = Modifier.align(Alignment.End)
        ) {
            Text("Esqueceu la senha?")
        }
        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick = {
                val perfilSimulado = if (matricula.startsWith("1")) "Monitor" else "Aluno"
                onLoginSuccess(perfilSimulado)
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Entrar")
        }
        TextButton(onClick = { onNavigateToCadastro() }) {
            Text("Não tem uma conta? Cadastre-se")
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewTelaLogin() {
    TelaLogin(
        onLoginSuccess = {},
        onNavigateToCadastro = {}
    )
}