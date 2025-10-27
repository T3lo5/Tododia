package com.example.tododia

import android.content.Intent
import android.net.Uri
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.Toast

class VisualizadorActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_visualizador)

        val btnVoltar = findViewById<Button>(R.id.btnVoltarVisualizador)
        btnVoltar.setOnClickListener {
            finish()
        }

        val btnCompartilhar = findViewById<Button>(R.id.btnCompartilharWhatsApp)
        btnCompartilhar.setOnClickListener {
            compartilharNoWhatsApp()
        }

        // TODO: Carregar a imagem real depois
        val imageView = findViewById<ImageView>(R.id.imageView)
        // imageView.setImageResource(R.drawable.minha_imagem)
    }

    private fun compartilharNoWhatsApp() {
        try {
            val intent = Intent(Intent.ACTION_SEND)
            intent.type = "text/plain"
            intent.setPackage("com.whatsapp")

            val mensagem = "🌟 Bom dia! Que seu dia seja abençoado! 🌟"
            intent.putExtra(Intent.EXTRA_TEXT, mensagem)

            // TODO: Quando tiver imagens reais, trocar por:
            // intent.type = "image/*"
            // intent.putExtra(Intent.EXTRA_STREAM, uri_da_imagem)

            startActivity(intent)

        } catch (e: Exception) {
            Toast.makeText(this, "WhatsApp não instalado", Toast.LENGTH_SHORT).show()
        }
    }
}