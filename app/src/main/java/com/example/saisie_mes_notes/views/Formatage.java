package com.example.saisie_mes_notes.views;

import java.util.Locale;

/** Met en forme les nombres affichés, avec une virgule comme en français. */
public final class Formatage {

    private Formatage() {
        // Classe utilitaire : on ne crée pas d'objet
    }

    /** Note sur 20 : « 15 » si la note est entière, « 14,5 » sinon. */
    public static String note(double note) {
        if (note == Math.floor(note)) {
            return String.valueOf((int) note);
        }
        return String.format(Locale.FRANCE, "%.1f", note);
    }

    /** Moyenne avec deux décimales : « 13,08 ». */
    public static String moyenne(double moyenne) {
        return String.format(Locale.FRANCE, "%.2f", moyenne);
    }
}
