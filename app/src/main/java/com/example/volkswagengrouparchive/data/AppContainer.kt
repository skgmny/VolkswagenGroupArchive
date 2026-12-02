package com.example.volkswagengrouparchive.data

import com.example.volkswagengrouparchive.network.CatalogApiService
import com.jakewharton.retrofit2.converter.kotlinx.serialization.asConverterFactory
import kotlinx.serialization.json.Json
import okhttp3.MediaType.Companion.toMediaType
import retrofit2.Retrofit

object AppContainer {
    val catalogRepository: CatalogRepository by lazy {
        val json = Json { ignoreUnknownKeys = true }
        val api = Retrofit.Builder()
            .baseUrl("https://raw.githubusercontent.com/skgmny/VolkswagenGroupArchive/master/")
            .addConverterFactory(json.asConverterFactory("application/json".toMediaType()))
            .build()
            .create(CatalogApiService::class.java)

        NetworkCatalogRepository(api)
    }
}
