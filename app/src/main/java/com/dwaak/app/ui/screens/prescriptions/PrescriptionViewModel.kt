package com.dwaak.app.ui.screens.prescriptions

// ⚠️ هذا الملف فيه الكود كامل فالرد السابق
// انسخو من قسم "الوصفات" - PrescriptionViewModel.kt

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.dwaak.app.data.repository.PrescriptionRepository
import com.dwaak.app.domain.model.Prescription
import com.dwaak.app.domain.model.PrescriptionMedication
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class PrescriptionViewModel @Inject constructor(
    private val prescriptionRepository: PrescriptionRepository
) : ViewModel() {

    val prescriptions = prescriptionRepository.getAllPrescriptions()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    private val _doctorName = MutableStateFlow("")
    val doctorName = _doctorName.asStateFlow()

    private val _notes = MutableStateFlow("")
    val notes = _notes.asStateFlow()

    private val _medications = MutableStateFlow<List<PrescriptionMedication>>(emptyList())
    val medications = _medications.asStateFlow()

    private val _capturedImagePath = MutableStateFlow<String?>(null)
    val capturedImagePath = _capturedImagePath.asStateFlow()

    private val _isSaving = MutableStateFlow(false)
    val isSaving = _isSaving.asStateFlow()

    fun onDoctorNameChanged(value: String) {
        _doctorName.value = value
    }

    fun onNotesChanged(value: String) {
        _notes.value = value
    }

    fun onImageCaptured(path: String) {
        _capturedImagePath.value = path
    }

    fun addMedication(name: String, dosage: String, frequency: String) {
        _medications.value = _medications.value + PrescriptionMedication(
            name = name,
            dosage = dosage,
            frequency = frequency
        )
    }

    fun removeMedication(index: Int) {
        _medications.value = _medications.value.filterIndexed { i, _ -> i != index }
    }

    fun savePrescription(onComplete: () -> Unit) {
        val imagePath = _capturedImagePath.value ?: return

        viewModelScope.launch {
            _isSaving.value = true

            try {
                prescriptionRepository.savePrescription(
                    doctorName = _doctorName.value,
                    imagePath = imagePath,
                    medications = _medications.value,
                    notes = _notes.value
                )
                onComplete()
            } finally {
                _isSaving.value = false
            }
        }
    }

    fun deletePrescription(prescription: Prescription) {
        viewModelScope.launch {
            prescriptionRepository.deletePrescription(prescription)
        }
    }
}
