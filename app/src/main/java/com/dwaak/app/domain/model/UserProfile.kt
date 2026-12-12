package com.dwaak.app.domain.model

data class UserProfile(
    val id: Int = 1,
    val name: String,
    val age: Int,
    val gender: Gender,
    val pregnancyStatus: PregnancyStatus?,
    val diseases: List<String>,
    val allergies: List<String>,
    val currentMedications: List<String>,
    val createdAt: Long = System.currentTimeMillis()
)

enum class Gender(val label: String, val emoji: String) {
    MALE("ذكر", "👨"),
    FEMALE("أنثى", "👩")
}

enum class PregnancyStatus(val label: String, val emoji: String) {
    NONE("عادية", "✅"),
    PREGNANT("حامل", "🤰"),
    BREASTFEEDING("مرضع", "👶")
}

object DiseaseOptions {
    val options = listOf(
        "diabetes" to ("السكري" to "🩸"),
        "hypertension" to ("الضغط" to "💓"),
        "asthma" to ("الربو" to "🫁"),
        "kidney" to ("مشاكل الكلى" to "🫘"),
        "liver" to ("مشاكل الكبد" to "🟤"),
        "heart" to ("أمراض القلب" to "❤️"),
        "ulcer" to ("قرحة المعدة" to "🔥")
    )
}

object AllergyOptions {
    val options = listOf(
        "penicillin" to "Penicillin",
        "paracetamol" to "Paracétamol",
        "ibuprofen" to "Ibuprofène",
        "aspirin" to "Aspirine",
        "sulfa" to "Sulfamides"
    )
}

object MedicationOptions {
    val options = listOf(
        "metformin" to ("Metformine" to "السكري"),
        "amlodipine" to ("Amlodipine" to "الضغط"),
        "insulin" to ("Insuline" to "السكري"),
        "warfarin" to ("Warfarine" to "مميع الدم"),
        "ventolin" to ("Ventoline" to "الربو"),
        "omeprazole" to ("Omeprazole" to "المعدة")
    )
}
