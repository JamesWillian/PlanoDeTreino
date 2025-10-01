package com.jammes.planodetreino.domain.repository

import com.jammes.planodetreino.StatusSessao
import com.jammes.planodetreino.domain.model.IntervaloCardio
import com.jammes.planodetreino.domain.model.Serie
import com.jammes.planodetreino.domain.model.Sessao
import com.jammes.planodetreino.domain.model.SessaoCardio
import com.jammes.planodetreino.domain.model.SessaoExercicio
import kotlinx.coroutines.flow.Flow
import kotlinx.datetime.LocalDate
import kotlin.time.Instant

// =============== Sessões (execução) ===============
interface SessoesRepository {
    // Sessão (cabeçalho)
    suspend fun criarSessao(sessao: Sessao): Long
    suspend fun atualizarSessao(sessao: Sessao)
    suspend fun deletarSessao(id: Long)

    suspend fun obterSessaoPorId(id: Long): Sessao?
    fun observarSessoesPorData(data: LocalDate): Flow<List<Sessao>>
    fun observarSessoesEntre(inicio: LocalDate, fim: LocalDate): Flow<List<Sessao>>

    // Conveniências
    suspend fun iniciarSessao(idSessao: Long, inicio: Instant = Instant.fromEpochMilliseconds(System.currentTimeMillis()))
    suspend fun finalizarSessao(idSessao: Long, fim: Instant = Instant.fromEpochMilliseconds(System.currentTimeMillis()))
    suspend fun atualizarStatus(idSessao: Long, status: StatusSessao)

    // ----- Força -----
    // Exercício executado na sessão
    suspend fun adicionarExercicioNaSessao(item: SessaoExercicio): Long
    suspend fun atualizarExercicioDaSessao(item: SessaoExercicio)
    suspend fun removerExercicioDaSessao(id: Long)
    fun observarExerciciosDaSessao(sessaoId: Long): Flow<List<SessaoExercicio>>

    // Séries
    suspend fun adicionarSerie(serie: Serie): Long
    suspend fun atualizarSerie(serie: Serie)
    suspend fun removerSerie(id: Long)
    fun observarSeriesDoExercicio(sessaoExercicioId: Long): Flow<List<Serie>>

    // Utilitários comuns
    suspend fun registrarSerie(
        sessaoExercicioId: Long,
        numSet: Int,
        cargaKg: Double?,
        reps: Int?,
        rpe: Int?,
        concluida: Boolean = true
    ): Long

    // ----- Cardio -----
    suspend fun registrarCardio(cabecalho: SessaoCardio): Long
    suspend fun atualizarCardio(cabecalho: SessaoCardio)
    suspend fun removerCardio(id: Long)
    suspend fun obterCardioPorId(id: Long): SessaoCardio?
    fun observarCardioDaSessao(sessaoId: Long): Flow<List<SessaoCardio>>

    // Intervalos (HIIT / tempo)
    suspend fun adicionarIntervalo(intervalo: IntervaloCardio): Long
    suspend fun atualizarIntervalo(intervalo: IntervaloCardio)
    suspend fun removerIntervalo(id: Long)
    fun observarIntervalos(cardioId: Long): Flow<List<IntervaloCardio>>
}