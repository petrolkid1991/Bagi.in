package com.example.myapplication

import android.os.Bundle
import android.view.MenuItem
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.myapplication.databinding.ActivityAboutUsBinding
import com.example.myapplication.databinding.ActivityNonFreeFoodBinding
import com.example.myapplication.databinding.ActivityWantedBinding

class AboutUsActivity : AppCompatActivity() {
    private lateinit var binding: ActivityAboutUsBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityAboutUsBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Tombol kembali ke fragment Profile
        binding.btnBack.setOnClickListener {
            finish() // Menutup AboutUsActivity dan kembali ke ProfileFragment
        }

    }





}