package com.jammes.planodetreino.data

import com.jammes.planodetreino.core.database.PlanoDeTreinoDb
import com.jammes.planodetreino.data.fake.*
import com.jammes.planodetreino.data.repository.*
import com.jammes.planodetreino.domain.repository.*

class RepositoriesModule(
    db: PlanoDeTreinoDb,
    useFake: Boolean = false
) {
    val exerciciosRepository: ExerciciosRepository
    val treinosRepository: TreinosRepository
    val sessoesRepository: SessoesRepository
    val progressoRepository: ProgressoRepository

    init {
        if (useFake) {
            exerciciosRepository = FakeExerciciosRepository()
            treinosRepository = FakeTreinosRepository()
            sessoesRepository = FakeSessoesRepository()
            progressoRepository = FakeProgressoRepository()
        } else {
            exerciciosRepository = ExerciciosRepositoryImpl(db.exerciciosDao())
            treinosRepository = TreinosRepositoryImpl(db.treinosDao())
            sessoesRepository = SessoesRepositoryImpl(db.sessoesDao())
            progressoRepository = ProgressoRepositoryImpl(db.progressoDao())
        }
    }
}
