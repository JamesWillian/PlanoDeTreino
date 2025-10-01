package com.jammes.planodetreino.core.database.dao

import androidx.room.*
import com.jammes.planodetreino.StatusSessao
import kotlinx.coroutines.flow.Flow
import kotlinx.datetime.LocalDate
import kotlin.time.Instant
import com.jammes.planodetreino.core.database.entity.*

@Dao
interface SessoesDao {
    // Cabeçalho
    @Insert suspend fun insertSessao(s: SessaoEntity): Long
    @Update suspend fun updateSessao(s: SessaoEntity)
    @Query("DELETE FROM sessoes WHERE id = :id") suspend fun deleteSessao(id: Long)

    @Query("SELECT * FROM sessoes WHERE id = :id LIMIT 1")
    suspend fun getSessaoById(id: Long): SessaoEntity?

    @Query("SELECT * FROM sessoes WHERE data = :data ORDER BY inicio NULLS FIRST, id")
    fun observePorData(data: LocalDate): Flow<List<SessaoEntity>>

    @Query("SELECT * FROM sessoes WHERE data BETWEEN :inicio AND :fim ORDER BY data, id")
    fun observeEntre(inicio: LocalDate, fim: LocalDate): Flow<List<SessaoEntity>>

    // Updates conveniência
    @Query("UPDATE sessoes SET inicio = :inicio WHERE id = :id")
    suspend fun marcarInicio(id: Long, inicio: Instant)

    @Query("UPDATE sessoes SET fim = :fim WHERE id = :id")
    suspend fun marcarFim(id: Long, fim: Instant)

    @Query("UPDATE sessoes SET status = :status WHERE id = :id")
    suspend fun atualizarStatus(id: Long, status: StatusSessao)

    // Força
    @Insert suspend fun insertSessaoEx(se: SessaoExercicioEntity): Long
    @Update suspend fun updateSessaoEx(se: SessaoExercicioEntity)
    @Query("DELETE FROM sessoes_exercicios WHERE id = :id") suspend fun deleteSessaoEx(id: Long)

    @Query("SELECT * FROM sessoes_exercicios WHERE sessao_id = :sessaoId ORDER BY ordem ASC, id ASC")
    fun observeExerciciosDaSessao(sessaoId: Long): Flow<List<SessaoExercicioEntity>>

    // Séries
    @Insert suspend fun insertSerie(serie: SerieEntity): Long
    @Update suspend fun updateSerie(serie: SerieEntity)
    @Query("DELETE FROM series WHERE id = :id") suspend fun deleteSerie(id: Long)

    @Query("SELECT * FROM series WHERE sessao_exercicio_id = :sessaoExercicioId ORDER BY num_set ASC")
    fun observeSeriesDoExercicio(sessaoExercicioId: Long): Flow<List<SerieEntity>>

    // Cardio
    @Insert suspend fun insertSessaoCardio(sc: SessaoCardioEntity): Long
    @Update suspend fun updateSessaoCardio(sc: SessaoCardioEntity)
    @Query("DELETE FROM sessoes_cardio WHERE id = :id") suspend fun deleteSessaoCardio(id: Long)

    @Query("SELECT * FROM sessoes_cardio WHERE id = :id LIMIT 1")
    suspend fun getSessaoCardioById(id: Long): SessaoCardioEntity?

    @Query("SELECT * FROM sessoes_cardio WHERE sessao_id = :sessaoId ORDER BY id ASC")
    fun observeCardioDaSessao(sessaoId: Long): Flow<List<SessaoCardioEntity>>

    // Intervalos
    @Insert suspend fun insertIntervaloCardio(it: IntervaloCardioEntity): Long
    @Update suspend fun updateIntervaloCardio(it: IntervaloCardioEntity)
    @Query("DELETE FROM intervalos_cardio WHERE id = :id") suspend fun deleteIntervaloCardio(id: Long)

    @Query("SELECT * FROM intervalos_cardio WHERE sessao_cardio_id = :cardioId ORDER BY num_intervalo ASC")
    fun observeIntervalos(cardioId: Long): Flow<List<IntervaloCardioEntity>>
}
