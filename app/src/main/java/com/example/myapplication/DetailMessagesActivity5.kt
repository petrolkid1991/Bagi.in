package com.example.myapplication

import android.Manifest
import android.app.Activity
import android.content.Intent
import android.content.pm.PackageManager
import android.net.Uri
import android.os.Bundle
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.core.app.ActivityCompat
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.myapplication.databinding.ActivityDetailMessages2Binding
import com.example.myapplication.databinding.ActivityDetailMessages3Binding
import com.example.myapplication.databinding.ActivityDetailMessages5Binding
import com.example.myapplication.databinding.ActivityDetailMessagesBinding
import com.google.android.gms.location.FusedLocationProviderClient
import com.google.android.gms.location.LocationServices
import com.google.android.gms.location.Priority

class DetailMessagesActivity5 : AppCompatActivity() {

    private lateinit var binding: ActivityDetailMessages5Binding
    private val chatList = mutableListOf<ChatMessage>()
    private lateinit var adapter: ChatAdapter
    private lateinit var fusedLocationClient: FusedLocationProviderClient

    private val requestPermissionLauncher =
        registerForActivityResult(ActivityResultContracts.RequestPermission()) { isGranted ->
            if (isGranted) getCurrentLocation()
            else Toast.makeText(this, "Izin lokasi ditolak", Toast.LENGTH_SHORT).show()
        }

    private val imagePickerLauncher =
        registerForActivityResult(ActivityResultContracts.StartActivityForResult()) { result ->
            if (result.resultCode == Activity.RESULT_OK) {
                result.data?.data?.let { uri ->
                    chatList.add(ChatMessage(uri.toString(), isFromUser = true, isImage = true))
                    adapter.notifyItemInserted(chatList.size - 1)
                    binding.rvChat.scrollToPosition(chatList.size - 1)
                }
            }
        }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityDetailMessages5Binding.inflate(layoutInflater)
        setContentView(binding.root)

        // Toolbar setup
        setSupportActionBar(binding.toolbarNonFreeFood)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        supportActionBar?.title = "Chat"

        // Get data
        val seller = intent.getSerializableExtra("message_data") as? DataMessages
        seller?.let {
            supportActionBar?.title = it.nameSeller
            chatList.add(ChatMessage(it.message, isFromUser = false))
        }

        // RecyclerView setup
        adapter = ChatAdapter(chatList)
        binding.rvChat.layoutManager = LinearLayoutManager(this)
        binding.rvChat.adapter = adapter

        // Location Client
        fusedLocationClient = LocationServices.getFusedLocationProviderClient(this)

        // Send message button
        binding.btnSend.setOnClickListener {
            val msg = binding.etMessage.text.toString().trim()
            if (msg.isNotEmpty()) {
                chatList.add(ChatMessage(msg, isFromUser = true))
                adapter.notifyItemInserted(chatList.size - 1)
                binding.etMessage.text.clear()
                binding.rvChat.scrollToPosition(chatList.size - 1)
            }
        }

        // Location button
        binding.btnLocation.setOnClickListener {
            checkLocationPermission()
        }

        // Image button
        binding.btnImage.setOnClickListener {
            val intent = Intent(Intent.ACTION_PICK).apply {
                type = "image/png"
            }
            imagePickerLauncher.launch(intent)
        }
    }

    override fun onSupportNavigateUp(): Boolean {
        onBackPressed()
        return true
    }

    private fun checkLocationPermission() {
        when {
            ActivityCompat.checkSelfPermission(this, Manifest.permission.ACCESS_FINE_LOCATION) == PackageManager.PERMISSION_GRANTED -> getCurrentLocation()
            ActivityCompat.shouldShowRequestPermissionRationale(this, Manifest.permission.ACCESS_FINE_LOCATION) -> {
                Toast.makeText(this, "Izin lokasi diperlukan", Toast.LENGTH_SHORT).show()
                requestPermissionLauncher.launch(Manifest.permission.ACCESS_FINE_LOCATION)
            }
            else -> requestPermissionLauncher.launch(Manifest.permission.ACCESS_FINE_LOCATION)
        }
    }

    private fun getCurrentLocation() {
        fusedLocationClient.getCurrentLocation(Priority.PRIORITY_HIGH_ACCURACY, null)
            .addOnSuccessListener { location ->
                if (location != null) {
                    val url = "https://www.google.com/maps?q=${location.latitude},${location.longitude}"
                    chatList.add(ChatMessage(url, isFromUser = true, isLocation = true))
                    adapter.notifyItemInserted(chatList.size - 1)
                    binding.rvChat.scrollToPosition(chatList.size - 1)
                } else {
                    Toast.makeText(this, "Lokasi tidak ditemukan", Toast.LENGTH_SHORT).show()
                }
            }
            .addOnFailureListener {
                Toast.makeText(this, "Gagal mendapatkan lokasi", Toast.LENGTH_SHORT).show()
            }
    }
}
