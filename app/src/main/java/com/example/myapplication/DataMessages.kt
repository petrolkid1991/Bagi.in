package com.example.myapplication

import java.io.Serializable

data class DataMessages(
    val id: Int,
    val nameSeller: String,
    val message: String
) : Serializable
