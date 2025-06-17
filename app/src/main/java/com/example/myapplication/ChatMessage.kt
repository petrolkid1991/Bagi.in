package com.example.myapplication

data class ChatMessage(
    val message: String,                // teks atau URL
    val isFromUser: Boolean,           // true = user, false = lawan bicara
    val isLocation: Boolean = false,   // jika ini adalah lokasi
    val isImage: Boolean = false       // jika ini adalah gambar
)
