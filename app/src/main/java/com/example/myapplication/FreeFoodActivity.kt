package com.example.myapplication

import android.content.Intent
import android.os.Bundle
import android.view.MenuItem
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContentProviderCompat.requireContext
import com.example.myapplication.databinding.ActivityFreeFoodBinding

class FreeFoodActivity : AppCompatActivity() {
    private lateinit var binding: ActivityFreeFoodBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityFreeFoodBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setSupportActionBar(binding.toolbarfreeFood)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        supportActionBar?.setDisplayShowHomeEnabled(true)
        supportActionBar?.title = "Free Food"


        binding.btnChatSeller1.setOnClickListener{
            val intent = Intent(this, DetailMessagesActivity::class.java)
            startActivity(intent)
        }

        binding.btnChatSeller2.setOnClickListener{
            val intent = Intent(this, DetailMessagesActivity6::class.java)
            startActivity(intent)
        }

        binding.btnChatSeller3.setOnClickListener{
            val intent = Intent(this, DetailMessagesActivity7::class.java)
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