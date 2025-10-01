// data/repository/TreinosRepositoryImpl.kt
package com.jammes.planodetreino.data.repository

import com.jammes.planodetreino.ParteDoDia
import com.jammes.planodetreino.domain.repository.TreinosRepository
import com.jammes.planodetreino.domain.model.*
import com.jammes.planodetreino.core.database.dao.TreinosDao
import com.jammes.planodetreino.domain.mapper.*
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class TreinosRepositoryImpl @Inject constructor(
    private val dao: TreinosDao
) : TreinosRepository {

    // Templates
    override suspend fun criarTemplate(treino: Treino): Long =
        dao.insertTreino(treino.toEntity())

    override suspend fun atualizarTemplate(treino: Treino) {
        dao.updateTreino(treino.toEntity())
    }

    override suspend fun deletarTemplate(id: Long) {
        dao.deleteTreino(id)
    }

    override suspend fun obterTemplatePorId(id: Long): Treino? =
        dao.getTreinoById(id)?.toDomain()

    override fun observarTemplatesDoDia(diaSemana: Int, parteDoDia: ParteDoDia): Flow<List<Treino>> =
        dao.observeTemplatesDoDia(diaSemana, parteDoDia).map { it.map { e -> e.toDomain() } }

    override fun observarTodosTemplates(): Flow<List<Treino>> =
        dao.observeTodosTemplates().map { it.map { e -> e.toDomain() } }

    // Exercícios do template
    override suspend fun adicionarExercicioAoTemplate(item: TreinoExercicio): Long =
        dao.insertTreinoEx(item.toEntity())

    override suspend fun atualizarExercicioDoTemplate(item: TreinoExercicio) {
        dao.updateTreinoEx(item.toEntity())
    }

    override suspend fun removerExercicioDoTemplate(id: Long) {
        dao.deleteTreinoEx(id)
    }

    override fun observarExerciciosDoTemplate(templateId: Long): Flow<List<TreinoExercicio>> =
        dao.observeExerciciosDoTemplate(templateId).map { it.map { e -> e.toDomain() } }

    // Cardio do template
    override suspend fun definirCardioDoTemplate(cardio: TreinoCardio): Long =
        dao.insertTreinoCardio(cardio.toEntity())

    override suspend fun atualizarCardioDoTemplate(cardio: TreinoCardio) {
        dao.updateTreinoCardio(cardio.toEntity())
    }

    override suspend fun removerCardioDoTemplate(id: Long) {
        dao.deleteTreinoCardio(id)
    }

    override suspend fun obterCardioDoTemplate(templateId: Long): TreinoCardio? =
        dao.getTreinoCardio(templateId)?.toDomain()
}
