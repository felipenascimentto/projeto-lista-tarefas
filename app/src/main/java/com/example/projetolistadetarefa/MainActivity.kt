package com.example.projetolistadetarefa

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val campoNome = findViewById<EditText>(R.id.insiranome)
        val botaoVamos = findViewById<Button>(R.id.botaogo)

        botaoVamos.setOnClickListener {
            val textoDigitado = campoNome.text.toString()

            if (textoDigitado.isNotBlank()) {
                val intent = Intent(this, ListActivity::class.java)

                intent.putExtra("NOME_USUARIO", textoDigitado)
                startActivity(intent)
            } else {
                Toast.makeText(this, "Digite seu nome primeiro!", Toast.LENGTH_SHORT).show()
            }
        }
    }
}