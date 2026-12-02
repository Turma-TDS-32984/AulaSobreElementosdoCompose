package com.example.elementos.bancodedados.controlador

import android.util.Log
import com.example.elementos.bancodedados.conexao.conexaocomobancodedados.conectar
import com.example.elementos.bancodedados.modelos.Livro
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

suspend fun ListaLivros(): List<Livro> = withContext(Dispatchers.IO){
    val listaLivro = mutableListOf<Livro>() // Criamos a lista de elementos
    try {
        val conexao = conectar() // Faz a conexão com o banco
        conexao?.use{comunicacao ->
            val consulta = """
               SELECT uid, titulo, genero,autor, editora, ISBN, quantidade,
               CONVERT(VARCHAR, dataPublicacao, 120) AS dataPublicacao,
               CONVERT(VARCHAR, dataCadastro, 120) AS dataCadastro,
               imagem
               FROM Livros
            """
            comunicacao.prepareStatement(consulta).use{ declacaracao ->
                declacaracao.executeQuery().use{resultados ->
                    while(resultados.next())
                        try {
                            val livro = Livro(
                                resultados.getString("uid"),
                                resultados.getString("titulo"),
                                resultados.getString("genero"),
                                resultados.getString("autor"),
                                resultados.getString("editora"),
                                resultados.getInt("isbn"),
                                resultados.getInt("quantidade"),
                                resultados.getString("dataPublicacao") ?: null,
                                resultados.getString("dataCadastro") ?: null,
                                resultados.getString("imagem") ?: null,
                                )
                            listaLivro.add(livro)
                        }
                        catch (e: Exception){
                            Log.e("ERRO DE LINHA","Erro ao ler a linha do livro: ${e.message}")
                        }
                }
            }
        }

    }catch(e: Exception){
        Log.e("ERRO DE CONEXÃO", "Aconteceu um erro de conexão com essa mensagem:\n${e.message}")
    }
    return@withContext listaLivro // Retornamos com os elementos
}