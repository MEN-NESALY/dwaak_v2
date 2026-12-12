package com.dwaak.app.data.remote

import android.net.Uri
import com.dwaak.app.data.remote.dto.DrugDto
import com.dwaak.app.data.remote.dto.PrescriptionDto
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.storage.FirebaseStorage
import kotlinx.coroutines.tasks.await
import java.io.File
import javax.inject.Inject

class FirebaseDataSource @Inject constructor(
    private val firestore: FirebaseFirestore,
    private val storage: FirebaseStorage
) {
    companion object {
        private const val DRUGS_COLLECTION = "drugs"
        private const val PRESCRIPTIONS_COLLECTION = "prescriptions"
        private const val PRESCRIPTIONS_IMAGES_FOLDER = "prescription_images"
    }

    suspend fun getDrugs(): List<DrugDto> {
        return try {
            val snapshot = firestore.collection(DRUGS_COLLECTION).get().await()
            snapshot.documents.mapNotNull { doc ->
                doc.toObject(DrugDto::class.java)
            }
        } catch (e: Exception) {
            e.printStackTrace()
            emptyList()
        }
    }

    suspend fun getDrugByBarcode(barcode: String): DrugDto? {
        return try {
            val snapshot = firestore.collection(DRUGS_COLLECTION)
                .whereEqualTo("barcode", barcode)
                .limit(1)
                .get()
                .await()

            snapshot.documents.firstOrNull()?.toObject(DrugDto::class.java)
        } catch (e: Exception) {
            e.printStackTrace()
            null
        }
    }

    suspend fun uploadPrescriptionImage(imageFile: File, prescriptionId: String): String? {
        return try {
            val storageRef = storage.reference
                .child(PRESCRIPTIONS_IMAGES_FOLDER)
                .child("$prescriptionId.jpg")

            storageRef.putFile(Uri.fromFile(imageFile)).await()
            val downloadUrl = storageRef.downloadUrl.await()

            downloadUrl.toString()
        } catch (e: Exception) {
            e.printStackTrace()
            null
        }
    }

    suspend fun savePrescription(prescription: PrescriptionDto): Boolean {
        return try {
            firestore.collection(PRESCRIPTIONS_COLLECTION)
                .document(prescription.id)
                .set(prescription)
                .await()
            true
        } catch (e: Exception) {
            e.printStackTrace()
            false
        }
    }
}
