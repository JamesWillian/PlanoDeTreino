package com.jammes.planodetreino.data.repository

import com.jammes.planodetreino.domain.repository.ProgressoRepository
import com.jammes.planodetreino.domain.model.MedidaCorporal
import com.jammes.planodetreino.core.database.dao.ProgressoDao
import com.jammes.planodetreino.domain.mapper.toDomain
import com.jammes.planodetreino.domain.mapper.toEntity
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import kotlinx.datetime.LocalDate
import javax.inject.Inject

class ProgressoRepositoryImpl @Inject constructor(
    private val dao: ProgressoDao
) : ProgressoRepository {

    override suspend fun upsertMedida(medida: MedidaCorporal): Long =
        dao.upsertMedida(medida.toEntity())

    override suspend fun deletarMedida(id: Long) {
        dao.deleteMedida(id)
    }

    override suspend fun obterPorData(data: LocalDate): MedidaCorporal? =
        dao.obterPorData(data)?.toDomain()

    override fun observarTodas(): Flow<List<MedidaCorporal>> =
        dao.observarTodas().map { it.map { e -> e.toDomain() } }

    override fun observarUltima(): Flow<MedidaCorporal?> =
        dao.observarUltima().map { it?.toDomain() }

    override fun observarEntre(inicio: LocalDate, fim: LocalDate): Flow<List<MedidaCorporal>> =
        dao.observarEntre(inicio, fim).map { it.map { e -> e.toDomain() } }
}
