package com.example.ppid

import android.content.Intent
import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.AutoCompleteTextView
import android.widget.ImageButton
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class AjukanPermohonanInformasiActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_ajukan_permohonan_informasi)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.mainAjukanPermohonanInformasi)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val btnBack = findViewById<ImageButton>(R.id.btnBack)
        btnBack.setOnClickListener {
            val intent = Intent(this, BerandaActivity::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_SINGLE_TOP
            startActivity(intent)
            finish()
        }

        val dropdownInstansi = findViewById<AutoCompleteTextView>(R.id.dropdownInstansi)
        val daftarInstansi = listOf(
            "Pemerintah Provinsi Lampung",
            "Biro Pemerintahan dan Otonomi Daerah",
            "Biro Hukum",
            "Biro Kesejahteraan Rakyat",
            "Biro Perekonomian"
        )
        val adapter = ArrayAdapter(this, android.R.layout.simple_dropdown_item_1line, daftarInstansi)
        dropdownInstansi.setAdapter(adapter)

        dropdownInstansi.setOnItemClickListener { parent, view, position, id ->
            val pilihan = parent.getItemAtPosition(position).toString()
            Toast.makeText(this, "Kamu memilih: $pilihan", Toast.LENGTH_SHORT).show()
        }
    }
}