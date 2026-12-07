package com.example.appsorteiofc

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.appsorteiofc.databinding.ActivityEqpgeradaBinding
import android.content.Intent

class activityEqpGerada : AppCompatActivity() {

    private val binding by lazy  { ActivityEqpgeradaBinding.inflate(layoutInflater) }

    private var listaNomes: List<String> = emptyList()
    private var quantidadePorEquipa: Int = 0

    private var equipaA : List<String> = emptyList()
    private var equipaB : List<String> = emptyList()


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets

        }
        listaNomes = intent.getStringArrayListExtra("listaNomes") ?: emptyList()
        quantidadePorEquipa = intent.getIntExtra("quantidadePorEquipa", 0)

        sortearEquipas()

        binding.btnSortearNovamente.setOnClickListener {
            sortearEquipas()
        }

        binding.btnCriarPartida.setOnClickListener {
            val intent = Intent(this, activityDetalhesPartida::class.java)
            intent.putStringArrayListExtra("equipaA", ArrayList(equipaA))
            intent.putStringArrayListExtra("equipaB", ArrayList(equipaB))
            startActivity(intent)
        }

    }

    private fun sortearEquipas() {
        val listaEmbaralhada: List<String> = listaNomes.shuffled()
        equipaA = listaEmbaralhada.take(quantidadePorEquipa)
        equipaB= listaEmbaralhada.drop(quantidadePorEquipa)

        binding.tvEquipaA.text = equipaA.joinToString("\n")
        binding.tvEquipaB.text = equipaB.joinToString("\n")
    }


}