package com.dwaak.app.ui.screens.onboarding

// ⚠️ هذا الملف فيه الكود كامل فالرد السابق
// انسخو من قسم "Onboarding" - OnboardingViewModel.kt

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.dwaak.app.data.repository.UserRepository
import com.dwaak.app.domain.model.Gender
import com.dwaak.app.domain.model.PregnancyStatus
import com.dwaak.app.domain.model.UserProfile
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class OnboardingViewModel @Inject constructor(
    private val userRepository: UserRepository
) : ViewModel() {

    private val _currentStep = MutableStateFlow(0)
    val currentStep = _currentStep.asStateFlow()

    private val _name = MutableStateFlow("")
    val name = _name.asStateFlow()

    private val _age = MutableStateFlow("")
    val age = _age.asStateFlow()

    private val _gender = MutableStateFlow<Gender?>(null)
    val gender = _gender.asStateFlow()

    private val _pregnancyStatus = MutableStateFlow<PregnancyStatus?>(null)
    val pregnancyStatus = _pregnancyStatus.asStateFlow()

    private val _selectedDiseases = MutableStateFlow<Set<String>>(emptySet())
    val selectedDiseases = _selectedDiseases.asStateFlow()

    private val _selectedAllergies = MutableStateFlow<Set<String>>(emptySet())
    val selectedAllergies = _selectedAllergies.asStateFlow()

    private val _selectedMedications = MutableStateFlow<Set<String>>(emptySet())
    val selectedMedications = _selectedMedications.asStateFlow()

    private val _isSaving = MutableStateFlow(false)
    val isSaving = _isSaving.asStateFlow()

    private val _error = MutableStateFlow<String?>(null)
    val error = _error.asStateFlow()

    fun onNameChanged(value: String) {
        _name.value = value
        _error.value = null
    }

    fun onAgeChanged(value: String) {
        _age.value = value
        _error.value = null
    }

    fun onGenderSelected(value: Gender) {
        _gender.value = value
        _error.value = null
    }

    fun onPregnancyStatusSelected(value: PregnancyStatus) {
        _pregnancyStatus.value = value
    }

    fun toggleDisease(disease: String) {
        _selectedDiseases.value = if (_selectedDiseases.value.contains(disease)) {
            _selectedDiseases.value - disease
        } else {
            _selectedDiseases.value + disease
        }
    }

    fun toggleAllergy(allergy: String) {
        _selectedAllergies.value = if (_selectedAllergies.value.contains(allergy)) {
            _selectedAllergies.value - allergy
        } else {
            _selectedAllergies.value + allergy
        }
    }

    fun toggleMedication(medication: String) {
        _selectedMedications.value = if (_selectedMedications.value.contains(medication)) {
            _selectedMedications.value - medication
        } else {
            _selectedMedications.value + medication
        }
    }

    fun canProceed(): Boolean = when (_currentStep.value) {
        0 -> _name.value.isNotBlank() &&
             _age.value.isNotBlank() &&
             _gender.value != null
        else -> true
    }

    fun nextStep() {
        if (_currentStep.value < 2 && canProceed()) {
            _currentStep.value += 1
        }
    }

    fun previousStep() {
        if (_currentStep.value > 0) {
            _currentStep.value -= 1
        }
    }

    fun saveProfile(onComplete: () -> Unit) {
        if (!canProceed()) {
            _error.value = "من فضلك كمل المعلومات الأساسية"
            return
        }

        viewModelScope.launch {
            _isSaving.value = true

            try {
                val profile = UserProfile(
                    name = _name.value.trim(),
                    age = _age.value.toIntOrNull() ?: 0,
                    gender = _gender.value ?: Gender.MALE,
                    pregnancyStatus = _pregnancyStatus.value,
                    diseases = _selectedDiseases.value.toList(),
                    allergies = _selectedAllergies.value.toList(),
                    currentMedications = _selectedMedications.value.toList()
                )

                userRepository.saveProfile(profile)
                onComplete()
            } catch (e: Exception) {
                _error.value = "وقع مشكل: ${e.message}"
            } finally {
                _isSaving.value = false
            }
        }
    }
}
