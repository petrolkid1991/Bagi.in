package com.example.myapplication

import android.content.Intent
import android.os.Bundle
import android.view.MenuItem
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.myapplication.databinding.ActivityNonFreeFoodBinding
import com.example.myapplication.databinding.ActivityWantedBinding

class WantedActivity : AppCompatActivity() {
    private lateinit var binding: ActivityWantedBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityWantedBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setSupportActionBar(binding.toolbarWanted)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        supportActionBar?.setDisplayShowHomeEnabled(true)
        supportActionBar?.title = "Wanted"

        binding.btnChatSeller1.setOnClickListener{
            val intent = Intent(this, DetailMessagesActivity3::class.java)
            startActivity(intent)
        }

        binding.btnChatSeller2.setOnClickListener{
            val intent = Intent(this, DetailMessagesActivity8::class.java)
            startActivity(intent)
        }

        binding.btnChatSeller3.setOnClickListener{
            val intent = Intent(this, DetailMessagesActivity9::class.java)
            startActivity(intent)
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