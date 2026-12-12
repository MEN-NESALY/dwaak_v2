package com.dwaak.app.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import com.dwaak.app.data.local.dao.DrugDao
import com.dwaak.app.data.local.dao.PrescriptionDao
import com.dwaak.app.data.local.dao.UserProfileDao
import com.dwaak.app.data.local.entity.DrugEntity
import com.dwaak.app.data.local.entity.PrescriptionEntity
import com.dwaak.app.data.local.entity.UserProfileEntity

@Database(
    entities = [
        DrugEntity::class,
        UserProfileEntity::class,
        PrescriptionEntity::class
    ],
    version = 1,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun drugDao(): DrugDao
    abstract fun userProfileDao(): UserProfileDao
    abstract fun prescriptionDao(): PrescriptionDao
}
