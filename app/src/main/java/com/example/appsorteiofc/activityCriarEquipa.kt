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