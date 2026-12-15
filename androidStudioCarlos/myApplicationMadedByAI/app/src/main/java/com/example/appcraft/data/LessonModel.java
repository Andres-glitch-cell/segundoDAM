package com.example.appcraft.data;

/**
 * ============================================================================
 * CLASE EN JAVA: LessonModel (Maximum Professional iOS Edition)
 * ============================================================================
 * Modelo de datos optimizado para soportar ejemplos tanto en Java como en Kotlin,
 * permitiendo comparar el código de ambos lenguajes lado a lado en la app.
 * ============================================================================
 */
public class LessonModel {
    private String id;
    private String title;
    private String category;
    private String summary;
    private String content;
    private String javaCodeSnippet;
    private String kotlinCodeSnippet;
    private String duration;
    private int xpReward;
    private boolean isCompleted;

    public LessonModel(String id, String title, String category, String summary,
                       String content, String javaCodeSnippet, String kotlinCodeSnippet,
                       String duration, int xpReward, boolean isCompleted) {
        this.id = id;
        this.title = title;
        this.category = category;
        this.summary = summary;
        this.content = content;
        this.javaCodeSnippet = javaCodeSnippet;
        this.kotlinCodeSnippet = kotlinCodeSnippet;
        this.duration = duration;
        this.xpReward = xpReward;
        this.isCompleted = isCompleted;
    }

    public String getId() { return id; }
    public String getTitle() { return title; }
    public String getCategory() { return category; }
    public String getSummary() { return summary; }
    public String getContent() { return content; }
    public String getJavaCodeSnippet() { return javaCodeSnippet; }
    public String getKotlinCodeSnippet() { return kotlinCodeSnippet; }
    public String getDuration() { return duration; }
    public int getXpReward() { return xpReward; }
    public boolean isCompleted() { return isCompleted; }
    public void setCompleted(boolean completed) { isCompleted = completed; }
}
