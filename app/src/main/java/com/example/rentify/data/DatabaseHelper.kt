package com.example.rentify.data

import android.content.ContentValues
import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper

class DatabaseHelper(context: Context) :
    SQLiteOpenHelper(context, DATABASE_NAME, null, DATABASE_VERSION) {

    companion object {
        private const val DATABASE_NAME = "rentify.db"
        private const val DATABASE_VERSION = 1

        private const val TABLE_NAME = "rental_item"
        private const val COLUMN_ID = "id"
        private const val COLUMN_NAMA_BARANG = "nama_barang"
        private const val COLUMN_KATEGORI = "kategori"
        private const val COLUMN_HARGA = "harga"
        private const val COLUMN_STATUS = "status"
    }

    override fun onCreate(db: SQLiteDatabase) {
        val createTableQuery = """
            CREATE TABLE $TABLE_NAME (
                $COLUMN_ID INTEGER PRIMARY KEY AUTOINCREMENT,
                $COLUMN_NAMA_BARANG TEXT NOT NULL,
                $COLUMN_KATEGORI TEXT NOT NULL,
                $COLUMN_HARGA INTEGER NOT NULL,
                $COLUMN_STATUS TEXT NOT NULL
            )
        """.trimIndent()

        db.execSQL(createTableQuery)
    }

    override fun onUpgrade(db: SQLiteDatabase, oldVersion: Int, newVersion: Int) {
        db.execSQL("DROP TABLE IF EXISTS $TABLE_NAME")
        onCreate(db)
    }

    fun insertRentalItem(rentalItem: RentalItem): Boolean {
        val db = writableDatabase
        val values = ContentValues().apply {
            put(COLUMN_NAMA_BARANG, rentalItem.namaBarang)
            put(COLUMN_KATEGORI, rentalItem.kategori)
            put(COLUMN_HARGA, rentalItem.harga)
            put(COLUMN_STATUS, rentalItem.status)
        }

        val result = db.insert(TABLE_NAME, null, values)
        db.close()
        return result != -1L
    }

    fun getAllRentalItems(): ArrayList<RentalItem> {
        val rentalItemList = ArrayList<RentalItem>()
        val db = readableDatabase
        val cursor = db.rawQuery("SELECT * FROM $TABLE_NAME ORDER BY $COLUMN_ID DESC", null)

        if (cursor.moveToFirst()) {
            do {
                val rentalItem = RentalItem(
                    id = cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_ID)),
                    namaBarang = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_NAMA_BARANG)),
                    kategori = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_KATEGORI)),
                    harga = cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_HARGA)),
                    status = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_STATUS))
                )
                rentalItemList.add(rentalItem)
            } while (cursor.moveToNext())
        }

        cursor.close()
        db.close()
        return rentalItemList
    }
}