package com.example.tcc

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.navigation.compose.rememberNavController
import com.example.tcc.navigation.NavegacaoAplicativo
import com.example.tcc.ui.theme.TCCTheme


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            TCCTheme {
                Surface(color = MaterialTheme.colorScheme.background) {
                    val controladorNavegacao = rememberNavController()
                    NavegacaoAplicativo(controladorNavegacao)
                }
            }
        }
    }
}
