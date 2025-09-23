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
            "Titulo" to titulo,
            "Genero" to genero,
            "Autor" to autor
        )
        db.collection( "Livro") // Chama o db p salvar as tarefas
            .document(titulo)
            .set(listaMap)
            .addOnSuccessListener{
                onSucess()
            }
            .addOnFailureListener{
                    erro -> onFailure(erro)
            }
    }
    fun listarLivro (onResult: (List<Map<String, Any>>) -> Unit, onFailure: (Exception) -> Unit) {
        db.collection("Livro")
            .get()
            .addOnSuccessListener { result ->
                val lista = result.mapNotNull { it.data }
                onResult(lista)
            }
            .addOnFailureListener { e ->
                onFailure(e)
            }
    }
    fun deletarLivro(titulo: String){
        db.collection("Livro").document(titulo).delete().addOnCompleteListener{
        }.addOnFailureListener{
        }
    }
    fun marcarConcluida(tarefa: String, concluida: Boolean){
        db.collection("tarefas").document(tarefa).update("concluida", concluida)
    }
}