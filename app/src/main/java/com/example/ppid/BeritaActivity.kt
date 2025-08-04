package com.example.ppid

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.ImageButton
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.cardview.widget.CardView
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class BeritaActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_berita)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.mainBerita)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val backButton = findViewById<ImageButton>(R.id. btn_back)
        backButton.setOnClickListener {
            val intent = Intent(this, SemuaMenuActivity::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_SINGLE_TOP
            startActivity(intent)
            finish()
        }

        // Inisialisasi CardView untuk item berita PERTAMA (yang ingin diarahkan ke website)
        val newsItemCard1: CardView = findViewById(R.id.card_news_item_1)
        newsItemCard1.setOnClickListener {
            val newsUrl = "https://ppid.lampungprov.go.id/detail-post/Langkah-Nyata-PKK-Lampung-Wujudkan-Keluarga-Tangguh-Lewat-Desa-TAPIS"
            val browserIntent = Intent(Intent.ACTION_VIEW, Uri.parse(newsUrl))

            browserIntent.setPackage("com.android.chrome") // Coba buka dengan Chrome

            try {
                startActivity(browserIntent)
            } catch (e: Exception) {
                // Jika Chrome tidak tersedia, coba buka dengan browser default
                try {
                    val defaultBrowserIntent = Intent(Intent.ACTION_VIEW, Uri.parse(newsUrl))
                    if (defaultBrowserIntent.resolveActivity(packageManager) != null) {
                        startActivity(defaultBrowserIntent)
                    } else {
                        Toast.makeText(this, "Tidak ada browser yang ditemukan untuk membuka tautan.", Toast.LENGTH_SHORT).show()
                    }
                } catch (e2: Exception) {
                    Toast.makeText(this, "Gagal membuka tautan.", Toast.LENGTH_SHORT).show()
                }
            }
        }

        // Inisialisasi CardView untuk item berita KEDUA (untuk membuka HalamanBeritaDuaActivity)
        val newsItemCard2: CardView = findViewById(R.id.card_news_item_2)
        newsItemCard2.setOnClickListener {
            val intent = Intent(this, HalamanBeritaDuaActivity::class.java)
            startActivity(intent)
        }

        // Inisialisasi CardView untuk item berita KETIGA (untuk membuka HalamanBeritaDuaActivity)
        val newsItemCard3: CardView = findViewById(R.id.card_news_item_3)
        newsItemCard3.setOnClickListener {
            val intent = Intent(this, HalamanBeritaTigaActivity::class.java)
            startActivity(intent)
        }

        // Inisialisasi CardView untuk item berita KEEMPAT (untuk membuka HalamanBeritaDuaActivity)
        val newsItemCard4: CardView = findViewById(R.id.card_news_item_4)
        newsItemCard4.setOnClickListener {
            val intent = Intent(this, HalamanBeritaEmpatActivity::class.java)
            startActivity(intent)
        }

        // Inisialisasi CardView untuk item berita KELIMA (untuk membuka HalamanBeritaDuaActivity)
        val newsItemCard5: CardView = findViewById(R.id.card_news_item_5)
        newsItemCard5.setOnClickListener {
            val intent = Intent(this, HalamanBeritaLimaActivity::class.java)
            startActivity(intent)
        }
    }
}