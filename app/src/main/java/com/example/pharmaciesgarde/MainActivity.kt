package com.example.pharmaciesgarde

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.pharmaciesgarde.databinding.ActivityMainBinding
import com.example.pharmaciesgarde.repository.PharmacieRepository
import com.example.pharmaciesgarde.ui.LoginActivity
import com.example.pharmaciesgarde.ui.PharmacieAdapter
import com.example.pharmaciesgarde.utils.SessionManager
import kotlinx.coroutines.launch

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private lateinit var sessionManager: SessionManager
    private lateinit var repository: PharmacieRepository

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        sessionManager = SessionManager(this)
        repository = PharmacieRepository(this)

        binding.recyclerView.layoutManager = LinearLayoutManager(this)

        loadPharmacies()

        binding.btnLogout.setOnClickListener {
            sessionManager.logout()
            startActivity(Intent(this, LoginActivity::class.java))
            finish()
        }
    }

    private fun loadPharmacies() {
        binding.progressBar.visibility = View.VISIBLE
        lifecycleScope.launch {
            try {
                val (pharmacies, isOffline) = repository.getPharmacies()
                binding.progressBar.visibility = View.GONE
                if (isOffline) binding.tvOfflineBadge.visibility = View.VISIBLE
                binding.recyclerView.adapter = PharmacieAdapter(pharmacies)
            } catch (e: Exception) {
                binding.progressBar.visibility = View.GONE
                Toast.makeText(this@MainActivity, "Erreur: ${e.message}", Toast.LENGTH_LONG).show()
            }
        }
    }
}