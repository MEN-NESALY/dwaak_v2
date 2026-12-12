package com.dwaak.app.di

import android.content.Context
import androidx.room.Room
import com.dwaak.app.data.local.AppDatabase
import com.dwaak.app.data.local.dao.DrugDao
import com.dwaak.app.data.local.dao.PrescriptionDao
import com.dwaak.app.data.local.dao.UserProfileDao
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {

    @Provides
    @Singleton
    fun provideDatabase(@ApplicationContext context: Context): AppDatabase {
        return Room.databaseBuilder(
            context,
            AppDatabase::class.java,
            "dwaak_database"
        ).build()
    }

    @Provides
    fun provideDrugDao(db: AppDatabase): DrugDao = db.drugDao()

    @Provides
    fun provideUserProfileDao(db: AppDatabase): UserProfileDao = db.userProfileDao()

    @Provides
    fun providePrescriptionDao(db: AppDatabase): PrescriptionDao = db.prescriptionDao()
}
