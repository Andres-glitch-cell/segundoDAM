package com.example.appcraft

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Palette
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Quiz
import androidx.compose.material.icons.filled.School
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp
import com.example.appcraft.ui.screens.*
import com.example.appcraft.ui.theme.AppCraftTheme
import com.example.appcraft.viewmodel.AppViewModel

/**
 * ============================================================================
 * ACTIVITY PRINCIPAL EN KOTLIN: MainActivity (Estilo iOS TabBar)
 * ============================================================================
 * Inicializa la app con el tema Cupertino de Apple y la navegación inferior.
 * ============================================================================
 */
class MainActivity : ComponentActivity() {

    private val viewModel: AppViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            AppCraftTheme {
                MainAppScreen(viewModel)
            }
        }
    }
}

sealed class Screen(val route: String, val title: String, val icon: ImageVector) {
    object Home : Screen("home", "Home", Icons.Default.Home)
    object Lessons : Screen("lessons", "Lessons", Icons.Default.School)
    object Playground : Screen("playground", "Playground", Icons.Default.Palette)
    object Quiz : Screen("quiz", "Quiz", Icons.Default.Quiz)
    object Profile : Screen("profile", "Profile", Icons.Default.Person)
}

@Composable
fun MainAppScreen(viewModel: AppViewModel) {
    var currentTab by remember { mutableStateOf<String>("home") }
    var detailLessonId by remember { mutableStateOf<String?>(null) }

    val items = listOf(
        Screen.Home,
        Screen.Lessons,
        Screen.Playground,
        Screen.Quiz,
        Screen.Profile
    )

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        bottomBar = {
            if (detailLessonId == null) {
                NavigationBar(
                    containerColor = MaterialTheme.colorScheme.surface,
                    tonalElevation = 0.dp
                ) {
                    items.forEach { screen ->
                        NavigationBarItem(
                            icon = { Icon(screen.icon, contentDescription = screen.title) },
                            label = { Text(screen.title) },
                            selected = currentTab == screen.route,
                            onClick = {
                                currentTab = screen.route
                                detailLessonId = null
                            },
                            colors = NavigationBarItemDefaults.colors(
                                selectedIconColor = MaterialTheme.colorScheme.primary,
                                unselectedIconColor = MaterialTheme.colorScheme.onSurfaceVariant,
                                selectedTextColor = MaterialTheme.colorScheme.primary,
                                unselectedTextColor = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        )
                    }
                }
            }
        }
    ) { innerPadding ->
        androidx.compose.foundation.layout.Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            val activeLessonId = detailLessonId
            if (activeLessonId != null) {
                LessonDetailScreen(
                    lessonId = activeLessonId,
                    viewModel = viewModel,
                    onBack = { detailLessonId = null }
                )
            } else {
                when (currentTab) {
                    "home" -> HomeScreen(
                        viewModel = viewModel,
                        onNavigateToLessons = { currentTab = "lessons" },
                        onNavigateToLessonDetail = { lessonId -> detailLessonId = lessonId },
                        onNavigateToPlayground = { currentTab = "playground" },
                        onNavigateToQuiz = { currentTab = "quiz" }
                    )
                    "lessons" -> LessonsScreen(
                        viewModel = viewModel,
                        onLessonClick = { lessonId -> detailLessonId = lessonId }
                    )
                    "playground" -> PlaygroundScreen(viewModel = viewModel)
                    "quiz" -> QuizScreen(viewModel = viewModel)
                    "profile" -> ProfileScreen(viewModel = viewModel)
                }
            }
        }
    }
}
