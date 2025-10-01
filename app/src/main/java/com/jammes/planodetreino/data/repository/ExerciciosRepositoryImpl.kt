package com.jammes.planodetreino.data.repository

import com.jammes.planodetreino.domain.repository.ExerciciosRepository
import com.jammes.planodetreino.domain.model.Exercicio
import com.jammes.planodetreino.core.database.dao.ExerciciosDao
import com.jammes.planodetreino.domain.mapper.toDomain
import com.jammes.planodetreino.domain.mapper.toEntity
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class ExerciciosRepositoryImpl @Inject constructor(
    private val dao: ExerciciosDao
) : ExerciciosRepository {

    override suspend fun criar(exercicio: Exercicio): Long =
        dao.insert(exercicio.toEntity())

    override suspend fun atualizar(exercicio: Exercicio) {
        dao.update(exercicio.toEntity())
    }

    override suspend fun deletar(id: Long) {
        dao.delete(id)
    }

    override suspend fun obterPorId(id: Long): Exercicio? =
        dao.getById(id)?.toDomain()

    override fun observarTodos(): Flow<List<Exercicio>> =
        dao.observeAll().map { it.map { e -> e.toDomain() } }

    override fun buscarPorNome(query: String): Flow<List<Exercicio>> =
        dao.searchByName(query).map { it.map { e -> e.toDomain() } }
}
