package com.dwaak.app.domain.model

data class Prescription(
    val id: String,
    val doctorName: String,
    val date: Long,
    val imagePath: String,
    val imageUrl: String?,
    val medications: List<PrescriptionMedication>,
    val notes: String,
    val isSynced: Boolean
)

data class PrescriptionMedication(
    val name: String,
    val dosage: String,
    val frequency: String
)
