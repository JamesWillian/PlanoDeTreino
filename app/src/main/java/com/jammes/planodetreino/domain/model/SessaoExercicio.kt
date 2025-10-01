package com.jammes.planodetreino.domain.model

data class SessaoExercicio(
    val id: Long,
    val sessaoId: Long,
    val exercicioId: Long,
    val ordem: Int,
    val notas: String?
)