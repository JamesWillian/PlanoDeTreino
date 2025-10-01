package com.jammes.planodetreino.domain.model

import com.jammes.planodetreino.IntensidadeCardio
import com.jammes.planodetreino.ModalidadeCardio

data class TreinoCardio(
    val id: Long,
    val treinoId: Long,
    val intensidade: IntensidadeCardio,
    val modalidade: ModalidadeCardio,
    val alvoFcMin: Int?,
    val alvoFcMax: Int?,
    val hiitWorkSeg: Int?,
    val hiitRestSeg: Int?,
    val hiitBlocos: Int?
)