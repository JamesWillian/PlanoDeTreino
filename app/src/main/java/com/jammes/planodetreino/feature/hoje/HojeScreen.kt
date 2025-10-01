package com.jammes.planodetreino.feature.hoje

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import com.jammes.planodetreino.ParteDoDia
import com.jammes.planodetreino.StatusSessao
import com.jammes.planodetreino.TipoTreino
import com.jammes.planodetreino.domain.model.*
import kotlinx.coroutines.flow.collectLatest
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HojeScreen(
    vm: HojeViewModel = hiltViewModel(),
    onAbrirForca: (Long) -> Unit = {},
    onAbrirCardio: (Long) -> Unit = {},
) {
    val ui by vm.uiState.collectAsState()
    val snackbarHostState = remember { SnackbarHostState() }

    // Ouve eventos one-shot (snackbar)
    LaunchedEffect(Unit) {
        vm.event.collectLatest { ev ->
            when (ev) {
                is HojeEvent.Snackbar -> snackbarHostState.showSnackbar(ev.mensagem)
            }
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(title = { Text("Plano de Treino — Hoje") })
        },
        snackbarHost = { SnackbarHost(snackbarHostState) },
        floatingActionButton = {
            // FAB abre ações rápidas (criar cardio/força)
            ExtendedFloatingActionButton(
                text = { Text("Criar sessões padrão") },
                onClick = { vm.garantirSessoesPadraoDoDia() },
                modifier = Modifier,
                icon = { Icon(Icons.Default.Add, "Criar sessões padrão") },
                expanded = false,
                containerColor = MaterialTheme.colorScheme.tertiaryContainer,
                contentColor = MaterialTheme.colorScheme.onTertiaryContainer
            )
        }
    ) { padding ->
        Box(Modifier.fillMaxSize().padding(padding)) {
            when {
                ui.carregando -> {
                    CircularProgressIndicator(Modifier.align(Alignment.Center))
                }
                ui.sessoes.isEmpty() -> {
                    Column(
                        Modifier
                            .fillMaxSize()
                            .padding(24.dp),
                        verticalArrangement = Arrangement.spacedBy(16.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text("Sem sessões para hoje ainda.")
                        Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                            Button(onClick = {
                                vm.criarSessaoPadrao(
                                    tipo = TipoTreino.CARDIO,
                                    parte = ParteDoDia.MANHA,
                                    notas = "Cardio de manhã (Z2/HIIT)"
                                )
                            }) { Text("Criar Cardio") }
                            Button(onClick = {
                                vm.criarSessaoPadrao(
                                    tipo = TipoTreino.FORCA,
                                    parte = ParteDoDia.NOITE,
                                    notas = "Força à noite"
                                )
                            }) { Text("Criar Força") }
                        }
                    }
                }
                else -> {
                    LazyColumn(
                        modifier = Modifier.fillMaxSize().padding(12.dp),
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        items(ui.sessoes) { s ->
                            SessaoCard(
                                sessao = s,
                                onAbrir = {
                                    if (s.tipo == TipoTreino.FORCA) onAbrirForca(s.id) else onAbrirCardio(s.id)
                                },
                                onIniciar = { vm.iniciarSessao(s.id) },
                                onFinalizar = { vm.finalizarSessao(s.id) },
                                onStatus = { novo -> vm.atualizarStatus(s.id, novo) }
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun SessaoCard(
    sessao: Sessao,
    onAbrir: () -> Unit,
    onIniciar: () -> Unit,
    onFinalizar: () -> Unit,
    onStatus: (StatusSessao) -> Unit
) {
    Card(onClick = onAbrir) {
        Column(Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
            Text(
                text = "${sessao.tipo} • ${inferirParteDoDia(sessao)} • ${sessao.status}",
                style = MaterialTheme.typography.titleMedium
            )
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                Text("Data: ${sessao.data}")
            }
            sessao.inicio?.let { Text("Início: $it") }
            sessao.fim?.let { Text("Fim: $it") }
            sessao.notas?.let { Text("Notas: $it") }

            Spacer(Modifier.height(6.dp))
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                OutlinedButton(onClick = onIniciar, enabled = sessao.inicio == null) {
                    Text("Iniciar")
                }
                OutlinedButton(onClick = onFinalizar, enabled = sessao.fim == null) {
                    Text("Finalizar")
                }
                StatusMenuButton(statusAtual = sessao.status, onSelecionar = onStatus)
            }
        }
    }
}

@Composable
private fun StatusMenuButton(
    statusAtual: StatusSessao,
    onSelecionar: (StatusSessao) -> Unit
) {
    var expand by remember { mutableStateOf(false) }
    Box {
        OutlinedButton(onClick = { expand = true }) {
            Text("Status: $statusAtual")
        }
        DropdownMenu(expanded = expand, onDismissRequest = { expand = false }) {
            listOf(
                StatusSessao.PLANEJADA,
                StatusSessao.EM_ANDAMENTO,
                StatusSessao.CONCLUIDA,
                StatusSessao.CANCELADA
            ).forEach { st ->
                DropdownMenuItem(
                    text = { Text(st.name) },
                    onClick = { expand = false; onSelecionar(st) }
                )
            }
        }
    }
}

// mesma heurística do ViewModel (até você salvar isso na Sessao)
private fun inferirParteDoDia(s: Sessao): ParteDoDia =
    if (s.tipo == TipoTreino.CARDIO) ParteDoDia.MANHA else ParteDoDia.NOITE
