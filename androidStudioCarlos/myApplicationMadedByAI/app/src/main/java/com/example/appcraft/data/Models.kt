package com.example.appcraft.data

data class Lesson(
    val id: String,
    val title: String,
    val category: String,
    val summary: String,
    val content: String,
    val codeSnippet: String,
    val duration: String,
    val xpReward: Int,
    val isCompleted: Boolean = false
)

data class QuizQuestion(
    val id: Int,
    val question: String,
    val options: List<String>,
    val correctIndex: Int,
    val explanation: String
)

data class Badge(
    val id: String,
    val title: String,
    val description: String,
    val iconEmoji: String,
    val isUnlocked: Boolean = false
)

data class PlaygroundConfig(
    val backgroundColorIndex: Int = 0,
    val paddingDp: Int = 16,
    val cornerRadiusDp: Int = 12,
    val titleText: String = "Hello AppCraft",
    val showShadow: Boolean = true,
    val isDarkModeCard: Boolean = false
)
