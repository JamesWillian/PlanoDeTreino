package com.jammes.planodetreino.domain.model

import kotlinx.datetime.LocalDate

data class MedidaCorporal(
    val id: Long,
    val data: LocalDate,
    val pesoKg: Double,
    val cinturaCm: Double?,
    val peitoCm: Double?,
    val bracoCm: Double?,
    val coxaCm: Double?,
    val gorduraPercent: Double?
)