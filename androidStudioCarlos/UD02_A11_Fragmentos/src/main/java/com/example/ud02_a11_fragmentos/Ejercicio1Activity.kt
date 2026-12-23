package com.example.ud02_a11_fragmentos

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.example.ud02_a11_fragmentos.ui.theme.Ejercicio1Theme

class Ejercicio1Activity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            Ejercicio1Theme {
                Ejercicio1Screen()
            }
        }
    }
}
