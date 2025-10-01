package com.jammes.planodetreino.core.database.entity

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(
    tableName = "series",
    foreignKeys = [
        ForeignKey(entity = SessaoExercicioEntity::class, parentColumns = ["id"], childColumns = ["sessao_exercicio_id"], onDelete = ForeignKey.CASCADE)
    ],
    indices = [Index("sessao_exercicio_id"), Index(value=["sessao_exercicio_id","num_set"], unique=true)]
)
data class SerieEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    @ColumnInfo(name = "sessao_exercicio_id") val sessaoExercicioId: Long,
    @ColumnInfo(name = "num_set") val numSet: Int,
    @ColumnInfo(name = "carga_kg") val cargaKg: Double?, // pode ser nulo para BW
    @ColumnInfo(name = "reps") val reps: Int?,
    @ColumnInfo(name = "rpe") val rpe: Int?,            // ou RIR se preferir
    @ColumnInfo(name = "concluida") val concluida: Boolean = true
)
