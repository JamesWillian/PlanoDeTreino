package com.jammes.planodetreino.domain.usecase

import com.jammes.planodetreino.domain.model.Exercicio
import com.jammes.planodetreino.domain.repository.ExerciciosRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class ObservarExercicios @Inject constructor(
    private val repo: ExerciciosRepository
) { operator fun invoke(): Flow<List<Exercicio>> = repo.observarTodos() }

class BuscarExerciciosPorNome @Inject constructor(
    private val repo: ExerciciosRepository
) { operator fun invoke(query: String): Flow<List<Exercicio>> = repo.buscarPorNome(query) }

class ObterExercicioPorId @Inject constructor(
    private val repo: ExerciciosRepository
) { suspend operator fun invoke(id: Long): Exercicio? = repo.obterPorId(id) }

class CriarExercicio @Inject constructor(
    private val repo: ExerciciosRepository
) { suspend operator fun invoke(exercicio: Exercicio): Long = repo.criar(exercicio) }

class AtualizarExercicio @Inject constructor(
    private val repo: ExerciciosRepository
) { suspend operator fun invoke(exercicio: Exercicio) = repo.atualizar(exercicio) }

class DeletarExercicio @Inject constructor(
    private val repo: ExerciciosRepository
) { suspend operator fun invoke(id: Long) = repo.deletar(id) }
