package com.example.ppid

import android.content.Intent
import android.os.Bundle
import android.widget.ImageButton
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.android.material.bottomnavigation.BottomNavigationView

class SemuaMenuActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_semua_menu)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.mainSemuaMenu)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val btn_profil_ppid = findViewById<ImageButton>(R.id.btn_profil_ppid)
        btn_profil_ppid.setOnClickListener {
            val intent = Intent(this, ProfilDanSejarahPPIDActivity::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_SINGLE_TOP
            startActivity(intent)
            finish()
        }

        val btn_visi_misi = findViewById<ImageButton>(R.id.btn_visi_misi)
        btn_visi_misi.setOnClickListener {
            val intent = Intent(this, VisiMisiActivity::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_SINGLE_TOP
            startActivity(intent)
            finish()
        }

        val btn_struktur = findViewById<ImageButton>(R.id.btn_struktur)
        btn_struktur.setOnClickListener {
            val intent = Intent(this, StrukturOrganisasiActivity::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_SINGLE_TOP
            startActivity(intent)
            finish()
        }

        val btn_dasar_hukum = findViewById<ImageButton>(R.id.btn_dasar_hukum)
        btn_dasar_hukum.setOnClickListener {
            val intent = Intent(this, DasarHukumActivity::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_SINGLE_TOP
            startActivity(intent)
            finish()
        }

        val btn_tugas_fungsi = findViewById<ImageButton>(R.id.btn_tugas_fungsi)
        btn_tugas_fungsi.setOnClickListener {
            val intent = Intent(this, TugasDanFungsiPPIDActivity::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_SINGLE_TOP
            startActivity(intent)
            finish()
        }

        val btn_maklumat = findViewById<ImageButton>(R.id.btn_maklumat)
        btn_maklumat.setOnClickListener {
            val intent = Intent(this, MaklumatPelayananActivity::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_SINGLE_TOP
            startActivity(intent)
            finish()
        }

        val btn_waktu_biaya = findViewById<ImageButton>(R.id.btn_waktu_biaya)
        btn_waktu_biaya.setOnClickListener {
            val intent = Intent(this, WaktuDanBiayaLayananActivity::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_SINGLE_TOP
            startActivity(intent)
            finish()
        }

        val btn_faq = findViewById<ImageButton>(R.id.btn_faq)
        btn_faq.setOnClickListener {
            val intent = Intent(this, FAQActivity::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_SINGLE_TOP
            startActivity(intent)
            finish()
        }

        val btn_informasi_kantor = findViewById<ImageButton>(R.id.btn_informasi_kantor)
        btn_informasi_kantor.setOnClickListener {
            val intent = Intent(this, AlamatKantorActivity::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_SINGLE_TOP
            startActivity(intent)
            finish()
        }

        val btn_profil_pemprov = findViewById<ImageButton>(R.id.btn_profil_pemprov)
        btn_profil_pemprov.setOnClickListener {
            val intent = Intent(this, ProfilPemimpinDaerahActivity::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_SINGLE_TOP
            startActivity(intent)
            finish()
        }

        val btn_berita = findViewById<ImageButton>(R.id.btn_berita)
        btn_berita.setOnClickListener {
            val intent = Intent(this, BeritaActivity::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_SINGLE_TOP
            startActivity(intent)
            finish()
        }

        val bottomNavigationView = findViewById<BottomNavigationView>(R.id.bottomNavigationView)
        bottomNavigationView.selectedItemId = R.id.nav_dashboard
        bottomNavigationView.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.nav_home -> {
                    startActivity(Intent(this, BerandaActivity::class.java))
                    true
                }

                R.id.nav_dashboard -> {
                    true
                }

                R.id.nav_profile -> {
                    startActivity(Intent(this, ProfilPenggunaActivity::class.java))
                    true
                }

                else -> false
            }
        }
    }}


























