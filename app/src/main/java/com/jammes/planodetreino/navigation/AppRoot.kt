package com.jammes.planodetreino.navigation

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CalendarToday
import androidx.compose.material.icons.filled.FitnessCenter
import androidx.compose.material.icons.filled.Today
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavHostController
import androidx.navigation.compose.*
import com.jammes.planodetreino.feature.hoje.HojeScreen

// --------- Rotas ----------
object Rota {
    const val Hoje = "hoje"
    const val Medidas = "medidas"
    // Adicione mais se quiser: const val Templates = "templates"
}

// --------- Itens da Bottom Bar ----------
data class BottomItem(
    val route: String,
    val label: String,
    val icon: ImageVector
)

private val bottomItems = listOf(
    BottomItem(Rota.Hoje, "Hoje", Icons.Filled.Today),
    BottomItem(Rota.Medidas, "Medidas", Icons.Filled.FitnessCenter),
)

// --------- NavHost + Scaffold ----------
@Composable
fun AppRoot() {
    val navController = rememberNavController()
    Scaffold(
        bottomBar = {
            BottomBar(navController = navController)
        }
    ) { padding ->
        AppNavHost(navController = navController, modifier = Modifier.padding(padding))
    }
}

@Composable
private fun BottomBar(navController: NavHostController) {
    val navBackStack by navController.currentBackStackEntryAsState()
    val current = navBackStack?.destination?.route

    NavigationBar {
        bottomItems.forEach { item ->
            NavigationBarItem(
                selected = current == item.route,
                onClick = {
                    navController.navigate(item.route) {
                        // evita empilhar muitas cópias
                        popUpTo(navController.graph.findStartDestination().id) { saveState = true }
                        launchSingleTop = true
                        restoreState = true
                    }
                },
                icon = { Icon(item.icon, contentDescription = item.label) },
                label = { Text(item.label) }
            )
        }
    }
}

@Composable
private fun AppNavHost(
    navController: NavHostController,
    modifier: Modifier = Modifier
) {
    NavHost(
        navController = navController,
        startDestination = Rota.Hoje,
        modifier = modifier
    ) {
        // --------- HOJE ----------
        composable(Rota.Hoje) {
            HojeScreen(
                onAbrirForca = { sessaoId ->
                    // TODO: navegue p/ tela de força quando criar sua rota
                    // navController.navigate("forca/$sessaoId")
                },
                onAbrirCardio = { sessaoId ->
                    // TODO: navegue p/ tela de cardio quando criar sua rota
                    // navController.navigate("cardio/$sessaoId")
                }
            )
        }

        // --------- MEDIDAS (stub simples) ----------
        composable(Rota.Medidas) {
            MedidasStub()
        }
    }
}

// Tela placeholder para “Medidas”
@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun MedidasStub() {
    Scaffold(
        topBar = { TopAppBar(title = { Text("Medidas") }) }
    ) { p ->
        Column(Modifier.padding(p).padding(16.dp)) {
            Text("Aqui você vai listar/editar suas medidas (peso, cintura, etc.).")
            Text("Integre com ProgressoRepository e crie um gráfico simples.")
        }
    }
}
