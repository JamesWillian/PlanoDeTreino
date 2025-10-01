package com.jammes.planodetreino.core.database.entity

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(
    tableName = "intervalos_cardio",
    foreignKeys = [
        ForeignKey(entity = SessaoCardioEntity::class, parentColumns = ["id"], childColumns = ["sessao_cardio_id"], onDelete = ForeignKey.CASCADE)
    ],
    indices = [Index("sessao_cardio_id")]
)
data class IntervaloCardioEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    @ColumnInfo(name = "sessao_cardio_id") val sessaoCardioId: Long,
    @ColumnInfo(name = "num_intervalo") val numIntervalo: Int,
    @ColumnInfo(name = "tipo") val tipo: String,       // "WORK" ou "REST"
    @ColumnInfo(name = "duracao_seg") val duracaoSeg: Int,
    @ColumnInfo(name = "fc_media") val fcMedia: Int?,
    @ColumnInfo(name = "distancia_m") val distanciaM: Int?
)
