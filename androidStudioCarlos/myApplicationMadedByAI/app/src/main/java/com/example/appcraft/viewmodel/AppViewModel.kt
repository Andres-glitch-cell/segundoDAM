package com.example.appcraft.viewmodel

import androidx.lifecycle.ViewModel
import com.example.appcraft.data.Badge
import com.example.appcraft.data.LessonModel
import com.example.appcraft.data.PlaygroundConfig
import com.example.appcraft.data.QuizQuestionModel
import com.example.appcraft.utils.AppAnalyticsHelper
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

/**
 * ============================================================================
 * VIEWMODEL EN KOTLIN: AppViewModel (Maximum Professional Edition)
 * ============================================================================
 * Gestiona estados avanzados como filtrado por búsqueda, pestañas de código
 * Java vs. Kotlin, y persistencia reactiva de XP y rachas.
 * ============================================================================
 */
class AppViewModel : ViewModel() {

    private val _userXp = MutableStateFlow(240)
    val userXp: StateFlow<Int> = _userXp.asStateFlow()

    private val _streakCount = MutableStateFlow(7)
    val streakCount: StateFlow<Int> = _streakCount.asStateFlow()

    private val _completedLessons = MutableStateFlow(setOf("lesson_1", "lesson_2"))
    val completedLessons: StateFlow<Set<String>> = _completedLessons.asStateFlow()

    private val _searchQuery = MutableStateFlow("")
    val searchQuery: StateFlow<String> = _searchQuery.asStateFlow()

    private val _lessons = MutableStateFlow(
        listOf(
            LessonModel(
                "lesson_1",
                "Jetpack Compose & UI",
                "UI / Declarative",
                "Learn declarative UI with Composable functions and Modifiers.",
                "Jetpack Compose is Android's modern toolkit for building native UI.\n\n• Declaring UI states instead of imperative mutations.\n• Built-in Material 3 and Cupertino design systems.",
                "// CÓDIGO EN JAVA (Traducción con Interoperabilidad)\npublic class GreetingCard {\n    public static void render() {\n        // En Android moderno se prefiere Kotlin para Compose,\n        // pero las clases de negocio se escriben en Java.\n    }\n}",
                "@Composable\nfun GreetingCard(name: String) {\n    Card(\n        modifier = Modifier.padding(16.dp),\n        elevation = CardDefaults.cardElevation(8.dp)\n    ) {\n        Text(\n            text = \"Hello, \$name!\",\n            style = MaterialTheme.typography.headlineMedium\n        )\n    }\n}",
                "6 min",
                50,
                true
            ),
            LessonModel(
                "lesson_2",
                "MVVM & StateFlow",
                "Architecture",
                "Clean separation of concerns using ViewModel and reactive flows.",
                "Model-View-ViewModel separates UI from business logic.\n\n• ViewModel survives screen rotation.\n• StateFlow exposes observable state reactively.",
                "// CÓDIGO EN JAVA (ViewModel tradicional)\npublic class MyJavaViewModel extends ViewModel {\n    private final MutableLiveData<String> state = new MutableLiveData<>();\n    public LiveData<String> getState() { return state; }\n}",
                "class MyKotlinViewModel : ViewModel() {\n    private val _uiState = MutableStateFlow(UiState())\n    val uiState: StateFlow<UiState> = _uiState.asStateFlow()\n}",
                "10 min",
                80,
                true
            ),
            LessonModel(
                "lesson_3",
                "Kotlin Coroutines",
                "Asynchronous",
                "Non-blocking asynchronous programming with suspend functions.",
                "Coroutines are lightweight threads in Kotlin.\n\n• suspend fun pauses execution without blocking threads.\n• Dispatchers.IO for background network/disk tasks.",
                "// CÓDIGO EN JAVA (Uso de ExecutorService clásico)\nExecutorService executor = Executors.newFixedThreadPool(4);\nexecutor.execute(() -> {\n    // Tarea en segundo plano\n});",
                "suspend fun fetchUserData(): User = withContext(Dispatchers.IO) {\n    api.getUser()\n}",
                "12 min",
                100,
                false
            ),
            LessonModel(
                "lesson_4",
                "Room Database",
                "Data Storage",
                "Robust SQLite persistence abstraction library.",
                "Room provides type-safe compile-time SQL query validation.\n\n• @Entity for tables.\n• @Dao for database operations.",
                "// CÓDIGO EN JAVA (Room DAO clásico)\n@Dao\npublic interface UserDao {\n    @Query(\"SELECT * FROM users\")\n    LiveData<List<User>> getAll();\n}",
                "@Dao\ninterface UserDao {\n    @Query(\"SELECT * FROM users\")\n    fun getAllUsers(): Flow<List<User>>\n}",
                "8 min",
                70,
                false
            )
        )
    )
    val lessons: StateFlow<List<LessonModel>> = _lessons.asStateFlow()

    private val _badges = MutableStateFlow(
        listOf(
            Badge("badge_1", "SwiftUI / Compose Expert", "Master declarative UI systems", "🚀", true),
            Badge("badge_2", "Architecture Guru", "Master MVVM & Clean Architecture", "🏛️", true),
            Badge("badge_3", "Async Master", "Master Coroutines & Threads", "⚡", false),
            Badge("badge_4", "Elite Scholar", "Complete all curriculum modules", "🏆", false)
        )
    )
    val badges: StateFlow<List<Badge>> = _badges.asStateFlow()

    private val _playgroundConfig = MutableStateFlow(PlaygroundConfig())
    val playgroundConfig: StateFlow<PlaygroundConfig> = _playgroundConfig.asStateFlow()

    private val _quizQuestions = MutableStateFlow(
        listOf(
            QuizQuestionModel(
                1,
                "Which annotation defines a Jetpack Compose UI function?",
                listOf("@UIComponent", "@Composable", "@ViewRender", "@Stateful"),
                1,
                "@Composable instructs the compiler to generate UI nodes."
            ),
            QuizQuestionModel(
                2,
                "What survives configuration changes like rotation in Android?",
                listOf("Activity", "Fragment", "ViewModel", "View"),
                2,
                "ViewModel survives configuration changes automatically."
            ),
            QuizQuestionModel(
                3,
                "Which dispatcher is optimized for disk/network in Kotlin?",
                listOf("Dispatchers.Main", "Dispatchers.Default", "Dispatchers.IO", "Dispatchers.Unconfined"),
                2,
                "Dispatchers.IO is designed for I/O operations."
            )
        )
    )
    val quizQuestions: StateFlow<List<QuizQuestionModel>> = _quizQuestions.asStateFlow()

    fun setSearchQuery(query: String) {
        _searchQuery.value = query
    }

    fun markLessonCompleted(lessonId: String) {
        if (!_completedLessons.value.contains(lessonId)) {
            _completedLessons.update { it + lessonId }
            _userXp.update { it + 50 }
            AppAnalyticsHelper.logEvent("professional_lesson_completed_$lessonId")
        }
    }

    fun updatePlayground(update: (PlaygroundConfig) -> PlaygroundConfig) {
        _playgroundConfig.update(update)
    }

    fun addXp(amount: Int) {
        _userXp.update { it + amount }
        AppAnalyticsHelper.logEvent("xp_added_$amount")
    }
}
