package com.example.pharmaciesgarde.ui

import android.content.Intent
import android.os.Bundle
import android.view.View
import androidx.appcompat.app.AppCompatActivity
import com.example.pharmaciesgarde.databinding.ActivityLoginBinding
import com.example.pharmaciesgarde.utils.SessionManager

class LoginActivity : AppCompatActivity() {

    private lateinit var binding: ActivityLoginBinding
    private lateinit var sessionManager: SessionManager

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        sessionManager = SessionManager(this)

        if (sessionManager.isLoggedIn()) {
            startActivity(Intent(this, com.example.pharmaciesgarde.MainActivity::class.java))
            finish()
            return
        }

        binding = ActivityLoginBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.btnLogin.setOnClickListener {
            val email = binding.etEmail.text.toString().trim()
            val password = binding.etPassword.text.toString().trim()

            if (email == "admin@gmail.com" && password == "1234") {
                sessionManager.saveSession(email)
                startActivity(Intent(this, com.example.pharmaciesgarde.MainActivity::class.java))
                finish()
            } else {
                binding.tvError.text = "Email ou mot de passe incorrect"
                binding.tvError.visibility = View.VISIBLE
            }
        }
    }
}