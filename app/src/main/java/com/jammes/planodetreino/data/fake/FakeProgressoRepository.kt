package com.jammes.planodetreino.data.fake

import com.jammes.planodetreino.domain.repository.ProgressoRepository
import com.jammes.planodetreino.domain.model.MedidaCorporal
import kotlinx.coroutines.flow.*
import kotlinx.datetime.LocalDate
import java.util.concurrent.atomic.AtomicLong

class FakeProgressoRepository : ProgressoRepository {
    private val idGen = AtomicLong(1)
    private val itens = MutableStateFlow<List<MedidaCorporal>>(emptyList())

    override suspend fun upsertMedida(medida: MedidaCorporal): Long {
        val existente = itens.value.firstOrNull { it.id == medida.id || it.data == medida.data }
        val salvo = if (existente == null) {
            val id = if (medida.id == 0L) idGen.getAndIncrement() else medida.id
            medida.copy(id = id)
        } else {
            medida.copy(id = existente.id)
        }
        itens.value = itens.value.filterNot { it.id == salvo.id || it.data == salvo.data } + salvo
        return salvo.id
    }

    override suspend fun deletarMedida(id: Long) {
        itens.value = itens.value.filterNot { it.id == id }
    }

    override suspend fun obterPorData(data: LocalDate): MedidaCorporal? =
        itens.value.firstOrNull { it.data == data }

    override fun observarTodas(): Flow<List<MedidaCorporal>> =
        itens.map { it.sortedByDescending { m -> m.data } }

    override fun observarUltima(): Flow<MedidaCorporal?> =
        itens.map { list -> list.maxByOrNull { it.data } }

    override fun observarEntre(inicio: LocalDate, fim: LocalDate): Flow<List<MedidaCorporal>> =
        itens.map { it.filter { m -> m.data >= inicio && m.data <= fim }.sortedBy { m -> m.data } }
}
