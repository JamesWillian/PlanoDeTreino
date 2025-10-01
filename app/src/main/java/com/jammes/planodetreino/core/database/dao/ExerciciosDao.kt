package com.jammes.planodetreino.core.database.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import com.jammes.planodetreino.core.database.entity.ExercicioEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface ExerciciosDao {
    @Insert
    suspend fun insert(ex: ExercicioEntity): Long
    @Update
    suspend fun update(ex: ExercicioEntity)
    @Query("DELETE FROM exercicios WHERE id = :id") suspend fun delete(id: Long)

    @Query("SELECT * FROM exercicios WHERE id = :id LIMIT 1")
    suspend fun getById(id: Long): ExercicioEntity?

    @Query("SELECT * FROM exercicios ORDER BY nome ASC")
    fun observeAll(): Flow<List<ExercicioEntity>>

    @Query("SELECT * FROM exercicios WHERE nome LIKE '%' || :q || '%' ORDER BY nome ASC")
    fun searchByName(q: String): Flow<List<ExercicioEntity>>
}