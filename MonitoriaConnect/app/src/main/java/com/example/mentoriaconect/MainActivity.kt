package com.example.mentoriaconect

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.toRoute
import com.example.mentoriaconect.ui.theme.MentoriaConectTheme
import androidx.navigation.compose.rememberNavController
import com.example.mentoriaconect.ui.screens.TelaCadastro
import com.example.mentoriaconect.ui.screens.TelaChat
import com.example.mentoriaconect.ui.screens.TelaDisciplinas
import com.example.mentoriaconect.ui.screens.TelaGestaoMonitor
import com.example.mentoriaconect.ui.screens.TelaLogin
import com.example.mentoriaconect.ui.screens.TelaMenuPrincipal

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MentoriaConectTheme {
                val navController = rememberNavController()

                NavHost(
                    navController = navController,
                    startDestination = Login
                ) {
                    composable<Login> {
                        TelaLogin(
                            onLoginSuccess = { perfilSelecionado ->
                                val ehMonitor = perfilSelecionado == "Monitor"
                                navController.navigate(MenuPrincipal(isMonitor = ehMonitor))
                            },
                            onNavigateToCadastro = {
                                navController.navigate(Cadastro)
                            }
                        )
                    }
                    composable<MenuPrincipal> { backStackEntry ->
                        val r: MenuPrincipal = backStackEntry.toRoute()
                        TelaMenuPrincipal(
                            isMonitor = r.isMonitor,
                            onNavigateToDisciplinas = {
                                navController.navigate(Disciplinas)
                            },
                            onNavigateToGestaoMonitor = {
                                navController.navigate(GestaoMonitor)
                            },
                            onNavigateToChat = {
                                navController.navigate(Chat)
                            },
                            onLogout = {
                                navController.navigate(Login) {
                                    popUpTo<MenuPrincipal> { inclusive = true }
                                }
                            }
                        )
                    }

                    composable<Cadastro> {
                        TelaCadastro(onCadastroSucesso = {
                            navController.navigate(Login) {
                                popUpTo<Cadastro> { inclusive = true }
                            }
                        })
                    }

                    composable<Disciplinas> {
                        TelaDisciplinas(onBackClick = { navController.popBackStack() })
                    }

                    composable<GestaoMonitor> {
                        TelaGestaoMonitor(onBackClick = { navController.popBackStack() })
                    }

                    composable<Chat> {
                        TelaChat(onBackClick = { navController.popBackStack() })
                    }
                }
            }
        }
    }
}