package com.example.rentify.ui

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.rentify.R
import com.example.rentify.data.DatabaseHelper
import com.example.rentify.data.RentalItem

class InputActivity : AppCompatActivity() {

    private lateinit var etNamaBarang: EditText
    private lateinit var etKategori: EditText
    private lateinit var etHarga: EditText
    private lateinit var etStatus: EditText
    private lateinit var btnSimpan: Button
    private lateinit var btnLihatData: Button
    private lateinit var databaseHelper: DatabaseHelper

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_input)

        etNamaBarang = findViewById(R.id.etNamaBarang)
        etKategori = findViewById(R.id.etKategori)
        etHarga = findViewById(R.id.etHarga)
        etStatus = findViewById(R.id.etStatus)
        btnSimpan = findViewById(R.id.btnSimpan)
        btnLihatData = findViewById(R.id.btnLihatData)

        databaseHelper = DatabaseHelper(this)

        btnSimpan.setOnClickListener {
            saveRentalItem()
        }

        btnLihatData.setOnClickListener {
            startActivity(Intent(this, ListActivity::class.java))
        }
    }

    private fun saveRentalItem() {
        val namaBarang = etNamaBarang.text.toString().trim()
        val kategori = etKategori.text.toString().trim()
        val hargaText = etHarga.text.toString().trim()
        val status = etStatus.text.toString().trim()

        if (namaBarang.isEmpty() || kategori.isEmpty() || hargaText.isEmpty() || status.isEmpty()) {
            Toast.makeText(this, "Semua field harus diisi", Toast.LENGTH_SHORT).show()
            return
        }

        val rentalItem = RentalItem(
            namaBarang = namaBarang,
            kategori = kategori,
            harga = hargaText.toInt(),
            status = status
        )

        val isInserted = databaseHelper.insertRentalItem(rentalItem)

        if (isInserted) {
            Toast.makeText(this, "Data berhasil disimpan", Toast.LENGTH_SHORT).show()
            clearFields()
        } else {
            Toast.makeText(this, "Gagal menyimpan data", Toast.LENGTH_SHORT).show()
        }
    }

    private fun clearFields() {
        etNamaBarang.text.clear()
        etKategori.text.clear()
        etHarga.text.clear()
        etStatus.text.clear()
    }
}