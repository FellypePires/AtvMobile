package com.example.atividademobile

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import android.app.Activity

class MainActivity : Activity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.layout)

        val edLargura = findViewById<EditText>(R.id.edLargura)
        val edAltura = findViewById<EditText>(R.id.edAltura)
        val btCalcularArea = findViewById<Button>(R.id.btCalcularArea)
        val tvResultadoArea = findViewById<TextView>(R.id.tvResultadoArea)

        val edTempo = findViewById<EditText>(R.id.edTempo)
        val edVelocidade = findViewById<EditText>(R.id.edVelocidade)
        val edMedia = findViewById<EditText>(R.id.edMedia)
        val btCalcularCombustivel = findViewById<Button>(R.id.btCalcularCombustivel)
        val tvResultadoCombustivel = findViewById<TextView>(R.id.tvResultadoCombustivel)

        btCalcularArea.setOnClickListener {
            val largura = edLargura.text.toString().toDoubleOrNull()
            val altura = edAltura.text.toString().toDoubleOrNull()

            if (largura == null || altura == null || largura <= 0 || altura <= 0) {
                Toast.makeText(this, "Informe largura e altura.", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val area = largura * altura
            val perimetro = if (largura == altura) {
                4 * largura
            } else {
                2 * (largura + altura)
            }

            tvResultadoArea.text = "PERIMETRO: %.2f\nAREA: %.2f".format(perimetro, area)
        }

        btCalcularCombustivel.setOnClickListener {
            val tempo = edTempo.text.toString().toDoubleOrNull()
            val velocidade = edVelocidade.text.toString().toDoubleOrNull()
            val media = edMedia.text.toString().toDoubleOrNull()

            if (tempo == null || velocidade == null || media == null ||
                tempo <= 0 || velocidade <= 0 || media <= 0
            ) {
                Toast.makeText(this, "Informe todos os dados da viagem.", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val distancia = tempo * velocidade
            val litrosUsados = distancia / media

            tvResultadoCombustivel.text = "%.2f L".format(litrosUsados)
        }
    }
}
