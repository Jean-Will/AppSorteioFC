package com.example.appsorteiofc

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.widget.doAfterTextChanged
import com.example.appsorteiofc.databinding.ActivityCriarEquipaBinding
import com.example.appsorteiofc.databinding.ActivityInscrevaBinding
import com.example.appsorteiofc.databinding.ActivityMainBinding
import kotlin.getValue

import android.widget.Toast
import android.content.Intent


class activityCriarEquipa : AppCompatActivity() {

    private val binding by lazy { ActivityCriarEquipaBinding.inflate(layoutInflater) }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        binding.btnCinco.setOnClickListener {
            binding.etQuantidade.setText("5")
        }
        binding.btnSete.setOnClickListener {
            binding.etQuantidade.setText("7")
        }
        binding.btnOutro.setOnClickListener {
            binding.etQuantidade.text.clear()
            binding.etQuantidade.requestFocus()
        }

        binding.etParticipantes.doAfterTextChanged {
            atualizarContagem()
        }

        binding.etQuantidade.doAfterTextChanged {
            atualizarContagem()
        }

        binding.btnGerarEquipas.setOnClickListener {
            val quantidadePorEquipa = binding.etQuantidade.text.toString().toIntOrNull()

            if (quantidadePorEquipa == null || quantidadePorEquipa <= 0) {
                Toast.makeText(this, "Insere uma quantidade válida.", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val linhas = binding.etParticipantes.text.toString().split("\n")

            val listaNomes = ArrayList<String>()

            for (linha in linhas) {
                val nome = linha.trim()

                if (nome.isNotEmpty()) {
                    listaNomes.add(nome)
                }
            }

            val totalAtual = listaNomes.size

            val totalNecessario = quantidadePorEquipa * 2

            if (totalAtual < totalNecessario) {
                val faltam = totalNecessario - totalAtual
                Toast.makeText(this, "Faltam $faltam jogadores.", Toast.LENGTH_SHORT).show()
            } else if (totalAtual > totalNecessario) {
                val sobram = totalAtual - totalNecessario
                Toast.makeText(this, "Remove $sobram jogadores.", Toast.LENGTH_SHORT).show()
            } else {
                val intent = Intent(this, activityEqpGerada::class.java)

                intent.putStringArrayListExtra("listaNomes", listaNomes)
                intent.putExtra("quantidadePorEquipa", quantidadePorEquipa)

                startActivity(intent)
            }
        }

// Mostra a contagem correta ao abrir a tela.
        atualizarContagem()

    }//ON CREATE FIM

    // METODOS
    private fun atualizarContagem() {
        val quantidadeTexto = binding.etQuantidade.text.toString()
        val quantidadePorEquipa = quantidadeTexto.toIntOrNull()
        if (quantidadePorEquipa == null || quantidadePorEquipa <= 0){
            binding.tvContagem.text = "Insira uma quantidade valida por equipa."
            return
        }

        val textoParticipantes = binding.etParticipantes.text.toString()
        val linhas = textoParticipantes.split("\n")

        var totalAtual = 0

        for(linha in linhas) {
            if (linha.trim().isNotEmpty()) {
                totalAtual = totalAtual + 1
            }
        }

        val totalNecessario = quantidadePorEquipa * 2

        if(totalAtual < totalNecessario) {
            var faltam = totalAtual - totalNecessario

            binding.tvContagem.text = "Participantes: $totalAtual de $totalNecessario\nFaltam $faltam."
        } else {
            binding.tvContagem.text = "Participantes: $totalAtual de $totalNecessario\n" +"Tudo pronto vamos gerar as equipas!"
        }

    }

}