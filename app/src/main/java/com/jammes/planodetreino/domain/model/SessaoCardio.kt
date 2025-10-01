package com.jammes.planodetreino.domain.model

import com.jammes.planodetreino.IntensidadeCardio
import com.jammes.planodetreino.ModalidadeCardio

data class SessaoCardio(
    val id: Long,
    val sessaoId: Long,
    val modalidade: ModalidadeCardio,
    val intensidade: IntensidadeCardio,
    val duracaoMin: Int,
    val distanciaKm: Double?,
    val fcMedia: Int?,
    val fcMax: Int?
)