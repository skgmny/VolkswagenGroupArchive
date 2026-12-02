package com.example.volkswagengrouparchive.ui

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.volkswagengrouparchive.data.AppContainer
import com.example.volkswagengrouparchive.data.Brand
import com.example.volkswagengrouparchive.data.CatalogRepository
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.launch

class GroupViewModel(private val repository: CatalogRepository) : ViewModel() {
    var catalogState by mutableStateOf<CatalogState>(CatalogState.Loading)
        private set

    init {
        loadCatalog()
    }

    fun retry() {
        if (catalogState == CatalogState.Error) {
            loadCatalog()
        }
    }

    private fun loadCatalog() {
        catalogState = CatalogState.Loading
        viewModelScope.launch {
            catalogState = try {
                CatalogState.Success(repository.getBrands())
            } catch (error: CancellationException) {
                throw error
            } catch (_: Exception) {
                CatalogState.Error
            }
        }
    }

    val selectedBrandVehicles
        get() = (catalogState as? CatalogState.Success)?.brands
            ?.find { it.id == selectedBrandId }?.vehicles.orEmpty()

    var selectedBrandId by mutableStateOf<String?>(null)
        private set

    fun selectBrand(brandId: String) {
        selectedBrandId = brandId
    }
    var selectedVehicleId by mutableStateOf<String?>(null)
        private set

    fun selectVehicle(vehicleId: String) {
        selectedVehicleId = vehicleId
    }

    val selectedVehicle
        get() = selectedBrandVehicles.find { vehicle ->
            vehicle.id == selectedVehicleId
        }

    var favoriteVehicleIds by mutableStateOf(setOf<String>())
        private set

    fun toggleFavorite(vehicleId: String) {
        favoriteVehicleIds = if (vehicleId in favoriteVehicleIds) {
            favoriteVehicleIds - vehicleId
        } else {
            favoriteVehicleIds + vehicleId
        }
    }

    companion object {
        val Factory = viewModelFactory {
            initializer { GroupViewModel(AppContainer.catalogRepository) }
        }
    }
}

sealed interface CatalogState {
    data object Loading : CatalogState
    data class Success(val brands: List<Brand>) : CatalogState
    data object Error : CatalogState
}