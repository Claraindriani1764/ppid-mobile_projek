package com.example.ppid

import android.os.Bundle
import android.widget.ImageButton
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class HalamanBeritaEmpatActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_halaman_berita_empat)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        // Inisialisasi dan atur listener untuk tombol kembali
        val backButton: ImageButton? = findViewById(R.id.btn_back)
        backButton?.let { button -> // Gunakan safe call
            button.setOnClickListener {
                onBackPressedDispatcher.onBackPressed() // Kembali ke aktivitas sebelumnya
            }
        }
    }
}