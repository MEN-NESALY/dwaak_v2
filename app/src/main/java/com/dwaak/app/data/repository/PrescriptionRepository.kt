package com.dwaak.app.data.repository

import com.dwaak.app.data.local.dao.PrescriptionDao
import com.dwaak.app.data.local.toDomain
import com.dwaak.app.data.local.toEntity
import com.dwaak.app.domain.model.Prescription
import com.dwaak.app.domain.model.PrescriptionMedication
import com.google.gson.Gson
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import java.util.UUID
import javax.inject.Inject

class PrescriptionRepository @Inject constructor(
    private val prescriptionDao: PrescriptionDao,
    private val gson: Gson
) {
    fun getAllPrescriptions(): Flow<List<Prescription>> {
        return prescriptionDao.getAllPrescriptions().map { entities ->
            entities.map { it.toDomain() }
        }
    }

    suspend fun getPrescriptionById(id: String): Prescription? {
        return prescriptionDao.getPrescriptionById(id)?.toDomain()
    }

    suspend fun savePrescription(
        doctorName: String,
        imagePath: String,
        medications: List<PrescriptionMedication>,
        notes: String
    ): String {
        val id = UUID.randomUUID().toString()

        prescriptionDao.insert(
            Prescription(
                id = id,
                doctorName = doctorName,
                date = System.currentTimeMillis(),
                imagePath = imagePath,
                imageUrl = null,
                medications = medications,
                notes = notes,
                isSynced = false
            ).toEntity()
        )

        return id
    }

    suspend fun deletePrescription(prescription: Prescription) {
        prescriptionDao.delete(prescription.toEntity())
    }

    suspend fun markAsSynced(id: String) {
        prescriptionDao.markAsSynced(id)
    }

    suspend fun getUnsyncedPrescriptions(): List<Prescription> {
        return prescriptionDao.getUnsyncedPrescriptions().map { it.toDomain() }
    }
}
