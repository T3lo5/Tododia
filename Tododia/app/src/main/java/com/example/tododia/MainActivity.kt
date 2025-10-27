package com.example.tododia

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val btnBomDia = findViewById<Button>(R.id.btnBomDia)
        val btnBoaTarde = findViewById<Button>(R.id.btnBoaTarde)
        val btnBoaNoite = findViewById<Button>(R.id.btnBoaNoite)

        btnBomDia.setOnClickListener {
            abrirGaleria("Bom Dia")
        }

        btnBoaTarde.setOnClickListener {
            abrirGaleria("Boa Tarde")
        }

        btnBoaNoite.setOnClickListener {
            abrirGaleria("Boa Noite")
        }
    }

    private fun abrirGaleria(categoria: String) {
        val intent = Intent(this, GaleriaActivity::class.java)
        intent.putExtra("CATEGORIA", categoria)
        startActivity(intent)
    }
}