package com.example.ppid

import android.content.Intent
import android.os.Bundle
import android.text.InputType
import android.widget.Button
import android.widget.EditText
import android.widget.ImageButton
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class UbahKataSandiActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_ubah_kata_sandi)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.mainUbahKataSandi)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val backButton = findViewById<ImageButton>(R.id.btn_back)
        backButton.setOnClickListener {
            val intent = Intent(this, ProfilPenggunaActivity::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_SINGLE_TOP
            startActivity(intent)
            finish()
        }

        // --- Inisialisasi EditText dan ImageButton untuk toggle password ---
        val etPreviousPassword = findViewById<EditText>(R.id.et_previous_password)
        val btnTogglePreviousPasswordVisibility = findViewById<ImageButton>(R.id.btn_toggle_previous_password_visibility)

        val etNewPassword = findViewById<EditText>(R.id.et_new_password)
        val btnToggleNewPasswordVisibility = findViewById<ImageButton>(R.id.btn_toggle_new_password_visibility)

        val etConfirmNewPassword = findViewById<EditText>(R.id.et_confirm_new_password)
        val btnToggleConfirmNewPasswordVisibility = findViewById<ImageButton>(R.id.btn_toggle_confirm_new_password_visibility)

        // --- Logika untuk toggle visibilitas password ---
        fun setupPasswordToggle(editText: EditText, toggleButton: ImageButton) {
            editText.inputType = InputType.TYPE_CLASS_TEXT or InputType.TYPE_TEXT_VARIATION_PASSWORD
            toggleButton.setImageDrawable(ContextCompat.getDrawable(this, R.drawable.baseline_visibility_off_24))

            var isPasswordVisible = false

            toggleButton.setOnClickListener {
                isPasswordVisible = !isPasswordVisible // Toggle state

                if (isPasswordVisible) {
                    editText.inputType = InputType.TYPE_CLASS_TEXT or InputType.TYPE_TEXT_VARIATION_VISIBLE_PASSWORD
                    toggleButton.setImageDrawable(ContextCompat.getDrawable(this, R.drawable.baseline_visibility_24))
                } else {
                    editText.inputType = InputType.TYPE_CLASS_TEXT or InputType.TYPE_TEXT_VARIATION_PASSWORD
                    toggleButton.setImageDrawable(ContextCompat.getDrawable(this, R.drawable.baseline_visibility_off_24))
                }
                editText.setSelection(editText.text.length)
            }
        }

        // Terapkan fungsi toggle ke setiap pasangan EditText dan ImageButton
        setupPasswordToggle(etPreviousPassword, btnTogglePreviousPasswordVisibility)
        setupPasswordToggle(etNewPassword, btnToggleNewPasswordVisibility)
        setupPasswordToggle(etConfirmNewPassword, btnToggleConfirmNewPasswordVisibility)

        // --- Tambahkan listener untuk tombol "Ubah Kata Sandi" ---
        val btnUbahKataSandi = findViewById<Button>(R.id.btn_ubah_kata_sandi) // Mendapatkan referensi Button
        btnUbahKataSandi.setOnClickListener {
            Toast.makeText(this, "Kata sandi berhasil diubah", Toast.LENGTH_SHORT).show()
        }
    }
}
