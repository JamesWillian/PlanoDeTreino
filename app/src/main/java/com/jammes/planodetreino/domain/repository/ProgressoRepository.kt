package com.jammes.planodetreino.domain.repository

import com.jammes.planodetreino.domain.model.MedidaCorporal
import kotlinx.coroutines.flow.Flow
import kotlinx.datetime.LocalDate

// =============== Progresso (medidas corporais) ===============
interface ProgressoRepository {
    suspend fun upsertMedida(medida: MedidaCorporal): Long
    suspend fun deletarMedida(id: Long)

    suspend fun obterPorData(data: LocalDate): MedidaCorporal?
    fun observarTodas(): Flow<List<MedidaCorporal>>
    fun observarUltima(): Flow<MedidaCorporal?>
    fun observarEntre(inicio: LocalDate, fim: LocalDate): Flow<List<MedidaCorporal>>
}