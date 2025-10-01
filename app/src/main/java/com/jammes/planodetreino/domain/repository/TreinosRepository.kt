package com.jammes.planodetreino.domain.repository

import com.jammes.planodetreino.ParteDoDia
import com.jammes.planodetreino.domain.model.Treino
import com.jammes.planodetreino.domain.model.TreinoCardio
import com.jammes.planodetreino.domain.model.TreinoExercicio
import kotlinx.coroutines.flow.Flow

// =============== Templates (planejamento) ===============
interface TreinosRepository {
    // Cabeçalho do template (Treino)
    suspend fun criarTemplate(treino: Treino): Long
    suspend fun atualizarTemplate(treino: Treino)
    suspend fun deletarTemplate(id: Long)

    suspend fun obterTemplatePorId(id: Long): Treino?
    fun observarTemplatesDoDia(diaSemana: Int, parteDoDia: ParteDoDia): Flow<List<Treino>>
    fun observarTodosTemplates(): Flow<List<Treino>>

    // Exercícios prescritos (força)
    suspend fun adicionarExercicioAoTemplate(item: TreinoExercicio): Long
    suspend fun atualizarExercicioDoTemplate(item: TreinoExercicio)
    suspend fun removerExercicioDoTemplate(id: Long)
    fun observarExerciciosDoTemplate(templateId: Long): Flow<List<TreinoExercicio>>

    // Cardio prescrito
    suspend fun definirCardioDoTemplate(cardio: TreinoCardio): Long
    suspend fun atualizarCardioDoTemplate(cardio: TreinoCardio)
    suspend fun removerCardioDoTemplate(id: Long)
    suspend fun obterCardioDoTemplate(templateId: Long): TreinoCardio?
}