package com.jammes.planodetreino.domain.model

data class IntervaloCardio(
    val id: Long,
    val sessaoCardioId: Long,
    val numIntervalo: Int,
    val tipo: String,        // "WORK" ou "REST"
    val duracaoSeg: Int,
    val fcMedia: Int?,
    val distanciaM: Int?
)