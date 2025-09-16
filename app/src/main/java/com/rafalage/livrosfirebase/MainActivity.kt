package com.rafalage.livrosfirebase

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.livrosfirebase.view.DetalheLivros
import com.example.livrosfirebase.view.ListaLivros
import com.rafalage.livrosfirebase.ui.theme.LivrosFirebaseTheme
import com.rafalage.livrosfirebase.view.CadastroLivro




class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            LivrosFirebaseTheme {
                val navController = rememberNavController()

                NavHost(navController, startDestination = "CadastroLivro") {
                    composable(route = "CadastroLivro") {
                        CadastroLivro(navController)
                    }
                    composable(route = "ListaLivro") { //Uma página do app
                        ListaLivros(navController)
                    }
                    composable( route = "DetalheLivros/{titulo}/{genero}/{autor}"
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

