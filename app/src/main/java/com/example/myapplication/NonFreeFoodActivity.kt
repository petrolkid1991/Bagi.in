package com.example.myapplication

import android.content.Intent
import android.os.Bundle
import android.view.MenuItem
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.myapplication.databinding.ActivityFreeFoodBinding
import com.example.myapplication.databinding.ActivityNonFreeFoodBinding

class NonFreeFoodActivity : AppCompatActivity() {

    private lateinit var binding: ActivityNonFreeFoodBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityNonFreeFoodBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setSupportActionBar(binding.toolbarNonFreeFood)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        supportActionBar?.setDisplayShowHomeEnabled(true)
        supportActionBar?.title = "Free Non Food"

        binding.btnChatSeller1.setOnClickListener{
            val intent = Intent(this, DetailMessagesActivity2::class.java)
            startActivity(intent)
        }

        binding.btnChatSeller2.setOnClickListener{
            val intent = Intent(this, DetailMessagesActivity4::class.java)
            startActivity(intent)
        }

        binding.btnChatSeller3.setOnClickListener{
            val intent = Intent(this, DetailMessagesActivity5::class.java)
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

