package com.jammes.planodetreino.data.repository

import com.jammes.planodetreino.StatusSessao
import com.jammes.planodetreino.domain.repository.SessoesRepository
import com.jammes.planodetreino.domain.model.*
import com.jammes.planodetreino.core.database.dao.SessoesDao
import com.jammes.planodetreino.domain.mapper.*
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import kotlinx.datetime.LocalDate
import javax.inject.Inject
import kotlin.time.Instant

class SessoesRepositoryImpl @Inject constructor(
    private val dao: SessoesDao
) : SessoesRepository {

    // Sessão (cabeçalho)
    override suspend fun criarSessao(sessao: Sessao): Long =
        dao.insertSessao(sessao.toEntity())

    override suspend fun atualizarSessao(sessao: Sessao) {
        dao.updateSessao(sessao.toEntity())
    }

    override suspend fun deletarSessao(id: Long) {
        dao.deleteSessao(id)
    }

    override suspend fun obterSessaoPorId(id: Long): Sessao? =
        dao.getSessaoById(id)?.toDomain()

    override fun observarSessoesPorData(data: LocalDate): Flow<List<Sessao>> =
        dao.observePorData(data).map { it.map { e -> e.toDomain() } }

    override fun observarSessoesEntre(inicio: LocalDate, fim: LocalDate): Flow<List<Sessao>> =
        dao.observeEntre(inicio, fim).map { it.map { e -> e.toDomain() } }

    override suspend fun iniciarSessao(idSessao: Long, inicio: Instant) {
        dao.marcarInicio(idSessao, inicio)
    }

    override suspend fun finalizarSessao(idSessao: Long, fim: Instant) {
        dao.marcarFim(idSessao, fim)
    }

    override suspend fun atualizarStatus(idSessao: Long, status: StatusSessao) {
        dao.atualizarStatus(idSessao, status)
    }

    // Força
    override suspend fun adicionarExercicioNaSessao(item: SessaoExercicio): Long =
        dao.insertSessaoEx(item.toEntity())

    override suspend fun atualizarExercicioDaSessao(item: SessaoExercicio) {
        dao.updateSessaoEx(item.toEntity())
    }

    override suspend fun removerExercicioDaSessao(id: Long) {
        dao.deleteSessaoEx(id)
    }

    override fun observarExerciciosDaSessao(sessaoId: Long): Flow<List<SessaoExercicio>> =
        dao.observeExerciciosDaSessao(sessaoId).map { it.map { e -> e.toDomain() } }

    // Séries
    override suspend fun adicionarSerie(serie: Serie): Long =
        dao.insertSerie(serie.toEntity())

    override suspend fun atualizarSerie(serie: Serie) {
        dao.updateSerie(serie.toEntity())
    }

    override suspend fun removerSerie(id: Long) {
        dao.deleteSerie(id)
    }

    override fun observarSeriesDoExercicio(sessaoExercicioId: Long): Flow<List<Serie>> =
        dao.observeSeriesDoExercicio(sessaoExercicioId).map { it.map { e -> e.toDomain() } }

    override suspend fun registrarSerie(
        sessaoExercicioId: Long,
        numSet: Int,
        cargaKg: Double?,
        reps: Int?,
        rpe: Int?,
        concluida: Boolean
    ): Long = dao.insertSerie(
        Serie(sessaoExercicioId = sessaoExercicioId, numSet = numSet,
            cargaKg = cargaKg, reps = reps, rpe = rpe, concluida = concluida,
            id = 0L).toEntity()
    )

    // Cardio
    override suspend fun registrarCardio(cabecalho: SessaoCardio): Long =
        dao.insertSessaoCardio(cabecalho.toEntity())

    override suspend fun atualizarCardio(cabecalho: SessaoCardio) {
        dao.updateSessaoCardio(cabecalho.toEntity())
    }

    override suspend fun removerCardio(id: Long) {
        dao.deleteSessaoCardio(id)
    }

    override suspend fun obterCardioPorId(id: Long): SessaoCardio? =
        dao.getSessaoCardioById(id)?.toDomain()

    override fun observarCardioDaSessao(sessaoId: Long): Flow<List<SessaoCardio>> =
        dao.observeCardioDaSessao(sessaoId).map { it.map { e -> e.toDomain() } }

    // Intervalos
    override suspend fun adicionarIntervalo(intervalo: IntervaloCardio): Long =
        dao.insertIntervaloCardio(intervalo.toEntity())

    override suspend fun atualizarIntervalo(intervalo: IntervaloCardio) {
        dao.updateIntervaloCardio(intervalo.toEntity())
    }

    override suspend fun removerIntervalo(id: Long) {
        dao.deleteIntervaloCardio(id)
    }

    override fun observarIntervalos(cardioId: Long): Flow<List<IntervaloCardio>> =
        dao.observeIntervalos(cardioId).map { it.map { e -> e.toDomain() } }
}
