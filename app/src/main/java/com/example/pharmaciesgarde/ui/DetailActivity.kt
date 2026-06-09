package com.example.pharmaciesgarde.ui

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.pharmaciesgarde.databinding.ActivityDetailBinding

class DetailActivity : AppCompatActivity() {

    private lateinit var binding: ActivityDetailBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val name = intent.getStringExtra("name") ?: "—"
        val address = intent.getStringExtra("address") ?: "—"
        val phone = intent.getStringExtra("phone") ?: "—"

        binding.tvDetailName.text = name
        binding.tvDetailAddress.text = " $address"
        binding.tvDetailPhone.text = " $phone"

        binding.btnBack.setOnClickListener { finish() }
    }
}