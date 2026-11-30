package com.example.interfaz

import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class DadosActivity : AppCompatActivity() {

    private val imagenesDados = intArrayOf(
        R.drawable.dado1,
        R.drawable.dado2,
        R.drawable.dado3,
        R.drawable.dado4,
        R.drawable.dado5,
        R.drawable.dado6
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_dados)

        val cubilete = findViewById<ImageView>(R.id.cubilete)
        val dado1 = findViewById<ImageView>(R.id.dado1)
        val dado2 = findViewById<ImageView>(R.id.dado2)
        val resultadoDados = findViewById<TextView>(R.id.resultadoDados)
        val btnVolverDados = findViewById<Button>(R.id.btnVolverDados)

        cubilete.setOnClickListener {
            val num1 = (1..6).random()
            val num2 = (1..6).random()
            val suma = num1 + num2

            dado1.setImageResource(imagenesDados[num1 - 1])
            dado2.setImageResource(imagenesDados[num2 - 1])

            resultadoDados.text = if (num1 == num2) {
                "¡Dobles! Suma: $suma"
            } else {
                "Suma: $suma"
            }
        }

        btnVolverDados.setOnClickListener {
            finish()
        }
    }
}