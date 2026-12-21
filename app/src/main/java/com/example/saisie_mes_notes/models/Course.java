package com.example.saisie_mes_notes.models;

/** Un cours du carnet : son nom, son nombre de crédits et sa note sur 20. */
public class Course {

    private final long id;
    private final String nom;
    private final int credits;
    private final double note;

    public Course(long id, String nom, int credits, double note) {
        this.id = id;
        this.nom = nom;
        this.credits = credits;
        this.note = note;
    }

    public long getId() {
        return id;
    }

    public String getNom() {
        return nom;
    }

    public int getCredits() {
        return credits;
    }

    public double getNote() {
        return note;
    }
}
