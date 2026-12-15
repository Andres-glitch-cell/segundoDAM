package com.example.appcraft.data;

import java.util.List;

/**
 * ============================================================================
 * CLASE EN JAVA: QuizQuestionModel
 * ============================================================================
 * Modelo de datos en Java que representa una pregunta del Quiz interactivo.
 * Demuestra el uso de colecciones de Java (List<String>) interoperando con Kotlin.
 * ============================================================================
 */
public class QuizQuestionModel {

    private int id;
    private String question;
    private List<String> options;
    private int correctIndex;
    private String explanation;

    public QuizQuestionModel(int id, String question, List<String> options, int correctIndex, String explanation) {
        this.id = id;
        this.question = question;
        this.options = options;
        this.correctIndex = correctIndex;
        this.explanation = explanation;
    }

    public int getId() {
        return id;
    }

    public String getQuestion() {
        return question;
    }

    public List<String> getOptions() {
        return options;
    }

    public int getCorrectIndex() {
        return correctIndex;
    }

    public String getExplanation() {
        return explanation;
    }
}
