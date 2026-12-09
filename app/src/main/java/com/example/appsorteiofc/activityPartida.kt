package com.example.appsorteiofc
import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.appsorteiofc.databinding.ActivityPartidaBinding

class activityPartida : AppCompatActivity() {

    private val binding by lazy { ActivityPartidaBinding.inflate(layoutInflater) }

    private var nomeA: String = "Equipa A"
    private var nomeB: String = "Equipa B"
    private var local: String = ""
    private var equipaA: List<String> = emptyList()
    private var equipaB: List<String> = emptyList()
    private val golosA = mutableListOf<Golo>()
    private val golosB = mutableListOf<Golo>()




    private val splashGoloLauncher = registerForActivityResult(
        ActivityResultContracts.StartActivityForResult()
    ) { result ->
        if (result.resultCode == RESULT_OK) {
            escolherEquipaGolo()
        }
    }

    data class Golo(
        val equipa: String,
        val marcador: String,
        val assistencia: String? = null
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }




        nomeA = intent.getStringExtra("nomeA") ?: "Equipa A"
        nomeB = intent.getStringExtra("nomeB") ?: "Equipa B"
        local = intent.getStringExtra("local") ?: ""
        equipaA = intent.getStringArrayListExtra("equipaA") ?: emptyList()
        equipaB = intent.getStringArrayListExtra("equipaB") ?: emptyList()

        binding.tvNomeEquipaA.text = nomeA
        binding.tvNomeEquipaB.text = nomeB
        binding.tvLocal.text = local
        binding.tvPlacarA.text = "0"
        binding.tvPlacarB.text = "0"
        binding.tvJogadoresA.text = equipaA.joinToString("\n")
        binding.tvJogadoresB.text = equipaB.joinToString("\n")

        binding.btnGolo.setOnClickListener {
            val intent = Intent(this, activitySplashGolo::class.java)
            splashGoloLauncher.launch(intent)
        }

        binding.btnTerminarPartida.setOnClickListener {
            val intent = Intent(this, activityResultado::class.java)
            intent.putExtra("nomeA", nomeA)
            intent.putExtra("nomeB", nomeB)
            intent.putExtra("local", local)
            intent.putExtra("placarA", golosA.size)
            intent.putExtra("placarB", golosB.size)
            intent.putStringArrayListExtra("marcadoresA", ArrayList(golosA.map { it.marcador }))
            intent.putStringArrayListExtra("marcadoresB", ArrayList(golosB.map { it.marcador }))
            startActivity(intent)
        }

    }

    private fun escolherEquipaGolo() {
        val opcoes = arrayOf(nomeA, nomeB)
        AlertDialog.Builder(this)
            .setTitle("Qual equipa marcou?")
            .setItems(opcoes) { _, which ->
                if (which == 0) escolherMarcador("A", equipaA)
                else escolherMarcador("B", equipaB)
            }
            .show()
    }

    private fun escolherMarcador(equipa: String, jogadores: List<String>) {
        if (jogadores.isEmpty()) return

        AlertDialog.Builder(this)
            .setTitle("Quem marcou?")
            .setItems(jogadores.toTypedArray()) { _, which ->
                val marcador = jogadores[which]
                registarGolo(equipa, marcador)
            }
            .show()
    }

    private fun registarGolo(equipa: String, marcador: String) {
        val golo = Golo(equipa, marcador, null)
        if (equipa == "A") golosA.add(golo) else golosB.add(golo)

        binding.tvPlacarA.text = golosA.size.toString()
        binding.tvPlacarB.text = golosB.size.toString()
    }
}
