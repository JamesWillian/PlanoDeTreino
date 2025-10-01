package com.jammes.planodetreino.di

import android.content.Context
import com.jammes.planodetreino.core.database.PlanoDeTreinoDb
import com.jammes.planodetreino.core.database.dao.*
import com.jammes.planodetreino.data.repository.*
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DataModule {

    @Provides
    @Singleton
    fun provideDb(@ApplicationContext ctx: Context): PlanoDeTreinoDb =
        PlanoDeTreinoDb.getInstance(ctx)

    @Provides fun exerciciosDao(db: PlanoDeTreinoDb) = db.exerciciosDao()
    @Provides fun treinosDao(db: PlanoDeTreinoDb) = db.treinosDao()
    @Provides fun sessoesDao(db: PlanoDeTreinoDb) = db.sessoesDao()
    @Provides fun progressoDao(db: PlanoDeTreinoDb) = db.progressoDao()

    @Provides @Singleton
    fun exerciciosRepo(dao: ExerciciosDao) = ExerciciosRepositoryImpl(dao)

    @Provides @Singleton
    fun treinosRepo(dao: TreinosDao) = TreinosRepositoryImpl(dao)

    @Provides @Singleton
    fun sessoesRepo(dao: SessoesDao) = SessoesRepositoryImpl(dao)

    @Provides @Singleton
    fun progressoRepo(dao: ProgressoDao) = ProgressoRepositoryImpl(dao)
}
