package com.jammes.planodetreino.feature.hoje

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.jammes.planodetreino.ParteDoDia
import com.jammes.planodetreino.StatusSessao
import com.jammes.planodetreino.TipoTreino
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import kotlinx.datetime.LocalDate
import kotlin.time.Instant

import com.jammes.planodetreino.domain.model.*
import com.jammes.planodetreino.domain.usecase.*
import kotlinx.datetime.TimeZone
import kotlinx.datetime.todayIn
import kotlin.time.Clock

/**
 * UI State para a tela "Hoje"
 */
data class HojeUiState(
    val carregando: Boolean = true,
    val sessoes: List<Sessao> = emptyList(),
    val hoje: LocalDate = Clock.System.todayIn(TimeZone.currentSystemDefault()),
    val erro: String? = null
)

/**
 * Eventos one-shot (snackbar, navegação, etc.)
 */
sealed class HojeEvent {
    data class Snackbar(val mensagem: String) : HojeEvent()
}

@HiltViewModel
class HojeViewModel @Inject constructor(
    // Casos de uso principais da tela
    private val observarSessoesPorData: ObservarSessoesPorData,
    private val criarSessao: CriarSessao,
    private val atualizarStatusSessao: AtualizarStatusSessao,
    private val iniciarSessaoUc: IniciarSessao,
    private val finalizarSessaoUc: FinalizarSessao
) : ViewModel() {

    private val _uiState = MutableStateFlow(HojeUiState())
    val uiState: StateFlow<HojeUiState> = _uiState.asStateFlow()

    // Eventos one-shot
    private val _event = MutableSharedFlow<HojeEvent>()
    val event: SharedFlow<HojeEvent> = _event.asSharedFlow()

    // Data de hoje
    private val hoje: LocalDate = Clock.System.todayIn(TimeZone.currentSystemDefault())

    init {
        // Observa as sessões de hoje continuamente
        viewModelScope.launch {
            observarSessoesPorData(hoje)
                .onStart { _uiState.update { it.copy(carregando = true, erro = null) } }
                .catch { e ->
                    _uiState.update { it.copy(carregando = false, erro = e.message ?: "Erro ao carregar sessões") }
                    _event.emit(HojeEvent.Snackbar("Falha ao carregar sessões"))
                }
                .collect { lista ->
                    _uiState.update {
                        it.copy(
                            carregando = false,
                            sessoes = lista,
                            hoje = hoje,
                            erro = null
                        )
                    }
                }
        }
    }

    /**
     * Cria uma sessão "padrão" para hoje.
     * Ex.: (CARDIO, MANHA) ou (FORCA, NOITE).
     * Opcional: informar templateId se você já tiver os templates cadastrados.
     */
    fun criarSessaoPadrao(
        tipo: TipoTreino,
        parte: ParteDoDia,
        templateId: Long? = null,
        notas: String? = null
    ) {
        viewModelScope.launch {
            try {
                val s = Sessao(
                    id = 0L,
                    data = hoje,
                    tipo = tipo,
                    templateId = templateId,
                    inicio = null,
                    fim = null,
                    status = StatusSessao.PLANEJADA,
                    rpeSessao = null,
                    notas = notas
                )
                criarSessao(s)
                _event.emit(HojeEvent.Snackbar("Sessão criada: $tipo • $parte"))
            } catch (e: Exception) {
                _event.emit(HojeEvent.Snackbar("Erro ao criar sessão"))
            }
        }
    }

    /**
     * Atalho: cria as duas sessões padrão do seu fluxo (cardio manhã + força noite),
     * somente se ainda não existirem para hoje.
     */
    fun garantirSessoesPadraoDoDia() {
        val sessoes = _uiState.value.sessoes
        val temCardioManha = sessoes.any { it.tipo == TipoTreino.CARDIO && it.parteDoDia() == ParteDoDia.MANHA }
        val temForcaNoite = sessoes.any { it.tipo == TipoTreino.FORCA && it.parteDoDia() == ParteDoDia.NOITE }

        if (!temCardioManha) {
            criarSessaoPadrao(
                tipo = TipoTreino.CARDIO,
                parte = ParteDoDia.MANHA,
                notas = "Cardio de manhã (Z2/HIIT conforme plano)"
            )
        }
        if (!temForcaNoite) {
            criarSessaoPadrao(
                tipo = TipoTreino.FORCA,
                parte = ParteDoDia.NOITE,
                notas = "Musculação à noite (conforme plano)"
            )
        }
    }

    /**
     * Marca o início da sessão agora (ou com um Instant custom).
     */
    fun iniciarSessao(idSessao: Long, instante: Instant = Clock.System.now()) {
        viewModelScope.launch {
            try {
                iniciarSessaoUc(idSessao, instante)
            } catch (e: Exception) {
                _event.emit(HojeEvent.Snackbar("Erro ao iniciar sessão"))
            }
        }
    }

    /**
     * Marca o fim da sessão agora (ou com um Instant custom).
     */
    fun finalizarSessao(idSessao: Long, instante: Instant = Clock.System.now()) {
        viewModelScope.launch {
            try {
                finalizarSessaoUc(idSessao, instante)
            } catch (e: Exception) {
                _event.emit(HojeEvent.Snackbar("Erro ao finalizar sessão"))
            }
        }
    }

    /**
     * Atualiza o status da sessão (PLANEJADA, EM_ANDAMENTO, CONCLUIDA, CANCELADA)
     */
    fun atualizarStatus(idSessao: Long, status: StatusSessao) {
        viewModelScope.launch {
            try {
                atualizarStatusSessao(idSessao, status)
            } catch (e: Exception) {
                _event.emit(HojeEvent.Snackbar("Erro ao atualizar status"))
            }
        }
    }

    /**
     * Helper para forçar um refresh UI (útil se você fizer alguma ação que
     * não esteja no fluxo observado).
     */
    fun refresh() {
        // Como a fonte é Flow do repositório, geralmente não precisa de nada aqui.
        // Mantemos para simetria futura (ex.: invalidar caches).
        _uiState.update { it.copy(hoje = hoje) }
    }
}

/**
 * Extensão bacana: inferir ParteDoDia pela hora de início/fim.
 * - Se tiver início e estiver antes das 12h → MANHA
 * - Se tiver início e for >= 12h → NOITE
 * - Se não tiver horário, chuta MANHA p/ CARDIO e NOITE p/ FORCA (seu fluxo)
 */
private fun Sessao.parteDoDia(): ParteDoDia {
    // Se existir horário, você pode ajustar a regra. Mantemos simples aqui.
    return when (this.tipo) {
        TipoTreino.CARDIO -> ParteDoDia.MANHA
        TipoTreino.FORCA  -> ParteDoDia.NOITE
    }
}
