package com.jammes.planodetreino.domain.usecase

import com.jammes.planodetreino.ParteDoDia
import com.jammes.planodetreino.domain.model.*
import com.jammes.planodetreino.domain.repository.TreinosRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

// templates (cabeçalho)
class ObservarTodosTemplates @Inject constructor(
    private val repo: TreinosRepository
) { operator fun invoke(): Flow<List<Treino>> = repo.observarTodosTemplates() }

class ObservarTemplatesDoDia @Inject constructor(
    private val repo: TreinosRepository
) { operator fun invoke(diaSemana: Int, parte: ParteDoDia): Flow<List<Treino>> =
    repo.observarTemplatesDoDia(diaSemana, parte) }

class ObterTemplatePorId @Inject constructor(
    private val repo: TreinosRepository
) { suspend operator fun invoke(id: Long): Treino? = repo.obterTemplatePorId(id) }

class CriarTemplate @Inject constructor(
    private val repo: TreinosRepository
) { suspend operator fun invoke(t: Treino): Long = repo.criarTemplate(t) }

class AtualizarTemplate @Inject constructor(
    private val repo: TreinosRepository
) { suspend operator fun invoke(t: Treino) = repo.atualizarTemplate(t) }

class DeletarTemplate @Inject constructor(
    private val repo: TreinosRepository
) { suspend operator fun invoke(id: Long) = repo.deletarTemplate(id) }

// exercícios do template (força)
class ObservarExerciciosDoTemplate @Inject constructor(
    private val repo: TreinosRepository
) { operator fun invoke(templateId: Long): Flow<List<TreinoExercicio>> =
    repo.observarExerciciosDoTemplate(templateId) }

class AdicionarExercicioAoTemplate @Inject constructor(
    private val repo: TreinosRepository
) { suspend operator fun invoke(item: TreinoExercicio): Long =
    repo.adicionarExercicioAoTemplate(item) }

class AtualizarExercicioDoTemplate @Inject constructor(
    private val repo: TreinosRepository
) { suspend operator fun invoke(item: TreinoExercicio) =
    repo.atualizarExercicioDoTemplate(item) }

class RemoverExercicioDoTemplate @Inject constructor(
    private val repo: TreinosRepository
) { suspend operator fun invoke(id: Long) = repo.removerExercicioDoTemplate(id) }

// cardio do template
class DefinirCardioDoTemplate @Inject constructor(
    private val repo: TreinosRepository
) { suspend operator fun invoke(cardio: TreinoCardio): Long =
    repo.definirCardioDoTemplate(cardio) }

class AtualizarCardioDoTemplate @Inject constructor(
    private val repo: TreinosRepository
) { suspend operator fun invoke(cardio: TreinoCardio) =
    repo.atualizarCardioDoTemplate(cardio) }

class RemoverCardioDoTemplate @Inject constructor(
    private val repo: TreinosRepository
) { suspend operator fun invoke(id: Long) = repo.removerCardioDoTemplate(id) }

class ObterCardioDoTemplate @Inject constructor(
    private val repo: TreinosRepository
) { suspend operator fun invoke(templateId: Long): TreinoCardio? =
    repo.obterCardioDoTemplate(templateId) }
