package com.dwaak.app.data.local

import com.dwaak.app.data.local.entity.DrugEntity
import com.dwaak.app.data.local.entity.PrescriptionEntity
import com.dwaak.app.data.local.entity.UserProfileEntity
import com.dwaak.app.domain.model.*
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken

private val gson = Gson()

fun DrugEntity.toDomain(): Drug {
    return Drug(
        barcode = barcode,
        name = name,
        nameAr = nameAr,
        activeIngredient = activeIngredient,
        dosage = dosage,
        indications = gson.fromJson(indications, object : TypeToken<List<String>>() {}.type),
        storage = storage,
        requiresPrescription = requiresPrescription,
        price = price,
        sideEffects = gson.fromJson(sideEffects, object : TypeToken<List<String>>() {}.type),
        interactions = gson.fromJson(interactions, object : TypeToken<List<String>>() {}.type),
        allergyTriggers = gson.fromJson(allergyTriggers, object : TypeToken<List<String>>() {}.type),
        contraindicatedDiseases = gson.fromJson(contraindicatedDiseases, object : TypeToken<List<String>>() {}.type),
        pregnancySafe = pregnancySafe,
        breastfeedingSafe = breastfeedingSafe,
        alternatives = gson.fromJson(alternatives, object : TypeToken<List<AlternativeDrug>>() {}.type)
    )
}

fun UserProfileEntity.toDomain(): UserProfile {
    return UserProfile(
        id = id,
        name = name,
        age = age,
        gender = Gender.valueOf(gender),
        pregnancyStatus = pregnancyStatus?.let { PregnancyStatus.valueOf(it) },
        diseases = gson.fromJson(diseases, object : TypeToken<List<String>>() {}.type),
        allergies = gson.fromJson(allergies, object : TypeToken<List<String>>() {}.type),
        currentMedications = gson.fromJson(currentMedications, object : TypeToken<List<String>>() {}.type),
        createdAt = createdAt
    )
}

fun PrescriptionEntity.toDomain(): Prescription {
    return Prescription(
        id = id,
        doctorName = doctorName,
        date = date,
        imagePath = imagePath,
        imageUrl = imageUrl,
        medications = gson.fromJson(medications, object : TypeToken<List<PrescriptionMedication>>() {}.type),
        notes = notes,
        isSynced = isSynced
    )
}

fun Prescription.toEntity(): PrescriptionEntity {
    return PrescriptionEntity(
        id = id,
        doctorName = doctorName,
        date = date,
        imagePath = imagePath,
        imageUrl = imageUrl,
        medications = gson.toJson(medications),
        notes = notes,
        isSynced = isSynced
    )
}
