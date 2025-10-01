package com.jammes.planodetreino.domain.model

data class Exercicio(
    val id: Long,
    val nome: String,
    val grupoMuscular: String,
    val isCore: Boolean,
    val observacoes: String?
)