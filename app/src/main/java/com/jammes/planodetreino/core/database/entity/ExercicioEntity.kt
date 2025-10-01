package com.jammes.planodetreino.core.database.entity

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(
    tableName = "exercicios",
    indices = [Index("nome", unique = true)]
)
data class ExercicioEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    @ColumnInfo(name = "nome") val nome: String,              // ex.: "Supino reto barra"
    @ColumnInfo(name = "grupo_muscular") val grupoMuscular: String, // ex.: "Peito", "Costas", "Quadríceps"
    @ColumnInfo(name = "is_core") val isCore: Boolean = false,
    @ColumnInfo(name = "observacoes") val observacoes: String? = null
)
