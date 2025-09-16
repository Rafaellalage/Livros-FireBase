package com.rafalage.livrosfirebase.view


import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material3.BottomAppBar
import androidx.compose.material3.Button
import androidx.compose.material3.DrawerValue
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.ModalDrawerSheet
import androidx.compose.material3.ModalNavigationDrawer
import androidx.compose.material3.NavigationDrawerItem
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.rememberDrawerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.rafalage.livrosfirebase.datasource.DataSource
import com.rafalage.livrosfirebase.ui.theme.WHITE
import kotlinx.coroutines.launch


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CadastroLivro(navController: NavController) {

    var titulo by remember { mutableStateOf("") }
    var genero by remember { mutableStateOf("") }
    var autor by remember { mutableStateOf("") }
    var mensagem by remember { mutableStateOf("") }

    var scope = rememberCoroutineScope()

    val dataSource = DataSource()

    var DrawerState = rememberDrawerState(initialValue = DrawerValue.Closed)

    //MENU DA NAVEGAÇÃO
    ModalNavigationDrawer(
        drawerState = DrawerState,
        drawerContent = {
            ModalDrawerSheet {
                Text(
                    text = "Menu ao App Livros",
                    modifier = Modifier.padding(16.dp)
                )
                HorizontalDivider()
                NavigationDrawerItem(
                    label = { Text(text = "Lista de Livros") },
                    selected = false,
                    onClick = { navController.navigate("ListaLivro") }
                )
                NavigationDrawerItem(
                    label = { Text(text = "Cadastro de Livros") },
                    selected = false,
                    onClick = { navController.navigate("CadastroLivro") }
                )

            }
        }

    ) {
        Scaffold(modifier = Modifier.fillMaxSize(),
            topBar = {
                TopAppBar(
                    title = { Text("Cadastrar Livro") },
                    colors = TopAppBarDefaults.topAppBarColors(
                        containerColor = Color(0xFFFF9800),
                        titleContentColor = WHITE
                    ),
                    navigationIcon = {
                        IconButton(
                            onClick = {
                                scope.launch {
                                    DrawerState.apply { //APPLY APLICA AS FUNÇÕES OPEN E CLOSE
                                        if (isClosed) open() else close()
                                    }
                                }
                            }
                        ) {
                            Icon(
                                Icons.Default.Menu, contentDescription = "Icon do Menu",
                                tint = Color.White,
                                modifier = Modifier.size(30.dp)
                            )
                        }
                    }
                )
            },
            bottomBar = {
                BottomAppBar {
                    //Text("rodapé")
                }
            },
            floatingActionButton = { //BOTÃO FLUTUANTE
                FloatingActionButton(onClick = { navController.navigate("ListaLivro") }) {
                    Icon(Icons.Default.Menu, contentDescription = "Adicionar")
                }
            }
        ) { innerPadding ->
            Column(
                modifier = Modifier.fillMaxSize().padding(innerPadding),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                OutlinedTextField(
                    value = titulo,
                    onValueChange = { novoTitulo ->
                        titulo = novoTitulo
                    },
                    label = { Text(text = "Titulo do Livro") }
                )
                OutlinedTextField(
                    value = genero,
                    onValueChange = { novoGenero ->
                        genero = novoGenero

                    },
                    label = { Text(text = "Gênero do Livro") }
                )
                OutlinedTextField(
                    value = autor,
                    onValueChange = { novoAutor ->
                        autor = novoAutor

                    },
                    label = { Text(text = "Autor do Livro") }
                )
                Button(
                    onClick = {
                        if (titulo.isNotBlank()
                            && genero.isNotBlank()
                            && autor.isNotBlank()) {
                            dataSource.salvarLivro(
                                titulo,
                                genero,
                                autor,
                                onSucess = {
                                    mensagem = " ✔ Livro Cadastrada"
                                },
                                onFailure = {
                                    mensagem = "❌ Erro no Cadastro"
                                }
                            )

                            titulo = ""
                            genero = ""
                            autor = ""
                        }
                    }
                ) {
                    Text(text = "Cadastrar Livro")
                }
                Spacer(modifier = Modifier.size(20.dp))
                Text(text = mensagem)
            }
        }
    }
}



