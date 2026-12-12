package com.dwaak.app.domain.model

data class Drug(
    val barcode: String,
    val name: String,
    val nameAr: String,
    val activeIngredient: String,
    val dosage: String,
    val indications: List<String>,
    val storage: String,
    val requiresPrescription: Boolean,
    val price: String,
    val sideEffects: List<String>,
    val interactions: List<String>,
    val allergyTriggers: List<String>,
    val contraindicatedDiseases: List<String>,
    val pregnancySafe: Boolean,
    val breastfeedingSafe: Boolean,
    val alternatives: List<AlternativeDrug>
)

data class AlternativeDrug(
    val name: String,
    val price: String,
    val inStock: Boolean
)
