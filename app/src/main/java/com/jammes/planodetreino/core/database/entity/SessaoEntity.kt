package com.jammes.planodetreino.core.database.entity

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey
import com.jammes.planodetreino.StatusSessao
import com.jammes.planodetreino.TipoTreino
import kotlin.time.ExperimentalTime
import kotlin.time.Instant
import kotlinx.datetime.LocalDate

@Entity(
    tableName = "sessoes",
    foreignKeys = [
        ForeignKey(
            entity = TreinoEntity::class,
            parentColumns = ["id"],
            childColumns = ["template_id"],
            onDelete = ForeignKey.SET_NULL
        )
    ],
    indices = [Index("data"), Index("tipo"), Index("template_id")]
)
data class SessaoEntity @OptIn(ExperimentalTime::class) constructor(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    @ColumnInfo(name = "data") val data: LocalDate,         // dia da sessão
    @ColumnInfo(name = "tipo") val tipo: TipoTreino,        // FORCA / CARDIO
    @ColumnInfo(name = "template_id") val templateId: Long?,// de qual template veio (se veio)
    @ColumnInfo(name = "inicio") val inicio: Instant?,      // horário real
    @ColumnInfo(name = "fim") val fim: Instant?,
    @ColumnInfo(name = "status") val status: StatusSessao = StatusSessao.CONCLUIDA,
    @ColumnInfo(name = "rpe_sessao") val rpeSessao: Int?,   // percepção geral 1–10
    @ColumnInfo(name = "notas") val notas: String? = null
)
