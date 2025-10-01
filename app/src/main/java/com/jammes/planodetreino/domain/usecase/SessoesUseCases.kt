package com.jammes.planodetreino.domain.usecase

import com.jammes.planodetreino.StatusSessao
import com.jammes.planodetreino.domain.model.*
import com.jammes.planodetreino.domain.repository.SessoesRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.datetime.LocalDate
import kotlin.time.Instant
import javax.inject.Inject

// sessões (cabeçalho)
class ObservarSessoesPorData @Inject constructor(
    private val repo: SessoesRepository
) { operator fun invoke(data: LocalDate): Flow<List<Sessao>> = repo.observarSessoesPorData(data) }

class ObservarSessoesEntre @Inject constructor(
    private val repo: SessoesRepository
) { operator fun invoke(inicio: LocalDate, fim: LocalDate): Flow<List<Sessao>> =
    repo.observarSessoesEntre(inicio, fim) }

class ObterSessaoPorId @Inject constructor(
    private val repo: SessoesRepository
) { suspend operator fun invoke(id: Long): Sessao? = repo.obterSessaoPorId(id) }

class CriarSessao @Inject constructor(
    private val repo: SessoesRepository
) { suspend operator fun invoke(s: Sessao): Long = repo.criarSessao(s) }

class AtualizarSessao @Inject constructor(
    private val repo: SessoesRepository
) { suspend operator fun invoke(s: Sessao) = repo.atualizarSessao(s) }

class DeletarSessao @Inject constructor(
    private val repo: SessoesRepository
) { suspend operator fun invoke(id: Long) = repo.deletarSessao(id) }

class IniciarSessao @Inject constructor(
    private val repo: SessoesRepository
) { suspend operator fun invoke(idSessao: Long, inicio: Instant) =
    repo.iniciarSessao(idSessao, inicio) }

class FinalizarSessao @Inject constructor(
    private val repo: SessoesRepository
) { suspend operator fun invoke(idSessao: Long, fim: Instant) =
    repo.finalizarSessao(idSessao, fim) }

class AtualizarStatusSessao @Inject constructor(
    private val repo: SessoesRepository
) { suspend operator fun invoke(idSessao: Long, status: StatusSessao) =
    repo.atualizarStatus(idSessao, status) }

// força
class ObservarExerciciosDaSessao @Inject constructor(
    private val repo: SessoesRepository
) { operator fun invoke(sessaoId: Long): Flow<List<SessaoExercicio>> =
    repo.observarExerciciosDaSessao(sessaoId) }

class AdicionarExercicioNaSessao @Inject constructor(
    private val repo: SessoesRepository
) { suspend operator fun invoke(item: SessaoExercicio): Long =
    repo.adicionarExercicioNaSessao(item) }

class AtualizarExercicioDaSessao @Inject constructor(
    private val repo: SessoesRepository
) { suspend operator fun invoke(item: SessaoExercicio) =
    repo.atualizarExercicioDaSessao(item) }

class RemoverExercicioDaSessao @Inject constructor(
    private val repo: SessoesRepository
) { suspend operator fun invoke(id: Long) = repo.removerExercicioDaSessao(id) }

class ObservarSeriesDoExercicio @Inject constructor(
    private val repo: SessoesRepository
) { operator fun invoke(sessaoExercicioId: Long): Flow<List<Serie>> =
    repo.observarSeriesDoExercicio(sessaoExercicioId) }

class AdicionarSerie @Inject constructor(
    private val repo: SessoesRepository
) { suspend operator fun invoke(serie: Serie): Long = repo.adicionarSerie(serie) }

class AtualizarSerie @Inject constructor(
    private val repo: SessoesRepository
) { suspend operator fun invoke(serie: Serie) = repo.atualizarSerie(serie) }

class RemoverSerie @Inject constructor(
    private val repo: SessoesRepository
) { suspend operator fun invoke(id: Long) = repo.removerSerie(id) }

class RegistrarSerie @Inject constructor(
    private val repo: SessoesRepository
) {
    suspend operator fun invoke(
        sessaoExercicioId: Long,
        numSet: Int,
        cargaKg: Double?,
        reps: Int?,
        rpe: Int?,
        concluida: Boolean = true
    ): Long = repo.registrarSerie(sessaoExercicioId, numSet, cargaKg, reps, rpe, concluida)
}

// cardio (sessão)
class RegistrarCardio @Inject constructor(
    private val repo: SessoesRepository
) { suspend operator fun invoke(cabecalho: SessaoCardio): Long = repo.registrarCardio(cabecalho) }

class AtualizarCardioSessao @Inject constructor(
    private val repo: SessoesRepository
) { suspend operator fun invoke(cabecalho: SessaoCardio) = repo.atualizarCardio(cabecalho) }

class RemoverCardioSessao @Inject constructor(
    private val repo: SessoesRepository
) { suspend operator fun invoke(id: Long) = repo.removerCardio(id) }

class ObterCardioPorId @Inject constructor(
    private val repo: SessoesRepository
) { suspend operator fun invoke(id: Long): SessaoCardio? = repo.obterCardioPorId(id) }

class ObservarCardioDaSessao @Inject constructor(
    private val repo: SessoesRepository
) { operator fun invoke(sessaoId: Long): Flow<List<SessaoCardio>> =
    repo.observarCardioDaSessao(sessaoId) }

// intervalos (HIIT/tempo)
class AdicionarIntervaloCardio @Inject constructor(
    private val repo: SessoesRepository
) { suspend operator fun invoke(intervalo: IntervaloCardio): Long =
    repo.adicionarIntervalo(intervalo) }

class AtualizarIntervaloCardio @Inject constructor(
    private val repo: SessoesRepository
) { suspend operator fun invoke(intervalo: IntervaloCardio) =
    repo.atualizarIntervalo(intervalo) }

class RemoverIntervaloCardio @Inject constructor(
    private val repo: SessoesRepository
) { suspend operator fun invoke(id: Long) = repo.removerIntervalo(id) }

class ObservarIntervalosCardio @Inject constructor(
    private val repo: SessoesRepository
) { operator fun invoke(cardioId: Long): Flow<List<IntervaloCardio>> =
    repo.observarIntervalos(cardioId) }
