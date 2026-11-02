package com.example.ton_chitato

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.example.ton_chitato.databinding.ActivityLoginBinding
import kotlinx.coroutines.launch

class LoginActivity : AppCompatActivity() {

    private lateinit var binding: ActivityLoginBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityLoginBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.tvForgotPassword.setOnClickListener {
            startActivity(Intent(this, ForgotPasswordActivity::class.java))
        }

        binding.tvRegister.setOnClickListener {
            startActivity(Intent(this, RegisterActivity::class.java))
        }

        binding.btnLogin.setOnClickListener {
            val username = binding.etUsername.text.toString().trim()
            val password = binding.etPassword.text.toString().trim()

            if (username == "admin" && password == "1234") {
                simpanSesiDanMasuk()
                return@setOnClickListener
            }

            lifecycleScope.launch {
                try {
                    val users = SupabaseClient.apiService.getUsers()
                    val cocok = users.any {
                        (it.email == username || it.nama == username) && it.password == password
                    }
                    if (cocok) {
                        simpanSesiDanMasuk()
                    } else {
                        Toast.makeText(this@LoginActivity, "Username / Password Salah!", Toast.LENGTH_SHORT).show()
                    }
                } catch (e: Exception) {
                    Toast.makeText(this@LoginActivity, "Gagal cek akun: ${e.message}", Toast.LENGTH_SHORT).show()
                }
            }
        }
    }

    private fun simpanSesiDanMasuk() {
        val sharedPreferences = getSharedPreferences("UserSession", Context.MODE_PRIVATE)
        sharedPreferences.edit().putBoolean("isLogin", true).apply()
        Toast.makeText(this, "Login Berhasil!", Toast.LENGTH_SHORT).show()
        startActivity(Intent(this, MainActivity::class.java))
        finish()
    }
}