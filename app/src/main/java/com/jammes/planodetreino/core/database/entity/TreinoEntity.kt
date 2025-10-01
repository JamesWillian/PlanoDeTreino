package com.jammes.planodetreino.core.database.entity

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.Index
import androidx.room.PrimaryKey
import com.jammes.planodetreino.ParteDoDia
import com.jammes.planodetreino.TipoTreino

@Entity(
    tableName = "treinos",
    indices = [Index("nome"), Index("dia_semana"), Index("parte_do_dia")]
)
data class TreinoEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    @ColumnInfo(name = "nome") val nome: String,                 // ex.: "Seg - PUSH", "Ter - LOWER A", "Manhã - Z2"
    @ColumnInfo(name = "tipo") val tipo: TipoTreino,             // FORCA ou CARDIO
    @ColumnInfo(name = "dia_semana") val diaSemana: Int,         // 1=Seg ... 7=Dom
    @ColumnInfo(name = "parte_do_dia") val parteDoDia: ParteDoDia, // MANHA / NOITE
    @ColumnInfo(name = "duracao_min") val duracaoMin: Int?,      // ex.: 30 para cardio, 60–90 força
    @ColumnInfo(name = "notas") val notas: String? = null
)
