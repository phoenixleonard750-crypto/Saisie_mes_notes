package com.example.saisie_mes_notes.models;

import java.util.List;

/**
 * Calculs du carnet : moyenne pondérée et mention.
 * Cette classe ne connaît ni l'écran ni les textes affichés.
 */
public final class GradeCalculator {

    private GradeCalculator() {
        // Classe utilitaire : on ne crée pas d'objet
    }

    /**
     * Moyenne pondérée par les crédits : somme(note × crédits) / somme(crédits).
     * Renvoie NaN si la liste est vide, car il n'y a alors pas de moyenne.
     */
    public static double moyennePonderee(List<Course> cours) {
        double sommeNotesPonderees = 0;
        int totalCredits = 0;
        for (Course c : cours) {
            sommeNotesPonderees += c.getNote() * c.getCredits();
            totalCredits += c.getCredits();
        }
        if (totalCredits == 0) {
            return Double.NaN;
        }
        return sommeNotesPonderees / totalCredits;
    }

    /**
     * Mention selon la moyenne :
     * moins de 10 insuffisant, 10 à 12 passable, 12 à 14 assez bien,
     * 14 à 16 bien, 16 et plus très bien.
     */
    public static Mention mention(double moyenne) {
        if (Double.isNaN(moyenne)) {
            throw new IllegalArgumentException("Pas de mention sans moyenne");
        }
        if (moyenne < 10) {
            return Mention.INSUFFISANT;
        }
        if (moyenne < 12) {
            return Mention.PASSABLE;
        }
        if (moyenne < 14) {
            return Mention.ASSEZ_BIEN;
        }
        if (moyenne < 16) {
            return Mention.BIEN;
        }
        return Mention.TRES_BIEN;
    }
}
