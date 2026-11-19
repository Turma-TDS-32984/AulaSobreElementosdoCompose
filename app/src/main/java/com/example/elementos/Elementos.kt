package com.example.elementos

import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.elementos.ui.theme.ElementosTheme
import com.example.elementos.ui.theme.Purple40
import com.example.elementos.ui.theme.Titulo

@Composable
fun Espaco(tamanho : Int){
    Spacer(modifier = Modifier.height(tamanho.dp))
}
@Composable
fun Titulo(texto : String, tamanho : Int){
    Text(
        text = texto,
        modifier = Modifier
            .fillMaxWidth(),
        fontSize = tamanho.sp,
        color = Titulo,
        fontWeight = FontWeight.SemiBold
    )
}
/**
 * Cria um elemento visual de campo, onde o usuario pode digitar
 * @param rotulo Dica do que o usuario vai digitar
 * @param valorAtual Valor que se encontra no campo
 * @param valorAMudar Valor que vai passar a ter depois de digitado
 * @return Valor que foi digitado pelo usuario
 */
@Composable
fun CampoTexto(
    rotulo : String,
    valorAtual : String,
    valorAMudar : (String) -> Unit
){
    //TextField( //Preenche roda a borda
    OutlinedTextField( // Elemento mais minimalista
        value = valorAtual,
        label = {Text(rotulo)},
        onValueChange = valorAMudar,
        //if (erro)
        colors = OutlinedTextFieldDefaults.colors(
            unfocusedBorderColor = Titulo,//Color.Red, // Futuro
            unfocusedLabelColor = Titulo,
            focusedBorderColor = Titulo,
            focusedLabelColor = Titulo,
        ),
        modifier = Modifier.fillMaxWidth()
    )
}

@Composable
fun ContendoElementos(
    valorDeEspacamentoInicial: PaddingValues
){
    val lembrarRolagem = rememberScrollState()
    Column(modifier = Modifier
        .padding(
            valorDeEspacamentoInicial
            )
        .padding(horizontal = 16.dp)
        .fillMaxHeight()
        .verticalScroll(lembrarRolagem)
    ) {
        Titulo("Cadastro de Livro", 32)
        Espaco(32)
        Titulo("Cadastro de Livro", 20)
        var titulo by remember { mutableStateOf("") }
        CampoTexto(
            rotulo = "Digite o titulo",
            titulo,
             {it -> titulo = it}
        )
        var autor by remember { mutableStateOf("") }
        CampoTexto(
            rotulo = "Digite o nome do autor",
            autor,
            {it -> autor = it}
        )
    }
}
@Preview
@Composable
fun TelaPrevista(){
    ElementosTheme {
        Scaffold(
            modifier = Modifier
                .fillMaxSize()
                .statusBarsPadding()
        ) { it ->
            ContendoElementos(it)
        }
    }
}
