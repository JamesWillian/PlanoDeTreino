package com.jammes.planodetreino.domain.model

data class TreinoExercicio(
    val id: Long,
    val treinoId: Long,
    val exercicioId: Long,
    val ordem: Int,
    val series: Int,
    val repMin: Int?,
    val repMax: Int?,
    val descansoSeg: Int?,
    val alvoRpeMin: Int?,
    val alvoRpeMax: Int?
)