package com.dwaak.app.domain.usecase

import com.dwaak.app.domain.model.*
import javax.inject.Inject

class CheckDrugSafetyUseCase @Inject constructor() {

    operator fun invoke(drug: Drug, profile: UserProfile): List<SafetyAlert> {
        val alerts = mutableListOf<SafetyAlert>()

        // 1. التحقق من الحساسية
        drug.allergyTriggers.forEach { trigger ->
            if (profile.allergies.contains(trigger)) {
                alerts.add(
                    SafetyAlert(
                        level = AlertLevel.DANGER,
                        title = "⛔ حساسية من $trigger",
                        message = "عندك حساسية من هاد المادة. هاد الدواء خطر عليك، ما تاخدوش!"
                    )
                )
            }
        }

        // 2. التحقق من الأمراض المزمنة
        drug.contraindicatedDiseases.forEach { disease ->
            if (profile.diseases.contains(disease)) {
                alerts.add(
                    SafetyAlert(
                        level = AlertLevel.DANGER,
                        title = "⚠️ تنبيه: ${getDiseaseNameAr(disease)}",
                        message = "عندك ${getDiseaseNameAr(disease)}. هاد الدواء ممكن يزيد المشكلة. استشر الطبيب."
                    )
                )
            }
        }

        // 3. التحقق من الحمل
        if (profile.pregnancyStatus == PregnancyStatus.PREGNANT && !drug.pregnancySafe) {
            alerts.add(
                SafetyAlert(
                    level = AlertLevel.DANGER,
                    title = "🤰 ممنوع أثناء الحمل",
                    message = "هاد الدواء ممنوع فالفترة ديال الحمل. راجعي الطبيبة ديالك."
                )
            )
        }

        // 4. التحقق من الرضاعة
        if (profile.pregnancyStatus == PregnancyStatus.BREASTFEEDING && !drug.breastfeedingSafe) {
            alerts.add(
                SafetyAlert(
                    level = AlertLevel.WARNING,
                    title = "👶 تنبيه: الرضاعة",
                    message = "هاد الدواء يقدر يعدّي للحليب. استشري الطبيبة."
                )
            )
        }

        // 5. التحقق من التفاعلات مع الأدوية الحالية
        if (profile.currentMedications.contains("warfarin") &&
            drug.interactions.any { it.contains("warfarin", ignoreCase = true) }) {
            alerts.add(
                SafetyAlert(
                    level = AlertLevel.DANGER,
                    title = "💊 تفاعل خطر مع Warfarine",
                    message = "كتاخد مميع الدم. هاد الدواء كيضاعف خطر النزيف. راجع الطبيب فوراً!"
                )
            )
        }

        if (profile.currentMedications.contains("amlodipine") &&
            drug.interactions.any { it.contains("الضغط") }) {
            alerts.add(
                SafetyAlert(
                    level = AlertLevel.WARNING,
                    title = "💊 تفاعل مع دواء الضغط",
                    message = "هاد الدواء كينقص من فعالية دواء الضغط اللي كتاخد."
                )
            )
        }

        // إذا ما كاين حتى مشكل
        if (alerts.isEmpty()) {
            alerts.add(
                SafetyAlert(
                    level = AlertLevel.SAFE,
                    title = "✅ آمن بالنسبة ليك",
                    message = "ما لقينا حتى تفاعل مع الملف الطبي ديالك. ولكن ديما احترم الجرعة!"
                )
            )
        }

        return alerts
    }

    private fun getDiseaseNameAr(disease: String): String = when (disease) {
        "diabetes" -> "السكري"
        "hypertension" -> "الضغط"
        "asthma" -> "الربو"
        "kidney" -> "مشاكل الكلى"
        "liver" -> "مشاكل الكبد"
        "heart" -> "أمراض القلب"
        "ulcer" -> "قرحة المعدة"
        else -> disease
    }
}
