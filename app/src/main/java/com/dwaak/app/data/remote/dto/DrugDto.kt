package com.dwaak.app.data.remote.dto

data class DrugDto(
    val barcode: String = "",
    val name: String = "",
    val nameAr: String = "",
    val activeIngredient: String = "",
    val dosage: String = "",
    val indications: List<String> = emptyList(),
    val storage: String = "",
    val requiresPrescription: Boolean = false,
    val price: String = "",
    val sideEffects: List<String> = emptyList(),
    val interactions: List<String> = emptyList(),
    val allergyTriggers: List<String> = emptyList(),
    val contraindicatedDiseases: List<String> = emptyList(),
    val pregnancySafe: Boolean = true,
    val breastfeedingSafe: Boolean = true,
    val alternatives: List<AlternativeDto> = emptyList(),
    val lastUpdated: Long = 0
)

data class AlternativeDto(
    val name: String = "",
    val price: String = "",
    val inStock: Boolean = true
)
