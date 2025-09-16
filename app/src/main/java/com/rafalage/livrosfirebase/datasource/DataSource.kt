package com.rafalage.livrosfirebase.datasource

import com.google.firebase.firestore.FirebaseFirestore

class DataSource {

    private val db = FirebaseFirestore.getInstance()

    fun salvarLivro(titulo: String,
                     genero: String,
                     autor: String,
                     onSucess : () -> Unit,
                     onFailure : (Any) -> Unit ){

        val listaMap = hashMapOf(
            "titulo" to titulo,
            "genero" to genero,
            "autor" to autor
        )
        db.collection( "Livro") // Chama o db p salvar as tarefas
            .document(titulo)
            .set(listaMap)
            .addOnFailureListener{
                onSucess()
            }
            .addOnFailureListener{
                    erro -> onFailure(erro)
            }
    }

    fun listarLivro (onResult: (List<Map<String, Any>>) -> Unit, onFailure: (Exception) -> Unit) {
        db.collection("Livro") // CHAMA O DB P LISTAR AS Livros
            .get()
            .addOnSuccessListener { result ->
                val lista = result.mapNotNull { it.data }
                onResult(lista)
            }
            .addOnFailureListener { e ->
                onFailure(e)
            }
    }
    fun deletarLivro(livro: String){ // Chama O DB P DELETAR OS LIVROS
        db.collection("Livro").document(livro).delete()

    }
}
