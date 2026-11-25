package com.example.elementos

import android.app.DatePickerDialog
import android.widget.DatePicker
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
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Abc
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Newspaper
import androidx.compose.material.icons.filled.Payment
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Plumbing
import androidx.compose.material.icons.filled.ThumbUpOffAlt
import androidx.compose.material3.Icon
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
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.elementos.ui.theme.ElementosTheme
import com.example.elementos.ui.theme.Purple40
import com.example.elementos.ui.theme.Titulo
//import java.util.Calendar
import android.icu.util.Calendar
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.ui.draw.clip

@Composable
fun comboBox(
    opcoes : List<String>,
    opcaoSelecionada : String,
    selecionada : (String) -> Unit,
    rotulo : String
){
    var expandido by remember{mutableStateOf(false)}
    Box (modifier = Modifier.fillMaxWidth())
    {
        OutlinedTextField(
            value = opcaoSelecionada,
            onValueChange = {},
            label = {Text(rotulo)},
            readOnly = true,
            modifier = Modifier.fillMaxWidth(),
            trailingIcon = {Icon(Icons.Default.LocationOn, rotulo, tint = Titulo)}
        )
        Box(modifier = Modifier
            .matchParentSize() // Vai herdar as configurações e tamanhos do pai
            .clickable{expandido = true}
            .background(Color.Transparent)
        )
        DropdownMenu(expanded = expandido,
            onDismissRequest = {expandido = false}, // Quando toca fora do elemento
            modifier = Modifier.fillMaxWidth(0.92F)
        ) {
            opcoes.forEach { opcao ->
                DropdownMenuItem(
                    text = {Text(opcao)},
                    onClick = {
                        selecionada(opcao)
                        expandido = false //Quando você toca no elemento
                    }
                )
            }
        }
    }
}
/**
 * Campo de seleção de data
 * @param valor Valor atual de data
 * @param dataSelecionada Data que o usuario selecionou
 * @param rotulo Dica do que precisa fazer com o usuario
 * @return Retorna a data selecionada pelo usuario
 * */

@Composable
fun campoData(
    valor : String,
    dataSelecionada : (String) -> Unit,
    rotulo : String,
    //icone : ImageVector
){
    val contexto = LocalContext.current // Quem está chamando o elemento
    val calendario = Calendar.getInstance() // Cria um formato de data para o código

    val seletorDeDataPopUp = DatePickerDialog(
        contexto, { _: DatePicker, ano: Int, mes: Int, dia: Int ->
            dataSelecionada("$dia/${mes + 1}/$ano")
        }, calendario.get(Calendar.YEAR), calendario.get(Calendar.MONTH),
        calendario.get(Calendar.DAY_OF_MONTH)
    )
    Box(modifier = Modifier.fillMaxSize()){
    OutlinedTextField(
        value = valor,
        onValueChange = {},
        label = {Text(rotulo)},
        readOnly = true,
        modifier = Modifier.fillMaxWidth(),
        trailingIcon = {Icon(Icons.Default.DateRange, rotulo, tint = Titulo)}
    )
        Box(modifier = Modifier
            .matchParentSize()
            .clickable{
                seletorDeDataPopUp.show()
            }
            .background(Color.Transparent)
        )
    }


}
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
    valorAMudar : (String) -> Unit,
    icone : ImageVector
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
        modifier = Modifier.fillMaxWidth(),
        trailingIcon = {
            Icon(icone, rotulo, tint = Titulo)// 1 - Icone, 2 - Rotulo e 3 - Cor
        }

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
        Espaco(32) // Trabalhando com elementos do Jet Compose
        Titulo("Cadastro de Livro", 20)
        var titulo by remember { mutableStateOf("") }
        CampoTexto(
            rotulo = "Digite o titulo",
            titulo,
             {it -> titulo = it},
            Icons.Default.Person
        )
        var autor by remember { mutableStateOf("") }
        CampoTexto(
            rotulo = "Digite o nome do autor",
            autor,
            {it -> autor = it},
            Icons.Default.Plumbing
        )
        var lancamento by remember { mutableStateOf("") }
        campoData(
            lancamento,
            {novaData -> lancamento = novaData},
            "Selecione uma data"
        )
        var paginas by remember { mutableStateOf("") }
        CampoTexto(
            rotulo = "Digite quantidade de páginas",
            paginas,
            {it -> paginas = it},
            Icons.Default.Newspaper
        )

        var isbn by remember { mutableStateOf("") }
        CampoTexto(
            rotulo = "Digite o ISBN",
            isbn,
            {it -> isbn = it},
            Icons.Default.Info
        )

        var editora by remember { mutableStateOf("") }
        CampoTexto(
            rotulo = "Digite a editora",
            editora,
            {it -> editora = it},
            ImageVector.vectorResource(R.drawable.editora)
        )
        var quantidade by remember { mutableStateOf("") }
        CampoTexto(
            rotulo = "Digite a quantidade",
            quantidade,
            {it -> quantidade = it},
            Icons.Default.Add
        )
        var preco by remember { mutableStateOf("") }
        CampoTexto(
            rotulo = "Digite o preco",
            preco,
            {it -> preco = it},
            Icons.Default.Payment
        )
        var descricao by remember { mutableStateOf("") }
        CampoTexto(
            rotulo = "Digite o descricao",
            descricao,
            {it -> descricao = it},
            Icons.Default.Edit
        )
        var opcaoSelecionada by remember { mutableStateOf("")}
        //val listaDeEstados = listOf("São Paulo", "Rio de Janeiro")
        comboBox(
            listOf("Biblioteca Lapa", "Biblioteca Osasco", "Biblioteca Morumbi"),
            opcaoSelecionada,
            {opcaoSelecionada = it},
            "Seleciona a biblioteca que vai alocar"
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
