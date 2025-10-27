package com.example.tododia

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.GridView
import android.widget.TextView

class GaleriaActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_galeria)

        val categoria = intent.getStringExtra("CATEGORIA") ?: "Bom Dia"

        val txtCategoria = findViewById<TextView>(R.id.txtCategoria)
        txtCategoria.text = categoria

        val btnVoltar = findViewById<Button>(R.id.btnVoltar)
        btnVoltar.setOnClickListener {
            finish()
        }

        configurarGrid(categoria)
    }

    private fun configurarGrid(categoria: String) {
        val gridView = findViewById<GridView>(R.id.gridViewImagens)

        val itensFake = listOf(
            "Imagem 1", "Imagem 2", "Imagem 3",
            "Imagem 4", "Imagem 5", "Imagem 6",
            "Imagem 7", "Imagem 8", "Imagem 9"
        )

        val adapter = ArrayAdapter(this, android.R.layout.simple_list_item_1, itensFake)
        gridView.adapter = adapter

        gridView.setOnItemClickListener { parent, view, position, id ->
            val intent = Intent(this, VisualizadorActivity::class.java)
            intent.putExtra("CATEGORIA", categoria)
            intent.putExtra("POSICAO_IMAGEM", position)
            startActivity(intent)
        }
    }
}