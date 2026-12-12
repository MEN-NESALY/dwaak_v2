package com.dwaak.app.data.remote.dto

data class PrescriptionDto(
    val id: String = "",
    val doctorName: String = "",
    val date: Long = 0,
    val imageUrl: String = "",
    val medications: List<MedicationDto> = emptyList(),
    val notes: String = "",
    val createdAt: Long = System.currentTimeMillis()
)

data class MedicationDto(
    val name: String = "",
    val dosage: String = "",
    val frequency: String = ""
)
