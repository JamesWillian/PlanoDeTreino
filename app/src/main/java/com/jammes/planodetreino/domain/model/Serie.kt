package com.jammes.planodetreino.domain.model

data class Serie(
    val id: Long,
    val sessaoExercicioId: Long,
    val numSet: Int,
    val cargaKg: Double?,
    val reps: Int?,
    val rpe: Int?,
    val concluida: Boolean
)