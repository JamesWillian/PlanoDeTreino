package com.jammes.planodetreino.domain.mapper

import com.jammes.planodetreino.core.database.entity.*
import com.jammes.planodetreino.domain.model.*

// ----- Entity -> Domain -----
fun ExercicioEntity.toDomain() = Exercicio(id, nome, grupoMuscular, isCore, observacoes)

fun TreinoEntity.toDomain() = Treino(
    id, nome, tipo, diaSemana, parteDoDia, duracaoMin, notas
)

fun TreinoExercicioEntity.toDomain() = TreinoExercicio(
    id, treinoId, exercicioId, ordem, series, repMin, repMax, descansoSeg, alvoRpeMin, alvoRpeMax
)

fun TreinoCardioEntity.toDomain() = TreinoCardio(
    id, treinoId, intensidade, modalidade,
    alvoFcMin, alvoFcMax, hiitWorkSeg, hiitRestSeg, hiitBlocos
)

fun SessaoEntity.toDomain() = Sessao(
    id, data, tipo, templateId, inicio, fim, status, rpeSessao, notas
)

fun SessaoExercicioEntity.toDomain() = SessaoExercicio(
    id, sessaoId, exercicioId, ordem, notas
)

fun SerieEntity.toDomain() = Serie(
    id, sessaoExercicioId, numSet, cargaKg, reps, rpe, concluida
)

fun SessaoCardioEntity.toDomain() = SessaoCardio(
    id, sessaoId, modalidade, intensidade, duracaoMin, distanciaKm, fcMedia, fcMax
)

fun IntervaloCardioEntity.toDomain() = IntervaloCardio(
    id, sessaoCardioId, numIntervalo, tipo, duracaoSeg, fcMedia, distanciaM
)

fun MedidaCorporalEntity.toDomain() = MedidaCorporal(
    id, data, pesoKg, cinturaCm, peitoCm, bracoCm, coxaCm, gorduraPercent
)

// ----- Domain -> Entity -----
fun Exercicio.toEntity() = ExercicioEntity(id, nome, grupoMuscular, isCore, observacoes)

fun Treino.toEntity() = TreinoEntity(
    id, nome, tipo, diaSemana, parteDoDia, duracaoMin, notas
)

fun TreinoExercicio.toEntity() = TreinoExercicioEntity(
    id, treinoId, exercicioId, ordem, series, repMin, repMax, descansoSeg, alvoRpeMin, alvoRpeMax
)

fun TreinoCardio.toEntity() = TreinoCardioEntity(
    id, treinoId, intensidade, modalidade,
    alvoFcMin, alvoFcMax, hiitWorkSeg, hiitRestSeg, hiitBlocos
)

fun Sessao.toEntity() = SessaoEntity(
    id, data, tipo, templateId, inicio, fim, status, rpeSessao, notas
)

fun SessaoExercicio.toEntity() = SessaoExercicioEntity(
    id, sessaoId, exercicioId, ordem, notas
)

fun Serie.toEntity() = SerieEntity(
    id, sessaoExercicioId, numSet, cargaKg, reps, rpe, concluida
)

fun SessaoCardio.toEntity() = SessaoCardioEntity(
    id, sessaoId, modalidade, intensidade, duracaoMin, distanciaKm, fcMedia, fcMax
)

fun IntervaloCardio.toEntity() = IntervaloCardioEntity(
    id, sessaoCardioId, numIntervalo, tipo, duracaoSeg, fcMedia, distanciaM
)

fun MedidaCorporal.toEntity() = MedidaCorporalEntity(
    id, data, pesoKg, cinturaCm, peitoCm, bracoCm, coxaCm, gorduraPercent
)