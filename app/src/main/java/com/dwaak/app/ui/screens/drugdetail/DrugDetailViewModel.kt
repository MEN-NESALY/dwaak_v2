package com.dwaak.app.ui.screens.drugdetail

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.dwaak.app.data.repository.DrugRepository
import com.dwaak.app.data.repository.UserRepository
import com.dwaak.app.domain.model.Drug
import com.dwaak.app.domain.model.SafetyAlert
import com.dwaak.app.domain.usecase.CheckDrugSafetyUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class DrugDetailViewModel @Inject constructor(
    savedStateHandle: SavedStateHandle,
    private val drugRepository: DrugRepository,
    private val userRepository: UserRepository,
    private val checkDrugSafety: CheckDrugSafetyUseCase
) : ViewModel() {

    private val barcode: String = savedStateHandle.get<String>("barcode") ?: ""

    private val _drug = MutableStateFlow<Drug?>(null)
    val drug = _drug.asStateFlow()

    private val _safetyAlerts = MutableStateFlow<List<SafetyAlert>>(emptyList())
    val safetyAlerts = _safetyAlerts.asStateFlow()

    private val _isLoading = MutableStateFlow(true)
    val isLoading = _isLoading.asStateFlow()

    init {
        loadDrug()
    }

    private fun loadDrug() {
        viewModelScope.launch {
            _isLoading.value = true

            val drug = drugRepository.getDrugByBarcode(barcode)
            _drug.value = drug

            drug?.let { d ->
                userRepository.getProfile().first()?.let { profile ->
                    _safetyAlerts.value = checkDrugSafety(d, profile)
                }
            }

            _isLoading.value = false
        }
    }
}
