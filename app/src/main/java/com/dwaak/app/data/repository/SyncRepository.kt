package com.dwaak.app.data.repository

import com.dwaak.app.data.local.dao.DrugDao
import com.dwaak.app.data.local.entity.DrugEntity
import com.dwaak.app.data.remote.FirebaseDataSource
import com.dwaak.app.data.remote.dto.DrugDto
import com.dwaak.app.data.remote.dto.MedicationDto
import com.dwaak.app.data.remote.dto.PrescriptionDto
import com.google.gson.Gson
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.io.File
import javax.inject.Inject

class SyncRepository @Inject constructor(
    private val firebaseDataSource: FirebaseDataSource,
    private val drugDao: DrugDao,
    private val prescriptionRepository: PrescriptionRepository,
    private val gson: Gson
) {
    suspend fun syncDrugs(): Result<Int> = withContext(Dispatchers.IO) {
        try {
            val remoteDrugs = firebaseDataSource.getDrugs()

            if (remoteDrugs.isNotEmpty()) {
                val localDrugs = remoteDrugs.map { it.toEntity() }
                drugDao.insertAll(localDrugs)
                Result.success(remoteDrugs.size)
            } else {
                Result.failure(Exception("No drugs found in Firestore"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun syncPrescriptions(): Result<Int> = withContext(Dispatchers.IO) {
        try {
            val unsynced = prescriptionRepository.getUnsyncedPrescriptions()
            var syncedCount = 0

            unsynced.forEach { prescription ->
                val imageFile = File(prescription.imagePath)
                val imageUrl = if (imageFile.exists()) {
                    firebaseDataSource.uploadPrescriptionImage(imageFile, prescription.id)
                } else null

                val dto = PrescriptionDto(
                    id = prescription.id,
                    doctorName = prescription.doctorName,
                    date = prescription.date,
                    imageUrl = imageUrl ?: "",
                    medications = prescription.medications.map {
                        MedicationDto(
                            name = it.name,
                            dosage = it.dosage,
                            frequency = it.frequency
                        )
                    },
                    notes = prescription.notes
                )

                val success = firebaseDataSource.savePrescription(dto)
                if (success) {
                    prescriptionRepository.markAsSynced(prescription.id)
                    syncedCount++
                }
            }

            Result.success(syncedCount)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    private fun DrugDto.toEntity(): DrugEntity {
        return DrugEntity(
            barcode = barcode,
            name = name,
            nameAr = nameAr,
            activeIngredient = activeIngredient,
            dosage = dosage,
            indications = gson.toJson(indications),
            storage = storage,
            requiresPrescription = requiresPrescription,
            price = price,
            sideEffects = gson.toJson(sideEffects),
            interactions = gson.toJson(interactions),
            allergyTriggers = gson.toJson(allergyTriggers),
            contraindicatedDiseases = gson.toJson(contraindicatedDiseases),
            pregnancySafe = pregnancySafe,
            breastfeedingSafe = breastfeedingSafe,
            alternatives = gson.toJson(alternatives)
        )
    }
}
