package com.example.volkswagengrouparchive.data

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class Vehicle(
    val id: String,
    val name: String,
    val description: String,
    val specs: String,
    val detail: String,
    @SerialName("img_src") val imageUrl: String
)
