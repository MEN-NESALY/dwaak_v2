package com.dwaak.app.data.seed

import com.dwaak.app.data.local.entity.DrugEntity
import com.google.gson.Gson

object DrugSeedData {

    private val gson = Gson()

    fun getSeedDrugs(): List<DrugEntity> = listOf(
        DrugEntity(
            barcode = "6111234567890",
            name = "Doliprane 1000mg",
            nameAr = "دوليبران",
            activeIngredient = "Paracétamol",
            dosage = "1000mg",
            indications = gson.toJson(listOf("الصداع", "الحمى", "آلام الأسنان", "آلام الدورة الشهرية")),
            storage = "أقل من 25 درجة، بعيداً عن الرطوبة",
            requiresPrescription = false,
            price = "22 درهم",
            sideEffects = gson.toJson(listOf("نادراً: حساسية جلدية", "احمرار الجلد")),
            interactions = gson.toJson(listOf("الكحول", "أدوية الكبد", "Warfarine")),
            allergyTriggers = gson.toJson(listOf("paracetamol")),
            contraindicatedDiseases = gson.toJson(listOf("liver")),
            pregnancySafe = true,
            breastfeedingSafe = true,
            alternatives = gson.toJson(listOf(
                mapOf("name" to "Efferalgan 1g", "price" to "24 درهم", "inStock" to true),
                mapOf("name" to "Paracétamol Biopharma", "price" to "15 درهم", "inStock" to true),
                mapOf("name" to "Dafalgan 1g", "price" to "26 درهم", "inStock" to false)
            ))
        ),
        DrugEntity(
            barcode = "6111234567891",
            name = "Augmentin 1g",
            nameAr = "أوغمانتين",
            activeIngredient = "Amoxicilline + Acide Clavulanique",
            dosage = "1g",
            indications = gson.toJson(listOf("التهابات الجهاز التنفسي", "التهاب الأذن", "التهابات الجلد", "التهاب اللوزتين")),
            storage = "أقل من 25 درجة",
            requiresPrescription = true,
            price = "85 درهم",
            sideEffects = gson.toJson(listOf("إسهال", "غثيان", "آلام البطن", "طفح جلدي")),
            interactions = gson.toJson(listOf("Méthotrexate", "مضادات التخثر")),
            allergyTriggers = gson.toJson(listOf("penicillin")),
            contraindicatedDiseases = gson.toJson(listOf("kidney", "liver")),
            pregnancySafe = true,
            breastfeedingSafe = true,
            alternatives = gson.toJson(listOf(
                mapOf("name" to "Amoxiclav 1g", "price" to "72 درهم", "inStock" to true),
                mapOf("name" to "Clamoxyl + Ac. Clav", "price" to "68 درهم", "inStock" to true)
            ))
        ),
        DrugEntity(
            barcode = "6111234567892",
            name = "Brufen 400mg",
            nameAr = "بروفين",
            activeIngredient = "Ibuprofène",
            dosage = "400mg",
            indications = gson.toJson(listOf("الآلام الخفيفة", "التهاب المفاصل", "الحمى", "آلام العضلات")),
            storage = "أقل من 30 درجة",
            requiresPrescription = false,
            price = "18 درهم",
            sideEffects = gson.toJson(listOf("آلام المعدة", "غثيان", "حرقة المعدة")),
            interactions = gson.toJson(listOf("Aspirine", "Warfarine", "أدوية الضغط", "مدرات البول")),
            allergyTriggers = gson.toJson(listOf("ibuprofen", "aspirin")),
            contraindicatedDiseases = gson.toJson(listOf("ulcer", "kidney", "heart", "hypertension")),
            pregnancySafe = false,
            breastfeedingSafe = true,
            alternatives = gson.toJson(listOf(
                mapOf("name" to "Nurofen 400", "price" to "25 درهم", "inStock" to true),
                mapOf("name" to "Ibuprofène Generic", "price" to "12 درهم", "inStock" to true)
            ))
        ),
        DrugEntity(
            barcode = "6111234567893",
            name = "Amoxil 500mg",
            nameAr = "أموكسيل",
            activeIngredient = "Amoxicilline",
            dosage = "500mg",
            indications = gson.toJson(listOf("التهاب الحلق", "التهاب الرئة", "التهاب الأذن الوسطى")),
            storage = "أقل من 25 درجة",
            requiresPrescription = true,
            price = "35 درهم",
            sideEffects = gson.toJson(listOf("إسهال", "طفح جلدي", "غثيان")),
            interactions = gson.toJson(listOf("Méthotrexate")),
            allergyTriggers = gson.toJson(listOf("penicillin")),
            contraindicatedDiseases = gson.toJson(listOf("kidney")),
            pregnancySafe = true,
            breastfeedingSafe = true,
            alternatives = gson.toJson(listOf(
                mapOf("name" to "Clamoxyl 500", "price" to "32 درهم", "inStock" to true),
                mapOf("name" to "Amoxi-Générique", "price" to "20 درهم", "inStock" to true)
            ))
        ),
        DrugEntity(
            barcode = "6111234567894",
            name = "Efferalgan Vitamine C",
            nameAr = "إيفرالغان",
            activeIngredient = "Paracétamol + Vitamine C",
            dosage = "500mg",
            indications = gson.toJson(listOf("الحمى", "الآلام", "نقص فيتامين سي")),
            storage = "أقل من 25 درجة",
            requiresPrescription = false,
            price = "28 درهم",
            sideEffects = gson.toJson(listOf("نادراً")),
            interactions = gson.toJson(listOf("الكحول")),
            allergyTriggers = gson.toJson(listOf("paracetamol")),
            contraindicatedDiseases = gson.toJson(listOf("liver", "kidney")),
            pregnancySafe = true,
            breastfeedingSafe = true,
            alternatives = gson.toJson(listOf(
                mapOf("name" to "Doliprane Vit C", "price" to "26 درهم", "inStock" to true)
            ))
        )
    )
}
