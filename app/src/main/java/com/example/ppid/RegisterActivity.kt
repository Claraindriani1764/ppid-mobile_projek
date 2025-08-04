package com.example.ppid

import android.content.Intent
import android.os.Bundle
import android.text.Editable
import android.text.InputType
import android.text.TextWatcher
import android.util.Log
import android.widget.ArrayAdapter
import android.widget.AutoCompleteTextView
import android.widget.Button
import android.widget.EditText
import android.widget.ImageButton
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.text.HtmlCompat
import com.example.ppid.data.Kota
import com.example.ppid.data.Provinsi
import com.example.ppid.network.ApiClient
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class RegisterActivity : AppCompatActivity() {

    private var isPasswordVisible = false
    private var isConfirmPasswordVisible = false

    private lateinit var provinsiTextWatcher: TextWatcher

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_register)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.mainRegister)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val btn_back = findViewById<ImageButton>(R.id.btn_back)
        btn_back.setOnClickListener {
            val intent = Intent(this, LoginRegisterActivity::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_SINGLE_TOP
            startActivity(intent)
            finish()
        }

        val btnRegister = findViewById<Button>(R.id.btnRegister)
        btnRegister.setOnClickListener {
            val intent = Intent(this, LoginActivity::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_SINGLE_TOP
            startActivity(intent)
            finish()
        }

        val ketentuanPengguna = findViewById<TextView>(R.id.ketentuanPengguna)
        ketentuanPengguna.setOnClickListener {
            val intent = Intent(this, KetentuanPenggunaActivity::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_SINGLE_TOP
            startActivity(intent)
            finish()
        }

        val textView = findViewById<TextView>(R.id.informasiLoginBox)
        textView.text = HtmlCompat.fromHtml(
            " Untuk dapat menggunakan fitur <b>PPID</b>, Anda harus memiliki <b>Email</b> Aktif dan <b>Password</b>.<br/>" +
                    "Silakan tentukan Email Aktif<br/> dan Password Anda",
            HtmlCompat.FROM_HTML_MODE_LEGACY
        )

        val autoCompleteProvinsi = findViewById<AutoCompleteTextView>(R.id.dropdownProvinsi)
        val autoCompleteKota = findViewById<AutoCompleteTextView>(R.id.dropdownKota)

        ApiClient.instance.getProvinsi().enqueue(object : Callback<List<Provinsi>> {
            override fun onResponse(call: Call<List<Provinsi>>, response: Response<List<Provinsi>>) {
                if (response.isSuccessful) {
                    val provinsiList = response.body() ?: emptyList()
                    val provinsiNames = provinsiList.map { it.nama }

                    val provinsiAdapter = ArrayAdapter(this@RegisterActivity, android.R.layout.simple_dropdown_item_1line, provinsiNames)
                    autoCompleteProvinsi.setAdapter(provinsiAdapter)

                    var lastSelectedProvinsi: Provinsi? = null

                    // Buat TextWatcher global
                    provinsiTextWatcher = object : TextWatcher {
                        override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}

                        override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                            val input = s.toString().trim().uppercase()

                            val matchedProvinsi = provinsiList.find {
                                it.nama.trim().uppercase() == input
                            }

                            if (matchedProvinsi != null) {
                                loadKota(matchedProvinsi.id, autoCompleteKota)
                            } else {
                                autoCompleteKota.setAdapter(null)
                                autoCompleteKota.text.clear()
                            }
                        }

                        override fun afterTextChanged(s: Editable?) {}
                    }

// Tambahkan listener ke dropdownProvinsi
                    autoCompleteProvinsi.addTextChangedListener(provinsiTextWatcher)
                }
            }

            override fun onFailure(call: Call<List<Provinsi>>, t: Throwable) {
                Log.e("API_ERROR", "onFailure: ${t.message}", t)
                Toast.makeText(this@RegisterActivity, "Gagal konek: ${t.message}", Toast.LENGTH_LONG).show()
                t.printStackTrace()
            }
        })

        val inputPasswordDaftar = findViewById<EditText>(R.id.inputPasswordDaftar)
        val togglePasswordVisibility = findViewById<ImageButton>(R.id.togglePasswordVisibility)

        val inputKonfirmasiPasswordDaftar = findViewById<EditText>(R.id.inputKonfirmasiPasswordDaftar)
        val toggleConfirmPasswordVisibility = findViewById<ImageButton>(R.id.toggleConfirmPasswordVisibility)


        inputPasswordDaftar.inputType = InputType.TYPE_CLASS_TEXT or InputType.TYPE_TEXT_VARIATION_PASSWORD
        togglePasswordVisibility.setImageResource(R.drawable.baseline_visibility_off_24)
        isPasswordVisible = false

        inputKonfirmasiPasswordDaftar.inputType = InputType.TYPE_CLASS_TEXT or InputType.TYPE_TEXT_VARIATION_PASSWORD
        toggleConfirmPasswordVisibility.setImageResource(R.drawable.baseline_visibility_off_24)
        isConfirmPasswordVisible = false



        togglePasswordVisibility.setOnClickListener {

            isPasswordVisible = !isPasswordVisible
            if (isPasswordVisible) {
                inputPasswordDaftar.inputType = InputType.TYPE_CLASS_TEXT or InputType.TYPE_TEXT_VARIATION_VISIBLE_PASSWORD
                togglePasswordVisibility.setImageResource(R.drawable.baseline_visibility_24)
            } else {
                inputPasswordDaftar.inputType = InputType.TYPE_CLASS_TEXT or InputType.TYPE_TEXT_VARIATION_PASSWORD
                togglePasswordVisibility.setImageResource(R.drawable.baseline_visibility_off_24)
            }
            inputPasswordDaftar.setSelection(inputPasswordDaftar.text.length)
        }

        toggleConfirmPasswordVisibility.setOnClickListener {

            isConfirmPasswordVisible = !isConfirmPasswordVisible

            if (isConfirmPasswordVisible) {
                inputKonfirmasiPasswordDaftar.inputType = InputType.TYPE_CLASS_TEXT or InputType.TYPE_TEXT_VARIATION_VISIBLE_PASSWORD
                toggleConfirmPasswordVisibility.setImageResource(R.drawable.baseline_visibility_24) // Ikon mata terbuka
            } else {
                inputKonfirmasiPasswordDaftar.inputType = InputType.TYPE_CLASS_TEXT or InputType.TYPE_TEXT_VARIATION_PASSWORD
                toggleConfirmPasswordVisibility.setImageResource(R.drawable.baseline_visibility_off_24) // Ikon mata tertutup
            }
            inputKonfirmasiPasswordDaftar.setSelection(inputKonfirmasiPasswordDaftar.text.length)
        }


    }

    private fun loadKota(provinsiId: Int, autoCompleteKota: AutoCompleteTextView) {
        ApiClient.instance.getKota(provinsiId).enqueue(object : Callback<List<Kota>> {
            override fun onResponse(call: Call<List<Kota>>, response: Response<List<Kota>>) {
                if (response.isSuccessful) {
                    val kotaList = response.body() ?: emptyList()
                    val kotaNames = kotaList.map { it.nama }

                    val kotaAdapter = ArrayAdapter(this@RegisterActivity, android.R.layout.simple_dropdown_item_1line, kotaNames)
                    autoCompleteKota.setAdapter(kotaAdapter)
                    autoCompleteKota.text.clear()

                }
            }

            override fun onFailure(call: Call<List<Kota>>, t: Throwable) {
                Log.e("RegisterActivity", "Gagal mengambil provinsi: ${t.message}")
                t.printStackTrace()
            }
        })

    }
    }
