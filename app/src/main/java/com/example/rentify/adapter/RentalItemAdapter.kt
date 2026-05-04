package com.example.rentify.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.rentify.R
import com.example.rentify.data.RentalItem

class RentalItemAdapter(private val rentalItemList: ArrayList<RentalItem>) :
    RecyclerView.Adapter<RentalItemAdapter.RentalItemViewHolder>() {

    class RentalItemViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val tvNamaBarang: TextView = itemView.findViewById(R.id.tvNamaBarang)
        val tvKategori: TextView = itemView.findViewById(R.id.tvKategori)
        val tvHargaStatus: TextView = itemView.findViewById(R.id.tvHargaStatus)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RentalItemViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_rental, parent, false)
        return RentalItemViewHolder(view)
    }

    override fun onBindViewHolder(holder: RentalItemViewHolder, position: Int) {
        val rentalItem = rentalItemList[position]

        holder.tvNamaBarang.text = rentalItem.namaBarang
        holder.tvKategori.text = rentalItem.kategori
        holder.tvHargaStatus.text = "Rp${rentalItem.harga} • ${rentalItem.status}"
    }

    override fun getItemCount(): Int = rentalItemList.size
}