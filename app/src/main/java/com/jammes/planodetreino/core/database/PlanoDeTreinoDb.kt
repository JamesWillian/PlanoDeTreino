package com.jammes.planodetreino.core.database

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import com.jammes.planodetreino.Converters
import com.jammes.planodetreino.core.database.dao.ExerciciosDao
import com.jammes.planodetreino.core.database.dao.ProgressoDao
import com.jammes.planodetreino.core.database.dao.SessoesDao
import com.jammes.planodetreino.core.database.dao.TreinosDao
import com.jammes.planodetreino.core.database.entity.ExercicioEntity
import com.jammes.planodetreino.core.database.entity.IntervaloCardioEntity
import com.jammes.planodetreino.core.database.entity.MedidaCorporalEntity
import com.jammes.planodetreino.core.database.entity.SerieEntity
import com.jammes.planodetreino.core.database.entity.SessaoCardioEntity
import com.jammes.planodetreino.core.database.entity.SessaoEntity
import com.jammes.planodetreino.core.database.entity.SessaoExercicioEntity
import com.jammes.planodetreino.core.database.entity.TreinoCardioEntity
import com.jammes.planodetreino.core.database.entity.TreinoEntity
import com.jammes.planodetreino.core.database.entity.TreinoExercicioEntity

@Database(
    entities = [
        ExercicioEntity::class,
        TreinoEntity::class,
        TreinoExercicioEntity::class,
        TreinoCardioEntity::class,
        SessaoEntity::class,
        SessaoExercicioEntity::class,
        SerieEntity::class,
        SessaoCardioEntity::class,
        IntervaloCardioEntity::class,
        MedidaCorporalEntity::class
    ],
    version = 1,
    exportSchema = true
)
@TypeConverters(Converters::class)
abstract class PlanoDeTreinoDb : RoomDatabase() {
    abstract fun exerciciosDao(): ExerciciosDao
    abstract fun treinosDao(): TreinosDao
    abstract fun sessoesDao(): SessoesDao
    abstract fun progressoDao(): ProgressoDao

    companion object {
        @Volatile
        private var INSTANCE: PlanoDeTreinoDb? = null

        fun getInstance(context: Context): PlanoDeTreinoDb =
            INSTANCE ?: synchronized(this) {
                INSTANCE ?: Room.databaseBuilder(
                    context.applicationContext,
                    PlanoDeTreinoDb::class.java,
                    DATABASE_NAME
                )
                    // Em desenvolvimento é prático; em produção prefira MIGRATIONS
                    .fallbackToDestructiveMigration(false)
                    .build()
                    .also { INSTANCE = it }
            }

        private const val DATABASE_NAME = "planodetreino.db"
    }
}
