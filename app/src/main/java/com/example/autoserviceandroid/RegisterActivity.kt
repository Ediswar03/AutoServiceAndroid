package com.example.autoserviceandroid

import android.content.Intent
import android.os.Bundle
import android.widget.ImageButton
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class RegisterActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_register)

        val btnBack = findViewById<ImageButton>(R.id.btnBack)
        btnBack.setOnClickListener {
            onBackPressedDispatcher.onBackPressed()
        }

        val tvLoginLink = findViewById<TextView>(R.id.tvLoginLink)
        tvLoginLink.setOnClickListener {
            val intent = Intent(this, LoginActivity::class.java)
            startActivity(intent)
            finish()
        }

        val etName = findViewById<android.widget.EditText>(R.id.etName)
        val etEmail = findViewById<android.widget.EditText>(R.id.etEmail)
        val etPhone = findViewById<android.widget.EditText>(R.id.etPhone)
        val etPassword = findViewById<com.google.android.material.textfield.TextInputEditText>(R.id.etPassword)
        val btnRegisterAction = findViewById<androidx.appcompat.widget.AppCompatButton>(R.id.btnRegisterAction)

        btnRegisterAction.setOnClickListener {
            var isValid = true

            if (etName.text.toString().trim().isEmpty()) {
                etName.error = "Nama lengkap harus diisi"
                isValid = false
            }
            if (etEmail.text.toString().trim().isEmpty()) {
                etEmail.error = "Email harus diisi"
                isValid = false
            } else if (!android.util.Patterns.EMAIL_ADDRESS.matcher(etEmail.text.toString().trim()).matches()) {
                etEmail.error = "Format email tidak valid"
                isValid = false
            }
            if (etPhone.text.toString().trim().isEmpty()) {
                etPhone.error = "Nomor telepon harus diisi"
                isValid = false
            }
            if (etPassword.text.toString().trim().isEmpty()) {
                etPassword.error = "Password harus diisi"
                isValid = false
            } else if (etPassword.text.toString().trim().length < 6) {
                etPassword.error = "Password minimal 6 karakter"
                isValid = false
            }

            if (isValid) {
                // Mock registration logic
                android.widget.Toast.makeText(this, "Registrasi berhasil!", android.widget.Toast.LENGTH_SHORT).show()
                val intent = Intent(this, DashboardActivity::class.java)
                startActivity(intent)
                finish()
            }
        }
    }
}


