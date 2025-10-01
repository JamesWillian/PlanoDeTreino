package com.jammes.planodetreino.data.fake

import com.jammes.planodetreino.ParteDoDia
import com.jammes.planodetreino.domain.repository.TreinosRepository
import com.jammes.planodetreino.domain.model.*
import kotlinx.coroutines.flow.*
import java.util.concurrent.atomic.AtomicLong

class FakeTreinosRepository : TreinosRepository {
    private val idGen = AtomicLong(1)
    private val idItemGen = AtomicLong(1)
    private val idCardioGen = AtomicLong(1)

    private val templates = MutableStateFlow<List<Treino>>(emptyList())
    private val itensTemplate = MutableStateFlow<List<TreinoExercicio>>(emptyList())
    private val cardios = MutableStateFlow<List<TreinoCardio>>(emptyList())

    override suspend fun criarTemplate(treino: Treino): Long {
        val id = if (treino.id == 0L) idGen.getAndIncrement() else treino.id
        templates.value = templates.value + treino.copy(id = id)
        return id
    }

    override suspend fun atualizarTemplate(treino: Treino) {
        templates.value = templates.value.map { if (it.id == treino.id) treino else it }
    }

    override suspend fun deletarTemplate(id: Long) {
        templates.value = templates.value.filterNot { it.id == id }
        itensTemplate.value = itensTemplate.value.filterNot { it.treinoId == id }
        cardios.value = cardios.value.filterNot { it.treinoId == id }
    }

    override suspend fun obterTemplatePorId(id: Long): Treino? =
        templates.value.firstOrNull { it.id == id }

    override fun observarTemplatesDoDia(diaSemana: Int, parteDoDia: ParteDoDia): Flow<List<Treino>> =
        templates.map { it.filter { t -> t.diaSemana == diaSemana && t.parteDoDia == parteDoDia } }

    override fun observarTodosTemplates(): Flow<List<Treino>> = templates

    override suspend fun adicionarExercicioAoTemplate(item: TreinoExercicio): Long {
        val id = if (item.id == 0L) idItemGen.getAndIncrement() else item.id
        itensTemplate.value = itensTemplate.value + item.copy(id = id)
        return id
    }

    override suspend fun atualizarExercicioDoTemplate(item: TreinoExercicio) {
        itensTemplate.value = itensTemplate.value.map { if (it.id == item.id) item else it }
    }

    override suspend fun removerExercicioDoTemplate(id: Long) {
        itensTemplate.value = itensTemplate.value.filterNot { it.id == id }
    }

    override fun observarExerciciosDoTemplate(templateId: Long): Flow<List<TreinoExercicio>> =
        itensTemplate.map { it.filter { e -> e.treinoId == templateId }.sortedBy { it.ordem } }

    override suspend fun definirCardioDoTemplate(cardio: TreinoCardio): Long {
        val id = if (cardio.id == 0L) idCardioGen.getAndIncrement() else cardio.id
        // mantém 1 por template (se quiser múltiplos, remova a linha abaixo)
        cardios.value = cardios.value.filterNot { it.treinoId == cardio.treinoId } + cardio.copy(id = id)
        return id
    }

    override suspend fun atualizarCardioDoTemplate(cardio: TreinoCardio) {
        cardios.value = cardios.value.map { if (it.id == cardio.id) cardio else it }
    }

    override suspend fun removerCardioDoTemplate(id: Long) {
        cardios.value = cardios.value.filterNot { it.id == id }
    }

    override suspend fun obterCardioDoTemplate(templateId: Long): TreinoCardio? =
        cardios.value.firstOrNull { it.treinoId == templateId }
}
