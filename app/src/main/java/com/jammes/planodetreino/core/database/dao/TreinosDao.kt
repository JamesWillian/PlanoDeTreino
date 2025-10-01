package com.jammes.planodetreino.core.database.dao

import androidx.room.*
import com.jammes.planodetreino.ParteDoDia
import kotlinx.coroutines.flow.Flow
import com.jammes.planodetreino.core.database.entity.*

@Dao
interface TreinosDao {
    // Templates
    @Insert suspend fun insertTreino(t: TreinoEntity): Long
    @Update suspend fun updateTreino(t: TreinoEntity)
    @Query("DELETE FROM treinos WHERE id = :id") suspend fun deleteTreino(id: Long)

    @Query("SELECT * FROM treinos WHERE id = :id LIMIT 1")
    suspend fun getTreinoById(id: Long): TreinoEntity?

    @Query("SELECT * FROM treinos ORDER BY dia_semana, parte_do_dia, nome")
    fun observeTodosTemplates(): Flow<List<TreinoEntity>>

    @Query("""
        SELECT * FROM treinos 
        WHERE dia_semana = :diaSemana AND parte_do_dia = :parte 
        ORDER BY nome
    """)
    fun observeTemplatesDoDia(diaSemana: Int, parte: ParteDoDia): Flow<List<TreinoEntity>>

    // Exercícios do template (força)
    @Insert suspend fun insertTreinoEx(item: TreinoExercicioEntity): Long
    @Update suspend fun updateTreinoEx(item: TreinoExercicioEntity)
    @Query("DELETE FROM treinos_exercicios WHERE id = :id") suspend fun deleteTreinoEx(id: Long)

    @Query("SELECT * FROM treinos_exercicios WHERE treino_id = :templateId ORDER BY ordem ASC")
    fun observeExerciciosDoTemplate(templateId: Long): Flow<List<TreinoExercicioEntity>>

    // Cardio do template
    @Insert suspend fun insertTreinoCardio(tc: TreinoCardioEntity): Long
    @Update suspend fun updateTreinoCardio(tc: TreinoCardioEntity)
    @Query("DELETE FROM treinos_cardio WHERE id = :id") suspend fun deleteTreinoCardio(id: Long)

    @Query("SELECT * FROM treinos_cardio WHERE treino_id = :templateId LIMIT 1")
    suspend fun getTreinoCardio(templateId: Long): TreinoCardioEntity?
}
