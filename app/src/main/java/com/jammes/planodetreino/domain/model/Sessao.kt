package com.jammes.planodetreino.domain.model

import com.jammes.planodetreino.StatusSessao
import com.jammes.planodetreino.TipoTreino
import kotlinx.datetime.LocalDate
import kotlin.time.Instant

data class Sessao(
    val id: Long,
    val data: LocalDate,
    val tipo: TipoTreino,
    val templateId: Long?,
    val inicio: Instant?,
    val fim: Instant?,
    val status: StatusSessao,
    val rpeSessao: Int?,
    val notas: String?
)