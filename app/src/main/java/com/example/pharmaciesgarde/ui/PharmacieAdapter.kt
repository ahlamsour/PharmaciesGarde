package com.example.pharmaciesgarde.ui

import android.content.Intent
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.pharmaciesgarde.data.local.Pharmacie
import com.example.pharmaciesgarde.databinding.ItemPharmacieBinding

class PharmacieAdapter(private val pharmacies: List<Pharmacie>) :
    RecyclerView.Adapter<PharmacieAdapter.ViewHolder>() {

    inner class ViewHolder(private val binding: ItemPharmacieBinding) :
        RecyclerView.ViewHolder(binding.root) {
        fun bind(pharmacie: Pharmacie) {
            binding.tvName.text = pharmacie.name
            binding.tvAddress.text = "📍 ${pharmacie.address}"
            binding.tvPhone.text = "📞 ${pharmacie.phone}"
            binding.root.setOnClickListener {
                val context = binding.root.context
                val intent = Intent(context, DetailActivity::class.java).apply {
                    putExtra("name", pharmacie.name)
                    putExtra("address", pharmacie.address)
                    putExtra("phone", pharmacie.phone)
                }
                context.startActivity(intent)
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemPharmacieBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        holder.bind(pharmacies[position])
    }

    override fun getItemCount() = pharmacies.size
}