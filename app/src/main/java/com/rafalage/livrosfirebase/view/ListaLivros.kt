package com.example.livrosfirebase.view

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.rafalage.livrosfirebase.datasource.Authentication
import com.rafalage.livrosfirebase.datasource.DataSource
import com.rafalage.livrosfirebase.ui.theme.Purple400
import com.rafalage.livrosfirebase.ui.theme.WHITE
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ListaLivros(navController: NavController) {
    val dataSource = DataSource()
    var listaLivros by remember { mutableStateOf(listOf<Map<String, Any>>()) }
    var mensagem by remember { mutableStateOf("") }

    val auth = Authentication()
    val scope = rememberCoroutineScope()
    val drawerState = rememberDrawerState(initialValue = DrawerValue.Closed)


    LaunchedEffect(Unit) {
        dataSource.listarLivro(
            onResult = { livros -> listaLivros = livros },
            onFailure = { e -> mensagem = "Erro: ${e.message}" }
        )
    }

    ModalNavigationDrawer(
        drawerState = drawerState,
        drawerContent = {
            ModalDrawerSheet {
                Text("Menu do app livros", modifier = Modifier.padding(16.dp))
                Divider()
                NavigationDrawerItem(
                    label = { Text("Cadastro dos Livros") },
                    selected = false,
                    onClick = { navController.navigate("CadastroLivro") }
                )
                NavigationDrawerItem(
                    label = { Text("Lista de livros") },
                    selected = false,
                    onClick = { navController.navigate("ListaLivros") }
                )
                Divider()
                Text("Menu de Opções", modifier = Modifier.padding(16.dp), fontWeight = FontWeight.Bold)
                NavigationDrawerItem(
                    label = { Text("Usuário") },
                    selected = false,
                    onClick = { }
                )
                NavigationDrawerItem(
                    label = { Text(auth.user?.email ?: "Sem e-mail") },
                    selected = false,
                    onClick = { }
                )
                NavigationDrawerItem(
                    label = { Text("Logout") },
                    selected = false,
                    icon = { Icon(Icons.Default.Close, contentDescription = "Logout") },
                    onClick = {
                        auth.logout()
                        navController.navigate("Login")
                    }
                )
            }
        }
    ) {
        Scaffold(
            modifier = Modifier.fillMaxSize(),
            topBar = {
                TopAppBar(
                    title = { Text("Lista de Livros") },
                    colors = TopAppBarDefaults.topAppBarColors(
                        containerColor = Purple400,
                        titleContentColor = WHITE
                    ),
                    navigationIcon = {
                        IconButton(
                            onClick = {
                                scope.launch {
                                    if (drawerState.isClosed) drawerState.open()
                                    else drawerState.close()
                                }
                            }
                        ) {
                            Icon(
                                Icons.Default.Menu,
                                contentDescription = "Menu",
                                tint = Color.White
                            )
                        }
                    }
                )
            },
            floatingActionButton = {
                FloatingActionButton(onClick = { navController.navigate("CadastroLivro") }) {
                    Icon(Icons.Default.Add, contentDescription = "Adicionar Livro")
                }
            }
        ) { innerPadding ->
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
            ) {
                LazyColumn(modifier = Modifier.fillMaxSize()) {
                    items(listaLivros) { livro ->
                        val titulo = livro["Titulo"] as? String ?: "Sem título"
                        val autor = livro["Autor"] as? String ?: "Sem autor"
                        val genero = livro["Genero"] as? String ?: "Sem gênero"
                        val descricao = livro["descricao"] as? String ?: "Sem descrição"
                        var concluida by remember { mutableStateOf(livro["concluida"] as? Boolean ?: false)
                        }

                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(10.dp) // Reduzi o padding
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween // Alinha os itens para ocuparem o espaço
                            ) {
                                Text("📌 $titulo", fontWeight = FontWeight.Bold, modifier = Modifier.weight(1f)) // Adicionei peso para ocupar o espaço
                                Checkbox(
                                    checked = concluida,
                                    onCheckedChange = { it ->
                                        concluida = it
                                        scope.launch(Dispatchers.IO){
                                            if (concluida){
                                                dataSource.marcarConcluida(livro["livro"].toString(), concluida )
                                            }else{
                                                dataSource.marcarConcluida(livro["livro"].toString(), concluida )
                                            }
                                        }
                                    },
                                    modifier = Modifier
                                )
                                Spacer(modifier = Modifier.width(8.dp)) // Adicionei um espaço entre os ícones
                                Icon(Icons.Default.Delete, contentDescription = "Icone de deletar",
                                    tint = Color.Red,
                                    modifier = Modifier.size(24.dp).clickable {
                                        dataSource.deletarLivro(titulo)
                                        navController.navigate("ListaLivros")
                                    })
                            }
                            // Removi a Row extra com a descrição e a HorizontalDivider para diminuir o espaço
                            // O HorizontalDivider foi movido para o final do item para separar os livros
                            Spacer(modifier = Modifier.height(4.dp)) // Reduzi o espaço
                            Column(modifier = Modifier.padding(start = 8.dp)) {
                                Text("Autor: $autor")
                                Text("Gênero: $genero")
                            }

                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.End
                            ) {
                                IconButton(
                                    onClick = {
                                        navController.navigate("DetalheLivros/$titulo/$autor/$genero")
                                    }
                                ) {
                                    Icon(
                                        Icons.Default.Info,
                                        contentDescription = "Ver detalhes"
                                    )
                                }
                            }
                            Divider()
                        }
                    }
                    item {
                        if (mensagem.isNotBlank()) {
                            Text(
                                text = mensagem,
                                modifier = Modifier.padding(16.dp),
                                color = Color.Red
                            )
                        }
                    }
                }
            }
        }
    }
}