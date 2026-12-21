package com.example.saisie_mes_notes.data;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import com.example.saisie_mes_notes.models.Course;

import java.util.ArrayList;
import java.util.List;

/**
 * Base SQLite du carnet : une seule table, « cours ».
 * Les données restent enregistrées après la fermeture de l'application.
 */
public class CourseDatabaseHelper extends SQLiteOpenHelper {

    private static final String NOM_BASE = "carnet.db";
    private static final int VERSION = 1;

    static final String TABLE = "cours";
    static final String COL_ID = "id";
    static final String COL_NOM = "nom";
    static final String COL_CREDITS = "credits";
    static final String COL_NOTE = "note";

    public CourseDatabaseHelper(Context context) {
        super(context, NOM_BASE, null, VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL("CREATE TABLE " + TABLE + " ("
                + COL_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, "
                + COL_NOM + " TEXT NOT NULL, "
                + COL_CREDITS + " INTEGER NOT NULL, "
                + COL_NOTE + " REAL NOT NULL)");
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int ancienneVersion, int nouvelleVersion) {
        // Version 1 du carnet : pas de migration pour l'instant
        db.execSQL("DROP TABLE IF EXISTS " + TABLE);
        onCreate(db);
    }

    /** Enregistre un nouveau cours. */
    public void ajouterCours(String nom, int credits, double note) {
        ContentValues valeurs = new ContentValues();
        valeurs.put(COL_NOM, nom);
        valeurs.put(COL_CREDITS, credits);
        valeurs.put(COL_NOTE, note);
        getWritableDatabase().insert(TABLE, null, valeurs);
    }

    /** Renvoie tous les cours, dans l'ordre d'ajout. */
    public List<Course> lireTousLesCours() {
        List<Course> cours = new ArrayList<>();
        try (Cursor curseur = getReadableDatabase().query(
                TABLE, null, null, null, null, null, COL_ID + " ASC")) {
            while (curseur.moveToNext()) {
                cours.add(new Course(
                        curseur.getLong(curseur.getColumnIndexOrThrow(COL_ID)),
                        curseur.getString(curseur.getColumnIndexOrThrow(COL_NOM)),
                        curseur.getInt(curseur.getColumnIndexOrThrow(COL_CREDITS)),
                        curseur.getDouble(curseur.getColumnIndexOrThrow(COL_NOTE))));
            }
        }
        return cours;
    }

    /** Supprime le cours dont l'identifiant est donné. */
    public void supprimerCours(long id) {
        getWritableDatabase().delete(TABLE, COL_ID + " = ?", new String[]{String.valueOf(id)});
    }
}
