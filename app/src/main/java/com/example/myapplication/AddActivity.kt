package com.example.myapplication

import android.content.Intent
import android.os.Bundle
import android.view.MenuItem
import android.widget.ArrayAdapter
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.myapplication.databinding.ActivityAddBinding

class AddActivity : AppCompatActivity() {
    private lateinit var binding: ActivityAddBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityAddBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Tombol kembali ke Beranda
        binding.btnBack.setOnClickListener {
            finish()
        }

        // Tombol Upload Produk
        binding.btnUploadProduct.setOnClickListener {
            val intent = Intent(this, ScanResultActivity::class.java)
            startActivity(intent)
        }

        // Setup Dropdown Kategori
        val kategoriList = listOf("FREE FOOD", "NON FREE FOOD", "WANTED")
        val kategoriAdapter = ArrayAdapter(
            this,
            android.R.layout.simple_dropdown_item_1line,
            kategoriList
        )
        binding.etCategory.setAdapter(kategoriAdapter)

        // Optional: listener saat user memilih
        binding.etCategory.setOnItemClickListener { parent, _, position, _ ->
            val selected = parent.getItemAtPosition(position).toString()
            Toast.makeText(this, "Kategori dipilih: $selected", Toast.LENGTH_SHORT).show()
        }
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        return when (item.itemId) {
            android.R.id.home -> {
                finish()
                true
            }

            else -> super.onOptionsItemSelected(item)
        }
    }
}
