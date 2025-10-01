package com.jammes.planodetreino.domain.usecase

import com.jammes.planodetreino.domain.model.MedidaCorporal
import com.jammes.planodetreino.domain.repository.ProgressoRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.datetime.LocalDate
import javax.inject.Inject

class UpsertMedida @Inject constructor(
    private val repo: ProgressoRepository
) { suspend operator fun invoke(medida: MedidaCorporal): Long = repo.upsertMedida(medida) }

class DeletarMedida @Inject constructor(
    private val repo: ProgressoRepository
) { suspend operator fun invoke(id: Long) = repo.deletarMedida(id) }

class ObterMedidaPorData @Inject constructor(
    private val repo: ProgressoRepository
) { suspend operator fun invoke(data: LocalDate): MedidaCorporal? = repo.obterPorData(data) }

class ObservarTodasMedidas @Inject constructor(
    private val repo: ProgressoRepository
) { operator fun invoke(): Flow<List<MedidaCorporal>> = repo.observarTodas() }

class ObservarUltimaMedida @Inject constructor(
    private val repo: ProgressoRepository
) { operator fun invoke(): Flow<MedidaCorporal?> = repo.observarUltima() }

class ObservarMedidasEntre @Inject constructor(
    private val repo: ProgressoRepository
) { operator fun invoke(inicio: LocalDate, fim: LocalDate): Flow<List<MedidaCorporal>> =
    repo.observarEntre(inicio, fim) }
