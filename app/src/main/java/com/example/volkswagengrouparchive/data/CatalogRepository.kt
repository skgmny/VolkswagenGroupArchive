package com.example.volkswagengrouparchive.data

import com.example.volkswagengrouparchive.network.CatalogApiService

interface CatalogRepository {
    suspend fun getBrands(): List<Brand>
}

class NetworkCatalogRepository(
    private val api: CatalogApiService
) : CatalogRepository {
    override suspend fun getBrands(): List<Brand> = api.getBrands()
}
