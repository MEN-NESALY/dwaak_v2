package com.dwaak.app.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "drugs")
data class DrugEntity(
    @PrimaryKey val barcode: String,
    val name: String,
    val nameAr: String,
    val activeIngredient: String,
    val dosage: String,
    val indications: String,
    val storage: String,
    val requiresPrescription: Boolean,
    val price: String,
    val sideEffects: String,
    val interactions: String,
    val allergyTriggers: String,
    val contraindicatedDiseases: String,
    val pregnancySafe: Boolean,
    val breastfeedingSafe: Boolean,
    val alternatives: String
)
