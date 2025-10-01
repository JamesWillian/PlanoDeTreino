package com.jammes.planodetreino.core.database.entity

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(
    tableName = "sessoes_exercicios",
    foreignKeys = [
        ForeignKey(entity = SessaoEntity::class, parentColumns = ["id"], childColumns = ["sessao_id"], onDelete = ForeignKey.CASCADE),
        ForeignKey(entity = ExercicioEntity::class, parentColumns = ["id"], childColumns = ["exercicio_id"], onDelete = ForeignKey.RESTRICT)
    ],
    indices = [Index("sessao_id"), Index("exercicio_id")]
)
data class SessaoExercicioEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    @ColumnInfo(name = "sessao_id") val sessaoId: Long,
    @ColumnInfo(name = "exercicio_id") val exercicioId: Long,
    @ColumnInfo(name = "ordem") val ordem: Int,
    @ColumnInfo(name = "notas") val notas: String? = null
)
