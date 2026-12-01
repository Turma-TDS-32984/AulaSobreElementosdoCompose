package com.example.elementos.bancodedados.conexao


import android.util.Log
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.sql.Connection
import java.sql.DriverManager

object conexaocomobancodedados {
    private const val IP = "10.39.45.21:56769"
    private const val BANCO = "App"
    private const val CAMINHO = "jdbc:sqlserver://${IP};databaseName=${BANCO};encrypt=false;trustServerCertificate=true;"
    private const val USUARIO = ""
    private const val SENHA = ""
    suspend fun conectar(): Connection? = withContext(Dispatchers.IO){
        try{
            Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver")
            DriverManager.getConnection(CAMINHO,USUARIO,SENHA)
        }catch (e: Exception){
            Log.e("Erro no banco", e.message,e)
            null
        }
    }

}