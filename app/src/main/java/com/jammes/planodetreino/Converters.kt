package com.jammes.planodetreino

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.room.TypeConverter
import kotlin.time.Instant
import kotlinx.datetime.LocalDate
import kotlin.time.ExperimentalTime

@RequiresApi(Build.VERSION_CODES.O)
@OptIn(ExperimentalTime::class)
class Converters {
    @TypeConverter fun fromInstant(v: Instant?): Long? = v?.toEpochMilliseconds()
    @TypeConverter fun toInstant(v: Long?): Instant? = v?.let { Instant.fromEpochMilliseconds(it) }

    @TypeConverter fun fromLocalDate(v: LocalDate?): String? = v?.toString()
    @TypeConverter fun toLocalDate(v: String?): LocalDate? = v?.let(LocalDate::parse)

    @TypeConverter fun fromEnumParte(v: ParteDoDia?): String? = v?.name
    @TypeConverter fun toEnumParte(v: String?): ParteDoDia? = v?.let { ParteDoDia.valueOf(it) }

    @TypeConverter fun fromEnumTipo(v: TipoTreino?): String? = v?.name
    @TypeConverter fun toEnumTipo(v: String?): TipoTreino? = v?.let { TipoTreino.valueOf(it) }

    @TypeConverter fun fromEnumInt(v: IntensidadeCardio?): String? = v?.name
    @TypeConverter fun toEnumInt(v: String?): IntensidadeCardio? = v?.let { IntensidadeCardio.valueOf(it) }

    @TypeConverter fun fromEnumMod(v: ModalidadeCardio?): String? = v?.name
    @TypeConverter fun toEnumMod(v: String?): ModalidadeCardio? = v?.let { ModalidadeCardio.valueOf(it) }

    @TypeConverter fun fromEnumStatus(v: StatusSessao?): String? = v?.name
    @TypeConverter fun toEnumStatus(v: String?): StatusSessao? = v?.let { StatusSessao.valueOf(it) }
}
