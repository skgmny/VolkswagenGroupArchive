package com.example.volkswagengrouparchive.network

import com.example.volkswagengrouparchive.data.Brand
import retrofit2.http.GET

interface CatalogApiService {
    @GET("car.json")
    suspend fun getBrands(): List<Brand>
}
