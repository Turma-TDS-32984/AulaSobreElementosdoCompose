package com.example.elementos

import android.app.DatePickerDialog
import android.graphics.Bitmap
import android.graphics.ImageDecoder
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
import android.net.Uri
import android.os.Build
import android.provider.MediaStore
import android.widget.Toast
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.PickVisualMediaRequest
import androidx.activity.result.contract.ActivityResultContract
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.Image
import androidx.compose.foundation.ScrollState
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.scrollable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.text.BasicText
import androidx.compose.material.icons.filled.Book
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Surface
import androidx.compose.material3.TextButton
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.layout.ContentScale
import androidx.photopicker.activity.PickVisualMedia

@Composable
fun SeletorDeImagens(
    bitmap : ImageBitmap?,
    bitmapMudanca: (ImageBitmap) -> Unit
){
    val contexto = LocalContext.current // Obtendo quem chama esse elemento
    var caminhoDaImagem by remember { mutableStateOf<Uri?>(null) } // Criando o caminho da imagem
    val seletorDeImagemLancador = rememberLauncherForActivityResult( // Chamando o seletor de Imagem
        ActivityResultContracts.PickVisualMedia() // Abrindo o seletor e colocando o caminho na imagem
    ) { caminho ->
        caminhoDaImagem = caminho
    }
    LaunchedEffect(caminhoDaImagem) {
        caminhoDaImagem?.let{ caminho ->
            try {
                val novoBitmap = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.P){
                 val caminhoDeImagemPassada = ImageDecoder.createSource(contexto.contentResolver, caminho)
                    ImageDecoder.decodeBitmap(caminhoDeImagemPassada).asImageBitmap()
                } else MediaStore.Images.Media.getBitmap(contexto.contentResolver, caminho).asImageBitmap()
                bitmapMudanca(novoBitmap)
            }
            catch (erro: Exception){
                Toast.makeText(contexto, erro.message, Toast.LENGTH_LONG).show()
            }
        }
    }
    val obterAtividade: () -> Unit = {seletorDeImagemLancador.launch(
        PickVisualMediaRequest(ActivityResultContracts.PickVisualMedia.ImageOnly)
    )}
    Box(Modifier.fillMaxWidth(), contentAlignment = Alignment.Center){
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Surface(Modifier
                .size(100.dp)
                .clip(CircleShape)
                .clickable{ obterAtividade()},
                shape = CircleShape,
                color = Titulo
            ) {
                if (bitmap != null) Image(
                    bitmap = bitmap,
                    modifier =  Modifier.fillMaxSize(),
                    contentScale = ContentScale.Crop,
                    contentDescription = "Foto do Livro")
                else Image(
                    imageVector =  Icons.Default.Book,
                    contentDescription = "Sem imagem",
                    Modifier.padding(24.dp).fillMaxSize()
                )
            }
            TextButton(onClick = {obterAtividade()}) { Text("Selecione uma imagem") }
        }
    }
}
@Composable
fun selecaoRadioButton(
    lista : List<String>, // Parametros - 1 - rotulo 2,3 - Mudança  4 - Especifico do Elemento
    valorAtual : String,
    novoValor: (String) -> Unit
){
    lista.forEach {item ->
        RadioButton(
            selected = valorAtual == item,
            onClick = { novoValor(item)}
        )
        Text(item, modifier = Modifier.padding(end = 16.dp))
    }
}
/**
 *
 *
 */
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
