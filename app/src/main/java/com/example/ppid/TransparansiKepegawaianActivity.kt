package com.example.ppid

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.constraintlayout.widget.ConstraintLayout
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class TransparansiKepegawaianActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_transparansi_kepegawaian)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.mainTransparansiKepegawaian)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val btnStatistikKepegawaian = findViewById<ConstraintLayout>(R.id.btnStatistikKepegawaian)
        btnStatistikKepegawaian.setOnClickListener {
            val intent = Intent(this, StatistikKepegawaianActivity::class.java)
            startActivity(intent)
        }

        val btnProfilKepegawaian = findViewById<ConstraintLayout>(R.id.btnProfilKepegawaian)
        btnProfilKepegawaian.setOnClickListener {
            val intent = Intent(this, ProfilKepegawaianActivity::class.java)
            startActivity(intent)
        }

        val btnPedomanKepegawaian = findViewById<ConstraintLayout>(R.id.btnPedomanKepegawaian)
        btnPedomanKepegawaian.setOnClickListener {
            val intent = Intent(this, PedomanKepegawaianActivity::class.java)
            startActivity(intent)
        }
    }
}