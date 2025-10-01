package com.jammes.planodetreino.domain.repository

import com.jammes.planodetreino.domain.model.Exercicio
import kotlinx.coroutines.flow.Flow

// =============== Exercícios (catálogo) ===============
interface ExerciciosRepository {
    suspend fun criar(exercicio: Exercicio): Long
    suspend fun atualizar(exercicio: Exercicio)
    suspend fun deletar(id: Long)

    suspend fun obterPorId(id: Long): Exercicio?
    fun observarTodos(): Flow<List<Exercicio>>
    fun buscarPorNome(query: String): Flow<List<Exercicio>>
}