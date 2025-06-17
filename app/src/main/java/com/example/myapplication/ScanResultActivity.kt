package com.example.myapplication

import android.os.Bundle
import android.os.Handler
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.example.myapplication.databinding.ActivityScanResultBinding
import kotlin.random.Random

class ScanResultActivity : AppCompatActivity() {
    private lateinit var binding: ActivityScanResultBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityScanResultBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Simulasi loading 3 detik sebelum menampilkan hasil acak
        val results = listOf(
            "✅ Barang sangat layak digunakan",
            "✅ Makanan masih segar dan aman dimakan",
            "⚠️ Barang sedikit rusak, pertimbangkan kembali",
            "⚠️ Makanan hampir basi, segera dikonsumsi",
            "❌ Barang sudah tidak layak digunakan",
            "❌ Makanan tidak disarankan untuk dikonsumsi"
        )

        binding.tvScanResult.text = "🔍 Memindai kelayakan produk..."

        Handler().postDelayed({
            val randomResult = results[Random.nextInt(results.size)]
            binding.tvScanResult.text = randomResult
        }, 3000)
    }
}
