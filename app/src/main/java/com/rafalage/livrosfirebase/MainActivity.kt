package com.rafalage.livrosfirebase

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.livrosfirebase.view.DetalheLivros

import com.example.livrosfirebase.view.ListaLivros
import com.rafalage.livrosfirebase.ui.theme.LivrosFirebaseTheme
import com.rafalage.livrosfirebase.view.CadastroLivro
import com.rafalage.livrosfirebase.view.AlteraLivros
import com.rafalage.livrosfirebase.view.Cadastro
import com.rafalage.livrosfirebase.view.Login

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            LivrosFirebaseTheme {
                val navController = rememberNavController()


                NavHost(navController = navController, startDestination = "Login") {

                    composable(route = "Login") {
                        Login(navController)
                    }

                    composable(route = "CadastroLivro") {
                        CadastroLivro(navController)
                    }
                    composable(route = "Cadastro") {
                        Cadastro(navController)
                    }

                    composable(route = "ListaLivros") {
                        ListaLivros(navController)
                    }

                    composable(route = "AlteraLivros") {
                        AlteraLivros(navController)
                    }

                    composable(
                        route = "DetalheLivros/{titulo}/{genero}/{autor}"
                    ) { backStackEntry ->
                        val titulo = backStackEntry.arguments?.getString("titulo") ?: "Sem título"
                        val genero = backStackEntry.arguments?.getString("genero") ?: "Sem gênero"
                        val autor = backStackEntry.arguments?.getString("autor") ?: "Sem autor"

                        DetalheLivros(navController, titulo, autor, genero)
                    }
                }
            }
        }
    }
}
