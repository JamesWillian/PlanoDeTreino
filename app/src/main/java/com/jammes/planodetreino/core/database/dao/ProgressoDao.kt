package com.jammes.planodetreino.core.database.dao

import androidx.room.*
import kotlinx.coroutines.flow.Flow
import kotlinx.datetime.LocalDate
import com.jammes.planodetreino.core.database.entity.MedidaCorporalEntity

@Dao
interface ProgressoDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertMedida(medida: MedidaCorporalEntity): Long

    @Query("DELETE FROM medidas_corporais WHERE id = :id")
    suspend fun deleteMedida(id: Long)

    @Query("SELECT * FROM medidas_corporais WHERE data = :data LIMIT 1")
    suspend fun obterPorData(data: LocalDate): MedidaCorporalEntity?

    @Query("SELECT * FROM medidas_corporais ORDER BY data DESC")
    fun observarTodas(): Flow<List<MedidaCorporalEntity>>

    @Query("SELECT * FROM medidas_corporais ORDER BY data DESC LIMIT 1")
    fun observarUltima(): Flow<MedidaCorporalEntity?>

    @Query("SELECT * FROM medidas_corporais WHERE data BETWEEN :inicio AND :fim ORDER BY data ASC")
    fun observarEntre(inicio: LocalDate, fim: LocalDate): Flow<List<MedidaCorporalEntity>>
}
