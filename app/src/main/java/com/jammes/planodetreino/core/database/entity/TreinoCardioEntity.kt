package com.jammes.planodetreino.core.database.entity

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey
import com.jammes.planodetreino.IntensidadeCardio
import com.jammes.planodetreino.ModalidadeCardio

@Entity(
    tableName = "treinos_cardio",
    foreignKeys = [
        ForeignKey(
            entity = TreinoEntity::class,
            parentColumns = ["id"],
            childColumns = ["treino_id"],
            onDelete = ForeignKey.CASCADE
        )
    ],
    indices = [Index("treino_id")]
)
data class TreinoCardioEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    @ColumnInfo(name = "treino_id") val treinoId: Long,
    @ColumnInfo(name = "intensidade") val intensidade: IntensidadeCardio, // Z2, HIIT, TEMPO
    @ColumnInfo(name = "modalidade") val modalidade: ModalidadeCardio,    // ESTEIRA, BIKE...
    // Z2/TEMPO:
    @ColumnInfo(name = "alvo_fc_min") val alvoFcMin: Int?, // bpm
    @ColumnInfo(name = "alvo_fc_max") val alvoFcMax: Int?,
    // HIIT:
    @ColumnInfo(name = "hiit_work_seg") val hiitWorkSeg: Int?, // ex.: 30 ou 40
    @ColumnInfo(name = "hiit_rest_seg") val hiitRestSeg: Int?, // ex.: 90 ou 80
    @ColumnInfo(name = "hiit_blocos") val hiitBlocos: Int?     // ex.: 8–10
)
