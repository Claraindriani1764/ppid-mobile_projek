package com.example.ppid

import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.view.View
import android.widget.ImageButton
import android.widget.ImageView
import android.widget.LinearLayout
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class AlamatKantorActivity : AppCompatActivity() {
    private lateinit var layoutPemprov: LinearLayout
    private lateinit var layoutPD: LinearLayout
    private lateinit var panahPemprov: ImageView
    private lateinit var panahPD: ImageView
    private lateinit var backButton: ImageView

    private var handler: Handler? = null
    private var runnable: Runnable? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_alamat_kantor)

        layoutPemprov = findViewById(R.id.layoutDetailPemprov)
        layoutPD = findViewById(R.id.layoutDetailPD)
        panahPemprov = findViewById(R.id.panahPemprov)
        panahPD = findViewById(R.id.panahPD)
        backButton = findViewById(R.id.btnBack)

        val tombolPemprov = findViewById<LinearLayout>(R.id.tombolPemprov)
        tombolPemprov.setOnClickListener {
            toggleDetail(layoutPemprov, panahPemprov)
        }

        val tombolPD = findViewById<LinearLayout>(R.id.tombolPD)
        tombolPD.setOnClickListener {
            toggleDetail(layoutPD, panahPD)
        }

        backButton.setOnClickListener {
            onBackPressed()
        }

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.mainAlamatKantor)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val btnBack = findViewById<ImageButton>(R.id. btnBack)
        btnBack.setOnClickListener {
            val intent = Intent(this, SemuaMenuActivity::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_SINGLE_TOP
            startActivity(intent)
            finish()
        }
    }

    private fun toggleDetail(layout: LinearLayout, panah: ImageView) {
        if (layout.visibility == View.VISIBLE) {
            layout.visibility = View.GONE
            panah.rotation = 0f
        } else {
            layout.visibility = View.VISIBLE
            panah.rotation = 90f
        }
    }

    override fun onBackPressed() {
        handler?.removeCallbacks(runnable!!)
        super.onBackPressed()
    }


    }