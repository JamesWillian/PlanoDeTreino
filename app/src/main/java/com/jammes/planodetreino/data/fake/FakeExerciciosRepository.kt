package com.jammes.planodetreino.data.fake

import com.jammes.planodetreino.domain.repository.ExerciciosRepository
import com.jammes.planodetreino.domain.model.Exercicio
import kotlinx.coroutines.flow.*
import java.util.concurrent.atomic.AtomicLong

class FakeExerciciosRepository : ExerciciosRepository {
    private val idGen = AtomicLong(1)
    private val itens = MutableStateFlow<List<Exercicio>>(emptyList())

    override suspend fun criar(exercicio: Exercicio): Long {
        val id = if (exercicio.id == 0L) idGen.getAndIncrement() else exercicio.id
        val novo = exercicio.copy(id = id)
        itens.value = itens.value + novo
        return id
    }

    override suspend fun atualizar(exercicio: Exercicio) {
        itens.value = itens.value.map { if (it.id == exercicio.id) exercicio else it }
    }

    override suspend fun deletar(id: Long) {
        itens.value = itens.value.filterNot { it.id == id }
    }

    override suspend fun obterPorId(id: Long): Exercicio? =
        itens.value.firstOrNull { it.id == id }

    override fun observarTodos(): Flow<List<Exercicio>> = itens

    override fun buscarPorNome(query: String): Flow<List<Exercicio>> =
        itens.map { list -> list.filter { it.nome.contains(query, ignoreCase = true) } }
}
