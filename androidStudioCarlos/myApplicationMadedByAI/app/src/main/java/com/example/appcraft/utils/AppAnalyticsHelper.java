package com.example.appcraft.utils;

import android.util.Log;

/**
 * ============================================================================
 * CLASE UTILITARIA EN JAVA: AppAnalyticsHelper
 * ============================================================================
 * Demuestra el uso de métodos estáticos (`static`) en Java.
 * Desde tu código en Kotlin puedes llamar a estos métodos directamente escribiendo:
 * `AppAnalyticsHelper.logEvent("nombre_del_evento");`
 * Esto es un ejemplo perfecto de cómo Java y Kotlin colaboran en el mismo proyecto.
 * ============================================================================
 */
public class AppAnalyticsHelper {

    private static final String TAG = "AppCraftAnalytics";

    /**
     * Método estático para registrar eventos de aprendizaje del usuario.
     *
     * @param eventName Nombre del evento realizado (ej. "lesson_completed", "quiz_answered")
     */
    public static void logEvent(String eventName) {
        Log.d(TAG, "[JAVA ANALYTICS] Event tracked successfully -> " + eventName);
    }
}
