package com.example.ppid

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.ImageButton
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.android.material.button.MaterialButton

class AjukanSanggahanActivity : AppCompatActivity() {
    private lateinit var btnBack: ImageButton
    private lateinit var btnPilihFile: MaterialButton
    private lateinit var fileNameTextView: TextView
    private lateinit var btnSanggahan: MaterialButton


    private val FILE_PICKER_REQUEST_CODE = 1001

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_ajukan_sanggahan)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.mainAjukanSanggahan)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // Inisialisasi komponen
        btnBack = findViewById(R.id.btnBack)
        btnPilihFile = findViewById(R.id.btnPilihFile)
        fileNameTextView = findViewById(R.id.fileNameTextView)
        btnSanggahan = findViewById(R.id.btnSanggahan)

        // Tombol kembali
        btnBack = findViewById(R.id.btnBack)
        btnBack.setOnClickListener {
            val intent = Intent(this, SanggahanPermohonanInformasiActivity::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_SINGLE_TOP
            startActivity(intent)
            finish()
        }

        // Tombol pilih file
        btnPilihFile.setOnClickListener {
            val intent = Intent(Intent.ACTION_GET_CONTENT)
            intent.type = "*/*"
            startActivityForResult(intent, FILE_PICKER_REQUEST_CODE)
        }

        btnSanggahan = findViewById(R.id.btnSanggahan)
        btnSanggahan.setOnClickListener {
            val intent = Intent(this, SanggahanPermohonanInformasiActivity::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_SINGLE_TOP
            startActivity(intent)
            finish()
        }
    }

    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)

        if (requestCode == FILE_PICKER_REQUEST_CODE && resultCode == RESULT_OK) {
            val uri: Uri? = data?.data
            val fileName = uri?.lastPathSegment ?: "File tidak diketahui"
            fileNameTextView.text = fileName
        }
    }
}