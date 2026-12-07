package com.example.elementos.bancodedados.visualizador

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.elementos.bancodedados.controlador.excluirLivro
import com.example.elementos.bancodedados.controlador.obterLivro
import com.example.elementos.bancodedados.modelos.Livro
import com.example.elementos.bancodedados.visualizador.ui.theme.ElementosTheme
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.GlobalScope
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class VisualizarLivro : ComponentActivity() {
    private var livroEstado = mutableStateOf<Livro?>(null)
    private var carregadoEstado = mutableStateOf(true)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            ElementosTheme {
                Scaffold(modifier = Modifier.fillMaxSize().statusBarsPadding()) { it ->
                    VisualizarConteudoLivro(
                        livro = livroEstado.value,
                        carregado = carregadoEstado.value,
                        padding = it
                    )
                }
            }
        }
    }
    @Composable
    fun VisualizarConteudoLivro(
        livro: Livro?,
        carregado: Boolean,
        padding: PaddingValues
    ) {
        val contexto = LocalContext.current
        val escopo = rememberCoroutineScope()
        if (carregado) Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center){ CircularProgressIndicator() }
        else if(livro == null) Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center){ Text("Livro não encontro") }
        else {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding)
                    .padding(24.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ){
                Text(text = """
                    Titulo: ${livro.titulo}
                    Autor: ${livro.autor}
                    Genero: ${livro.genero}
                    Editora: ${livro.editora}
                    ISBN: ${livro.isbn}
                    Quantidade: ${livro.quantidade}
                    Data de Cadastro: ${livro.dataCadastro ?: "NT"}
                    Data de Lançamento: ${livro.dataPublicacao ?: "NT"}
                """.trimIndent(),
                    fontSize = 16.sp
                    )

            Button(onClick = {
                val intensao = Intent(contexto, EditarLivro::class.java).apply {
                    putExtra("uid", livro.uid)
                }
                contexto.startActivity(intensao)
            },
                Modifier.fillMaxWidth()
            ) { Text("Editar") }
            Button(onClick = {
                val uid = livro.uid
                if (uid.isNotBlank()){
                    escopo.launch {
                        val resultado = excluirLivro(uid)
                        if (resultado == "Ok")
                            Toast
                                .makeText(contexto, "Livro excluido", Toast.LENGTH_LONG)
                                .show()
                        else
                            Toast
                                .makeText(contexto, resultado, Toast.LENGTH_LONG)
                                .show()
                        (contexto as? Activity)?.finish()
                    }
                }
            },
                Modifier.fillMaxWidth()
            ) { Text("Excluir") }

            }
        }
    }

    override fun onResume() {
        super.onResume()
        carregarDadosDoBanco()
    }
    private fun carregarDadosDoBanco(){
        val uid = intent.getStringExtra("uid") ?: ""
        if (uid.isNotBlank()){
            carregadoEstado.value = true
            GlobalScope.launch {
                val resultado = obterLivro(uid)
                withContext(Dispatchers.Main){
                    livroEstado.value = resultado
                    carregadoEstado.value = false
                }
            }
        }
    }
}
