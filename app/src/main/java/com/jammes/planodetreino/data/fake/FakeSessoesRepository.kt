package com.jammes.planodetreino.data.fake

import com.jammes.planodetreino.StatusSessao
import com.jammes.planodetreino.domain.repository.SessoesRepository
import com.jammes.planodetreino.domain.model.*
import kotlinx.coroutines.flow.*
import kotlinx.datetime.LocalDate
import kotlin.time.Instant
import java.util.concurrent.atomic.AtomicLong

class FakeSessoesRepository : SessoesRepository {
    private val idSessao = AtomicLong(1)
    private val idSessaoEx = AtomicLong(1)
    private val idSerie = AtomicLong(1)
    private val idCardio = AtomicLong(1)
    private val idIntervalo = AtomicLong(1)

    private val sessoes = MutableStateFlow<List<Sessao>>(emptyList())
    private val sessoesEx = MutableStateFlow<List<SessaoExercicio>>(emptyList())
    private val series = MutableStateFlow<List<Serie>>(emptyList())
    private val cardios = MutableStateFlow<List<SessaoCardio>>(emptyList())
    private val intervalos = MutableStateFlow<List<IntervaloCardio>>(emptyList())

    override suspend fun criarSessao(sessao: Sessao): Long {
        val id = if (sessao.id == 0L) idSessao.getAndIncrement() else sessao.id
        sessoes.value = sessoes.value + sessao.copy(id = id)
        return id
    }

    override suspend fun atualizarSessao(sessao: Sessao) {
        sessoes.value = sessoes.value.map { if (it.id == sessao.id) sessao else it }
    }

    override suspend fun deletarSessao(id: Long) {
        sessoes.value = sessoes.value.filterNot { it.id == id }
        val exIds = sessoesEx.value.filter { it.sessaoId == id }.map { it.id }.toSet()
        sessoesEx.value = sessoesEx.value.filterNot { it.sessaoId == id }
        series.value = series.value.filterNot { it.sessaoExercicioId in exIds }
        val cardioIds = cardios.value.filter { it.sessaoId == id }.map { it.id }.toSet()
        cardios.value = cardios.value.filterNot { it.sessaoId == id }
        intervalos.value = intervalos.value.filterNot { it.sessaoCardioId in cardioIds }
    }

    override suspend fun obterSessaoPorId(id: Long): Sessao? =
        sessoes.value.firstOrNull { it.id == id }

    override fun observarSessoesPorData(data: LocalDate): Flow<List<Sessao>> =
        sessoes.map { it.filter { s -> s.data == data } }

    override fun observarSessoesEntre(inicio: LocalDate, fim: LocalDate): Flow<List<Sessao>> =
        sessoes.map { it.filter { s -> s.data >= inicio && s.data <= fim } }

    override suspend fun iniciarSessao(idSessao: Long, inicio: Instant) {
        sessoes.value = sessoes.value.map { if (it.id == idSessao) it.copy(inicio = inicio) else it }
    }

    override suspend fun finalizarSessao(idSessao: Long, fim: Instant) {
        sessoes.value = sessoes.value.map { if (it.id == idSessao) it.copy(fim = fim) else it }
    }

    override suspend fun atualizarStatus(idSessao: Long, status: StatusSessao) {
        sessoes.value = sessoes.value.map { if (it.id == idSessao) it.copy(status = status) else it }
    }

    // Força
    override suspend fun adicionarExercicioNaSessao(item: SessaoExercicio): Long {
        val id = if (item.id == 0L) idSessaoEx.getAndIncrement() else item.id
        sessoesEx.value = sessoesEx.value + item.copy(id = id)
        return id
    }

    override suspend fun atualizarExercicioDaSessao(item: SessaoExercicio) {
        sessoesEx.value = sessoesEx.value.map { if (it.id == item.id) item else it }
    }

    override suspend fun removerExercicioDaSessao(id: Long) {
        sessoesEx.value = sessoesEx.value.filterNot { it.id == id }
        series.value = series.value.filterNot { it.sessaoExercicioId == id }
    }

    override fun observarExerciciosDaSessao(sessaoId: Long): Flow<List<SessaoExercicio>> =
        sessoesEx.map { it.filter { e -> e.sessaoId == sessaoId }.sortedBy { e -> e.ordem } }

    // Séries
    override suspend fun adicionarSerie(serie: Serie): Long {
        val id = if (serie.id == 0L) idSerie.getAndIncrement() else serie.id
        series.value = series.value + serie.copy(id = id)
        return id
    }

    override suspend fun atualizarSerie(serie: Serie) {
        series.value = series.value.map { if (it.id == serie.id) serie else it }
    }

    override suspend fun removerSerie(id: Long) {
        series.value = series.value.filterNot { it.id == id }
    }

    override fun observarSeriesDoExercicio(sessaoExercicioId: Long): Flow<List<Serie>> =
        series.map { it.filter { s -> s.sessaoExercicioId == sessaoExercicioId }.sortedBy { s -> s.numSet } }

    override suspend fun registrarSerie(
        sessaoExercicioId: Long,
        numSet: Int,
        cargaKg: Double?,
        reps: Int?,
        rpe: Int?,
        concluida: Boolean
    ): Long = adicionarSerie(
        Serie(
            id = 0, sessaoExercicioId = sessaoExercicioId, numSet = numSet,
            cargaKg = cargaKg, reps = reps, rpe = rpe, concluida = concluida
        )
    )

    // Cardio
    override suspend fun registrarCardio(cabecalho: SessaoCardio): Long {
        val id = if (cabecalho.id == 0L) idCardio.getAndIncrement() else cabecalho.id
        cardios.value = cardios.value + cabecalho.copy(id = id)
        return id
    }

    override suspend fun atualizarCardio(cabecalho: SessaoCardio) {
        cardios.value = cardios.value.map { if (it.id == cabecalho.id) cabecalho else it }
    }

    override suspend fun removerCardio(id: Long) {
        cardios.value = cardios.value.filterNot { it.id == id }
        intervalos.value = intervalos.value.filterNot { it.sessaoCardioId == id }
    }

    override suspend fun obterCardioPorId(id: Long): SessaoCardio? =
        cardios.value.firstOrNull { it.id == id }

    override fun observarCardioDaSessao(sessaoId: Long): Flow<List<SessaoCardio>> =
        cardios.map { it.filter { c -> c.sessaoId == sessaoId } }

    // Intervalos
    override suspend fun adicionarIntervalo(intervalo: IntervaloCardio): Long {
        val id = if (intervalo.id == 0L) idIntervalo.getAndIncrement() else intervalo.id
        intervalos.value = intervalos.value + intervalo.copy(id = id)
        return id
    }

    override suspend fun atualizarIntervalo(intervalo: IntervaloCardio) {
        intervalos.value = intervalos.value.map { if (it.id == intervalo.id) intervalo else it }
    }

    override suspend fun removerIntervalo(id: Long) {
        intervalos.value = intervalos.value.filterNot { it.id == id }
    }

    override fun observarIntervalos(cardioId: Long): Flow<List<IntervaloCardio>> =
        intervalos.map { it.filter { i -> i.sessaoCardioId == cardioId }.sortedBy { i -> i.numIntervalo } }
}
