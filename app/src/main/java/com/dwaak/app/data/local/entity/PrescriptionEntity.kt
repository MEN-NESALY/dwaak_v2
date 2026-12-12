package com.dwaak.app.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "prescriptions")
data class PrescriptionEntity(
    @PrimaryKey val id: String,
    val doctorName: String,
    val date: Long,
    val imagePath: String,
    val imageUrl: String?,
    val medications: String,
    val notes: String,
    val isSynced: Boolean
)
