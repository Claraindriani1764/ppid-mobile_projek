package com.example.ppid

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.ImageButton
import android.widget.ImageView
import android.widget.LinearLayout
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class FAQActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_faqactivity)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.mainFAQ)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        for (i in 1..9) {
            val qId = resources.getIdentifier("tombolFAQ$i", "id", packageName)
            val aId = resources.getIdentifier("layoutJawabanFAQ$i", "id", packageName)
            val panahId = resources.getIdentifier("panahFAQ$i", "id", packageName)

            val tombol = findViewById<LinearLayout>(qId)
            val jawaban = findViewById<LinearLayout>(aId)
            val panah = findViewById<ImageView>(panahId)

            tombol?.setOnClickListener {
                if (jawaban.visibility == View.GONE) {
                    jawaban.visibility = View.VISIBLE
                    panah.rotation = 90f
                } else {
                    jawaban.visibility = View.GONE
                    panah.rotation = 0f
                }
            }
        }

        val btnBack = findViewById<ImageButton>(R.id.btnBack)
        btnBack.setOnClickListener {
            val intent = Intent(this, SemuaMenuActivity::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_SINGLE_TOP
            startActivity(intent)
            finish()
        }
    }
}