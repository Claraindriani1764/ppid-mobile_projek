package com.example.ppid.ui.auth

import android.net.Uri
import android.os.Bundle
import android.widget.*
import androidx.activity.result.contract.ActivityResultContracts
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import com.example.ppid.R
import com.example.ppid.data.repository.AuthRepository
import com.example.ppid.util.Resource
import java.io.File

class RegisterActivity : AppCompatActivity() {

    private val viewModel: AuthViewModel by viewModels {
        AuthViewModelFactory(AuthRepository())
    }

    private var selectedKtpFile: File? = null

    private val pickImageLauncher = registerForActivityResult(ActivityResultContracts.GetContent()) { uri: Uri? ->
        uri?.let {
            selectedKtpFile = uriToFile(it)
            Toast.makeText(this, "Foto KTP dipilih", Toast.LENGTH_SHORT).show()
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_register)

        val namaLengkap = findViewById<EditText>(R.id.inputNamaLengkap)
        val nik = findViewById<EditText>(R.id.inputNIK)
        val alamat = findViewById<EditText>(R.id.inputAlamat)
        val provinsi = findViewById<AutoCompleteTextView>(R.id.dropdownProvinsi)
        val kotaKab = findViewById<AutoCompleteTextView>(R.id.dropdownKota)
        val telepon = findViewById<EditText>(R.id.inputNomorPonsel)
        val email = findViewById<EditText>(R.id.inputEmail)
        val username = findViewById<EditText>(R.id.inputUsernameDaftar)
        val namaLembaga = findViewById<EditText>(R.id.inputNamaLembaga)
        val pekerjaan = findViewById<EditText>(R.id.inputPekerjaan)
        val btnPilihKtp = findViewById<Button>(R.id.btnPilihKtp)
        val btnRegister = findViewById<Button>(R.id.btnRegister)

        btnPilihKtp.setOnClickListener {
            pickImageLauncher.launch("image/*")
        }

        btnRegister.setOnClickListener {
            if (selectedKtpFile == null) {
                Toast.makeText(this, "Silakan pilih foto KTP terlebih dahulu", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            viewModel.register(
                nik.text.toString(),
                namaLengkap.text.toString(),
                pekerjaan.text.toString(),
                alamat.text.toString(),
                telepon.text.toString(),
                email.text.toString(),
                username.text.toString(),
                namaLembaga.text.toString(),
                provinsi.text.toString(),
                kotaKab.text.toString(),
                selectedKtpFile!!
            ).observe(this) { result ->
                when (result) {
                    is Resource.Loading -> Toast.makeText(this, "Loading...", Toast.LENGTH_SHORT).show()
                    is Resource.Success -> Toast.makeText(this, result.data.message, Toast.LENGTH_LONG).show()
                    is Resource.Error -> Toast.makeText(this, result.message, Toast.LENGTH_LONG).show()
                }
            }
        }
    }

    private fun uriToFile(uri: Uri): File {
        val inputStream = contentResolver.openInputStream(uri)
        val tempFile = File(cacheDir, "temp_ktp.jpg")
        inputStream?.use { input ->
            tempFile.outputStream().use { output ->
                input.copyTo(output)
            }
        }
        return tempFile
    }
}
