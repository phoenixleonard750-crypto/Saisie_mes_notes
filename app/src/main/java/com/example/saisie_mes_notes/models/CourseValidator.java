package com.example.saisie_mes_notes.models;

/** Règles de saisie d'un cours. Chaque méthode renvoie true si la valeur est acceptable. */
public final class CourseValidator {

    private CourseValidator() {
        // Classe utilitaire : on ne crée pas d'objet
    }

    public static boolean nomValide(String nom) {
        return nom != null && !nom.trim().isEmpty();
    }

    public static boolean creditsValides(int credits) {
        return credits > 0;
    }

    public static boolean noteValide(double note) {
        return note >= 0 && note <= 20;
    }
}
