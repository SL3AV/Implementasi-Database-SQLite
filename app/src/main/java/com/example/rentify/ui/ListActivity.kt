package com.example.rentify.ui

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.rentify.R
import com.example.rentify.adapter.RentalItemAdapter
import com.example.rentify.data.DatabaseHelper

class ListActivity : AppCompatActivity() {

    private lateinit var recyclerView: RecyclerView
    private lateinit var adapter: RentalItemAdapter
    private lateinit var databaseHelper: DatabaseHelper

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_list)

        recyclerView = findViewById(R.id.recyclerViewRental)
        databaseHelper = DatabaseHelper(this)

        recyclerView.layoutManager = LinearLayoutManager(this)

        val rentalItemList = databaseHelper.getAllRentalItems()
        adapter = RentalItemAdapter(rentalItemList)
        recyclerView.adapter = adapter
    }
}