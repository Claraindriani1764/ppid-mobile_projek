package com.example.ppid

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.constraintlayout.widget.ConstraintLayout
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class TransparansiPerencanaanActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_transparansi_perencanaan)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.mainTransparansiPerencanaan)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val btnKalenderKerja = findViewById<ConstraintLayout>(R.id.btnKalenderKerja)
        btnKalenderKerja.setOnClickListener {
            val intent = Intent(this, KalenderKerjaActivity::class.java)
            startActivity(intent)
        }

        val btnDokPerencanaan = findViewById<ConstraintLayout>(R.id.btnDokPerencanaan)
        btnDokPerencanaan.setOnClickListener {
            val intent = Intent(this, DokumenPerencanaanActivity::class.java)
            startActivity(intent)
        }

    }
}