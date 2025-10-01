package com.jammes.planodetreino.domain.model

import com.jammes.planodetreino.ParteDoDia
import com.jammes.planodetreino.TipoTreino

data class Treino(
    val id: Long,
    val nome: String,
    val tipo: TipoTreino,
    val diaSemana: Int,          // 1=Seg .. 7=Dom
    val parteDoDia: ParteDoDia,  // MANHA / NOITE
    val duracaoMin: Int?,
    val notas: String?
)