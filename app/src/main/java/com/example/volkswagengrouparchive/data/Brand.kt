package com.example.volkswagengrouparchive.data

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class Brand(
    val id: String,
    val name: String,
    val slogan: String,
    @SerialName("img_src") val imageUrl: String,
    val vehicles: List<Vehicle>
)
