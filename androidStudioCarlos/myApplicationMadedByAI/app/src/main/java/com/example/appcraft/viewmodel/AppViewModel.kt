package com.example.appcraft.viewmodel

import androidx.lifecycle.ViewModel
import com.example.appcraft.data.Badge
import com.example.appcraft.data.Lesson
import com.example.appcraft.data.PlaygroundConfig
import com.example.appcraft.data.QuizQuestion
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class AppViewModel : ViewModel() {

    private val _userXp = MutableStateFlow(120)
    val userXp: StateFlow<Int> = _userXp.asStateFlow()

    private val _streakCount = MutableStateFlow(5)
    val streakCount: StateFlow<Int> = _streakCount.asStateFlow()

    private val _completedLessons = MutableStateFlow(setOf("lesson_1"))
    val completedLessons: StateFlow<Set<String>> = _completedLessons.asStateFlow()

    private val _lessons = MutableStateFlow(
        listOf(
            Lesson(
                id = "lesson_1",
                title = "Jetpack Compose Basics",
                category = "UI Development",
                summary = "Master declarative UI with Composable functions, Modifiers, and Layouts.",
                content = "Jetpack Compose is Android's modern toolkit for building native UI. It simplifies and accelerates UI development on Android with less code, powerful tools, and intuitive Kotlin APIs.\n\nKey Concepts:\n• @Composable annotation tells the compiler that this function is intended to convert data into UI.\n• Modifiers allow you to decorate or augment a composable.\n• Column, Row, and Box are building blocks for layout arrangement.",
                codeSnippet = "@Composable\nfun GreetingCard(name: String) {\n    Card(\n        modifier = Modifier.padding(16.dp),\n        elevation = CardDefaults.cardElevation(8.dp)\n    ) {\n        Text(\n            text = \"Hello, \$name!\",\n            style = MaterialTypography.headlineMedium,\n            modifier = Modifier.padding(24.dp)\n        )\n    }\n}",
                duration = "5 min",
                xpReward = 50,
                isCompleted = true
            ),
            Lesson(
                id = "lesson_2",
                title = "MVVM Architecture",
                category = "Architecture",
                summary = "Separate UI from business logic using ViewModel and StateFlow.",
                content = "Model-View-ViewModel (MVVM) is an architectural pattern that separates the graphical user interface from the business logic.\n\n• ViewModel survives configuration changes (like screen rotation).\n• StateFlow exposes state reactively so UI recomposes automatically when data updates.",
                codeSnippet = "class MyViewModel : ViewModel() {\n    private val _uiState = MutableStateFlow(UiState())\n    val uiState: StateFlow<UiState> = _uiState.asStateFlow()\n\n    fun updateData(newValue: String) {\n        _uiState.update { it.copy(text = newValue) }\n    }\n}",
                duration = "8 min",
                xpReward = 75,
                isCompleted = false
            ),
            Lesson(
                id = "lesson_3",
                title = "Kotlin Coroutines & Flow",
                category = "Asynchronous",
                summary = "Write asynchronous, non-blocking code cleanly with suspend functions and Flow.",
                content = "Coroutines are Kotlin's lightweight threads for asynchronous programming.\n\n• suspend functions pause execution without blocking threads.\n• Dispatchers.IO is optimized for disk and network operations.\n• Flow emits multiple values asynchronously over time.",
                codeSnippet = "suspend fun fetchUserData(): User = withContext(Dispatchers.IO) {\n    // Network call\n    api.getUser()\n}",
                duration = "10 min",
                xpReward = 100,
                isCompleted = false
            ),
            Lesson(
                id = "lesson_4",
                title = "Local Persistence with Room",
                category = "Data Storage",
                summary = "Store structured offline data securely using SQLite abstraction via Room.",
                content = "Room is a persistence library that provides an abstraction layer over SQLite to allow fluent database access while harnessing the full power of SQLite.\n\n• @Entity defines a table.\n• @Dao defines database queries and operations.\n• @Database is the main access point.",
                codeSnippet = "@Dao\ninterface UserDao {\n    @Query(\"SELECT * FROM users\")\n    fun getAllUsers(): Flow<List<User>>\n\n    @Insert(onConflict = OnConflictStrategy.REPLACE)\n    suspend fun insertUser(user: User)\n}",
                duration = "7 min",
                xpReward = 80,
                isCompleted = false
            ),
            Lesson(
                id = "lesson_5",
                title = "Navigation in Compose",
                category = "Navigation",
                summary = "Seamlessly navigate between screens and pass arguments with Navigation Compose.",
                content = "Navigation Compose allows you to navigate between composables while taking advantage of the Navigation component's infrastructure and features.\n\n• NavHost defines the navigation graph.\n• NavController manages app navigation back stack.\n• Type-safe route arguments simplify passing data.",
                codeSnippet = "@Composable\nfun AppNavGraph(navController: NavHostController) {\n    NavHost(navController, startDestination = \"home\") {\n        composable(\"home\") { HomeScreen(navController) }\n        composable(\"details/{id}\") { backStackEntry ->\n            val id = backStackEntry.arguments?.getString(\"id\")\n            DetailScreen(id)\n        }\n    }\n}",
                duration = "6 min",
                xpReward = 60,
                isCompleted = false
            )
        )
    )
    val lessons: StateFlow<List<Lesson>> = _lessons.asStateFlow()

    private val _badges = MutableStateFlow(
        listOf(
            Badge("badge_1", "Compose Novice", "Complete your first Jetpack Compose lesson", "🚀", true),
            Badge("badge_2", "Architecture Guru", "Learn MVVM and clean architecture", "🏛️", false),
            Badge("badge_3", "Coroutines Master", "Master asynchronous Kotlin flow", "⚡", false),
            Badge("badge_4", "Quiz Champion", "Score 100% in any mobile dev quiz", "🏆", false)
        )
    )
    val badges: StateFlow<List<Badge>> = _badges.asStateFlow()

    private val _playgroundConfig = MutableStateFlow(PlaygroundConfig())
    val playgroundConfig: StateFlow<PlaygroundConfig> = _playgroundConfig.asStateFlow()

    private val _quizQuestions = MutableStateFlow(
        listOf(
            QuizQuestion(
                1,
                "What annotation is used in Jetpack Compose to define a UI-emitting function?",
                listOf("@UIComponent", "@Composable", "@ViewRender", "@Stateful"),
                1,
                "@Composable tells the Compose compiler that the function is intended to convert data into UI."
            ),
            QuizQuestion(
                2,
                "Which component survives configuration changes like device rotation?",
                listOf("Activity", "Fragment", "ViewModel", "Composable Function"),
                2,
                "ViewModel is designed to store and manage UI-related data lifecycle-consciously, surviving configuration changes."
            ),
            QuizQuestion(
                3,
                "Which dispatcher is best suited for network requests in Kotlin Coroutines?",
                listOf("Dispatchers.Main", "Dispatchers.Default", "Dispatchers.IO", "Dispatchers.Unconfined"),
                2,
                "Dispatchers.IO is optimized for offloading disk or network operations."
            ),
            QuizQuestion(
                4,
                "What Room annotation defines a database table?",
                listOf("@Table", "@Entity", "@Database", "@Model"),
                1,
                "@Entity marks a class as a database table entity in Room."
            )
        )
    )
    val quizQuestions: StateFlow<List<QuizQuestion>> = _quizQuestions.asStateFlow()

    fun markLessonCompleted(lessonId: String) {
        if (!_completedLessons.value.contains(lessonId)) {
            _completedLessons.update { it + lessonId }
            _userXp.update { it + 50 }
            // Unlock corresponding badges if conditions met
            if (_completedLessons.value.size >= 3) {
                _badges.update { list ->
                    list.map { if (it.id == "badge_2") it.copy(isUnlocked = true) else it }
                }
            }
        }
    }

    fun updatePlayground(update: (PlaygroundConfig) -> PlaygroundConfig) {
        _playgroundConfig.update(update)
    }

    fun addXp(amount: Int) {
        _userXp.update { it + amount }
    }
}
