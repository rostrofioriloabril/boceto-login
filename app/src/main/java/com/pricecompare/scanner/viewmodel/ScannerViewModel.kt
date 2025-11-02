package com.pricecompare.scanner.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.pricecompare.scanner.model.PriceComparison
import com.pricecompare.scanner.model.Product
import com.pricecompare.scanner.network.PriceComparisonService
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

sealed class ScannerUiState {
    object Idle : ScannerUiState()
    object Scanning : ScannerUiState()
    object Loading : ScannerUiState()
    data class Success(val comparison: PriceComparison) : ScannerUiState()
    data class Error(val message: String) : ScannerUiState()
}

class ScannerViewModel : ViewModel() {
    private val priceService = PriceComparisonService()
    
    private val _uiState = MutableStateFlow<ScannerUiState>(ScannerUiState.Idle)
    val uiState: StateFlow<ScannerUiState> = _uiState.asStateFlow()
    
    private val _scannedHistory = MutableStateFlow<List<PriceComparison>>(emptyList())
    val scannedHistory: StateFlow<List<PriceComparison>> = _scannedHistory.asStateFlow()

    fun onBarcodeScanned(barcode: String) {
        if (barcode.isBlank()) return
        
        viewModelScope.launch {
            try {
                _uiState.value = ScannerUiState.Loading
                
                val product = priceService.comparePrice(barcode)
                
                if (product.prices.isEmpty()) {
                    _uiState.value = ScannerUiState.Error("No se encontraron precios para este producto")
                } else {
                    val comparison = PriceComparison.from(product)
                    _uiState.value = ScannerUiState.Success(comparison)
                    
                    _scannedHistory.value = listOf(comparison) + _scannedHistory.value
                }
            } catch (e: Exception) {
                _uiState.value = ScannerUiState.Error("Error al buscar precios: ${e.message}")
            }
        }
    }
    
    fun resetToScanning() {
        _uiState.value = ScannerUiState.Scanning
    }
    
    fun resetToIdle() {
        _uiState.value = ScannerUiState.Idle
    }
}
