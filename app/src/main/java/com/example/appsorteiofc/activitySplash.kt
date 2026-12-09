package com.example.appsorteiofc

import android.content.Intent
import android.os.Bundle
import android.os.Looper
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import kotlin.jvm.java

class activitySplash : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_splash)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // CRIAR VARIVEL
        // variavel handler usada para fazer um loop de em segundos
        //antes de abrir a proxima view que a tela de LOGIN

        val handler = android.os.Handler(Looper.getMainLooper())
        handler.postDelayed({
            val i = Intent(this, MainActivity::class.java)
            startActivity(i)
        }, 1500 )
    }
}