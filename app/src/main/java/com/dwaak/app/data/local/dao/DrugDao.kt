package com.dwaak.app.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.dwaak.app.data.local.entity.DrugEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface DrugDao {

    @Query("SELECT * FROM drugs WHERE barcode = :barcode")
    suspend fun getDrugByBarcode(barcode: String): DrugEntity?

    @Query("""
        SELECT * FROM drugs 
        WHERE name LIKE '%' || :query || '%' 
           OR nameAr LIKE '%' || :query || '%' 
           OR activeIngredient LIKE '%' || :query || '%'
        ORDER BY name
    """)
    fun searchDrugs(query: String): Flow<List<DrugEntity>>

    @Query("SELECT * FROM drugs ORDER BY name")
    fun getAllDrugs(): Flow<List<DrugEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(drugs: List<DrugEntity>)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(drug: DrugEntity)

    @Query("SELECT COUNT(*) FROM drugs")
    suspend fun getCount(): Int

    @Query("DELETE FROM drugs")
    suspend fun deleteAll()
}
