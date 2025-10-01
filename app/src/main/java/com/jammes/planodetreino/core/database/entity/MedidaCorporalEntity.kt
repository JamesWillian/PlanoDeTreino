package com.jammes.planodetreino.core.database.entity

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.Index
import androidx.room.PrimaryKey
import kotlinx.datetime.LocalDate

@Entity(
    tableName = "medidas_corporais",
    indices = [Index("data", unique = true)]
)
data class MedidaCorporalEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    @ColumnInfo(name = "data") val data: LocalDate,
    @ColumnInfo(name = "peso_kg") val pesoKg: Double,
    @ColumnInfo(name = "cintura_cm") val cinturaCm: Double?,
    @ColumnInfo(name = "peito_cm") val peitoCm: Double?,
    @ColumnInfo(name = "braco_cm") val bracoCm: Double?,
    @ColumnInfo(name = "coxa_cm") val coxaCm: Double?,
    @ColumnInfo(name = "gordura_percent") val gorduraPercent: Double? // se usar bioimpedância
)
