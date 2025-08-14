package com.example.ppid.ui.auth

import android.content.Intent
import android.os.Bundle
import android.text.InputType
import android.widget.*
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import com.example.ppid.R
import com.example.ppid.data.repository.AuthRepository
import com.example.ppid.BerandaActivity
import com.example.ppid.util.Resource
import com.example.ppid.LoginRegisterActivity

class LoginActivity : AppCompatActivity() {

    private val viewModel: AuthViewModel by viewModels {
        AuthViewModelFactory(AuthRepository())
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)

        val username = findViewById<EditText>(R.id.inputUsernameMasuk)
        val password = findViewById<EditText>(R.id.inputPasswordMasuk)
        val btnLogin = findViewById<Button>(R.id.btnLogin)
        val btnBack = findViewById<ImageButton>(R.id.btn_back)
        val togglePassword = findViewById<ImageButton>(R.id.togglePasswordVisibility)

        // Tombol kembali
        btnBack.setOnClickListener {val intent = Intent(this, LoginRegisterActivity::class.java)
            startActivity(intent)
            finish()
        }

        // Toggle password visibility
        var isPasswordVisible = false
        togglePassword.setOnClickListener {
            isPasswordVisible = !isPasswordVisible
            if (isPasswordVisible) {
                password.inputType = InputType.TYPE_TEXT_VARIATION_VISIBLE_PASSWORD
                togglePassword.setImageResource(R.drawable.baseline_visibility_24)
            } else {
                password.inputType = InputType.TYPE_CLASS_TEXT or InputType.TYPE_TEXT_VARIATION_PASSWORD
                togglePassword.setImageResource(R.drawable.baseline_visibility_off_24)
            }
            password.setSelection(password.text.length)
        }

        // Tombol login
        btnLogin.setOnClickListener {
            viewModel.login(username.text.toString(), password.text.toString())
                .observe(this) { result ->
                    when (result) {
                        is Resource.Loading -> {
                            Toast.makeText(this, "Loading...", Toast.LENGTH_SHORT).show()
                        }
                        is Resource.Success -> {
                            Toast.makeText(this, result.data.message, Toast.LENGTH_SHORT).show()
                            val intent = Intent(this, BerandaActivity::class.java)
                            startActivity(intent)
                            finish()
                        }
                        is Resource.Error -> {
                            Toast.makeText(this, result.message, Toast.LENGTH_SHORT).show()
                        }
                    }
                }
        }
    }
}
