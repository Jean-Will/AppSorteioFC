package com.example.appsorteiofc

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.appsorteiofc.databinding.ActivityResultadoBinding

import android.content.Intent
import android.widget.Toast

class activityResultado : AppCompatActivity() {

    private val binding by lazy { ActivityResultadoBinding.inflate(layoutInflater) }

    private var nomeA: String = "Equipa A"
    private var nomeB: String = "Equipa B"
    private var placarA: Int = 0
    private var placarB: Int = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_resultado)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        nomeA = intent.getStringExtra("nomeA") ?: "Equipa A"
        nomeB = intent.getStringExtra("nomeB") ?: "Equipa B"
        val local = intent.getStringExtra("local") ?: ""
        placarA = intent.getIntExtra("placarA", 0)
        placarB = intent.getIntExtra("placarB", 0)

        binding.tvLocal.text = local
        binding.tvNomeEquipaA.text = nomeA
        binding.tvNomeEquipaB.text = nomeB
        binding.tvPlacarA.text = placarA.toString()
        binding.tvPlacarB.text = placarB.toString()

        binding.tvVencedor.text = when {
            placarA > placarB -> "Vencedor: $nomeA"
            placarB > placarA -> "Vencedor: $nomeB"
            else -> "Empate"
        }

        val marcadoresA = intent.getStringArrayListExtra("marcadoresA") ?: arrayListOf()
        val marcadoresB = intent.getStringArrayListExtra("marcadoresB") ?: arrayListOf()
        val linhas = mutableListOf<String>()
        marcadoresA.forEach { linhas.add("$it ($nomeA)") }
        marcadoresB.forEach { linhas.add("$it ($nomeB)") }
        binding.tvDetalhesGolos.text = if (linhas.isEmpty()) "Sem golos" else linhas.joinToString("\n")

        binding.btnNovaPartida.setOnClickListener {
            val intent = Intent(this, activityCriarEquipa::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_SINGLE_TOP
            startActivity(intent)
            finish()
        }

    }
}