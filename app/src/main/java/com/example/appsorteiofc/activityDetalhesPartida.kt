package com.example.appsorteiofc

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.appsorteiofc.databinding.ActivityDetalhesPartidaBinding

import android.content.Intent

import android.widget.Toast

class activityDetalhesPartida : AppCompatActivity() {

    private val binding by lazy { ActivityDetalhesPartidaBinding.inflate(layoutInflater) }

    private var equipaA: List<String> = emptyList()
    private var equipaB: List<String> = emptyList()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        equipaA = intent.getStringArrayListExtra("equipaA") ?: emptyList()
        equipaB = intent.getStringArrayListExtra("equipaB") ?: emptyList()

        binding.btnComecarPartida.setOnClickListener {
            val nomeA = binding.etNomeEquipaA.text.toString().trim().ifEmpty { "Equipa A" }
            val nomeB = binding.etNomeEquipaB.text.toString().trim().ifEmpty { "Equipa B" }
            val local = binding.etLocal.text.toString().trim()

            val intent = Intent(this, activityPartida::class.java)
            intent.putExtra("nomeA", nomeA)
            intent.putExtra("nomeB", nomeB)
            intent.putExtra("local", local)
            intent.putStringArrayListExtra("equipaA", ArrayList(equipaA))
            intent.putStringArrayListExtra("equipaB", ArrayList(equipaB))
            startActivity(intent)
        }

    }
}