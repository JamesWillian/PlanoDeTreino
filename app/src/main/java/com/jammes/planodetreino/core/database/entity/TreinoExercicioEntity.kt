package com.jammes.planodetreino.core.database.entity

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(
    tableName = "treinos_exercicios",
    foreignKeys = [
        ForeignKey(
            entity = TreinoEntity::class,
            parentColumns = ["id"],
            childColumns = ["treino_id"],
            onDelete = ForeignKey.CASCADE
        ),
        ForeignKey(
            entity = ExercicioEntity::class,
            parentColumns = ["id"],
            childColumns = ["exercicio_id"],
            onDelete = ForeignKey.RESTRICT
        )
    ],
    indices = [Index("treino_id"), Index("exercicio_id"), Index(value=["treino_id","ordem"], unique=true)]
)
data class TreinoExercicioEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    @ColumnInfo(name = "treino_id") val treinoId: Long,
    @ColumnInfo(name = "exercicio_id") val exercicioId: Long,
    @ColumnInfo(name = "ordem") val ordem: Int,
    @ColumnInfo(name = "series") val series: Int,       // ex.: 3, 4, 5
    @ColumnInfo(name = "rep_min") val repMin: Int?,     // ex.: 6
    @ColumnInfo(name = "rep_max") val repMax: Int?,     // ex.: 8
    @ColumnInfo(name = "descanso_seg") val descansoSeg: Int?, // ex.: 120
    @ColumnInfo(name = "alvo_rpe_min") val alvoRpeMin: Int?,  // ex.: 7
    @ColumnInfo(name = "alvo_rpe_max") val alvoRpeMax: Int?   // ex.: 9
)
