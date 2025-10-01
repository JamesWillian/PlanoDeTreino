package com.jammes.planodetreino.di

import com.jammes.planodetreino.data.repository.ExerciciosRepositoryImpl
import com.jammes.planodetreino.data.repository.ProgressoRepositoryImpl
import com.jammes.planodetreino.data.repository.SessoesRepositoryImpl
import com.jammes.planodetreino.data.repository.TreinosRepositoryImpl
import com.jammes.planodetreino.domain.repository.ExerciciosRepository
import com.jammes.planodetreino.domain.repository.ProgressoRepository
import com.jammes.planodetreino.domain.repository.SessoesRepository
import com.jammes.planodetreino.domain.repository.TreinosRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {

    @Binds
    @Singleton
    abstract fun bindExerciciosRepository(impl: ExerciciosRepositoryImpl): ExerciciosRepository

    @Binds @Singleton
    abstract fun bindTreinosRepository(impl: TreinosRepositoryImpl): TreinosRepository

    @Binds @Singleton
    abstract fun bindSessoesRepository(impl: SessoesRepositoryImpl): SessoesRepository

    @Binds @Singleton
    abstract fun bindProgressoRepository(impl: ProgressoRepositoryImpl): ProgressoRepository
}