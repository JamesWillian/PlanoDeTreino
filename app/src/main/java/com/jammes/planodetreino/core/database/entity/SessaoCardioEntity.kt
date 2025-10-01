package com.jammes.planodetreino.core.database.entity

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey
import com.jammes.planodetreino.IntensidadeCardio
import com.jammes.planodetreino.ModalidadeCardio

@Entity(
    tableName = "sessoes_cardio",
    foreignKeys = [
        ForeignKey(
            entity = SessaoEntity::class,
            parentColumns = ["id"],
            childColumns = ["sessao_id"],
            onDelete = ForeignKey.CASCADE
        )
    ],
    indices = [Index("sessao_id")]
)
data class SessaoCardioEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    @ColumnInfo(name = "sessao_id") val sessaoId: Long,
    @ColumnInfo(name = "modalidade") val modalidade: ModalidadeCardio,
    @ColumnInfo(name = "intensidade") val intensidade: IntensidadeCardio,
    @ColumnInfo(name = "duracao_min") val duracaoMin: Int,
    @ColumnInfo(name = "distancia_km") val distanciaKm: Double?, // opcional
    @ColumnInfo(name = "fc_media") val fcMedia: Int?,            // bpm
    @ColumnInfo(name = "fc_max") val fcMax: Int?
)
