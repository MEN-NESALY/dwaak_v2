package com.dwaak.app.data.repository

import com.dwaak.app.data.local.dao.DrugDao
import com.dwaak.app.data.local.toDomain
import com.dwaak.app.data.seed.DrugSeedData
import com.dwaak.app.domain.model.Drug
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class DrugRepository @Inject constructor(
    private val drugDao: DrugDao
) {
    suspend fun getDrugByBarcode(barcode: String): Drug? {
        return drugDao.getDrugByBarcode(barcode)?.toDomain()
    }

    fun searchDrugs(query: String): Flow<List<Drug>> {
        return if (query.isBlank()) {
            drugDao.getAllDrugs().map { entities ->
                entities.map { it.toDomain() }
            }
        } else {
            drugDao.searchDrugs(query).map { entities ->
                entities.map { it.toDomain() }
            }
        }
    }

    suspend fun seedDrugsIfNeeded() {
        val count = drugDao.getCount()
        if (count == 0) {
            drugDao.insertAll(DrugSeedData.getSeedDrugs())
        }
    }
}
