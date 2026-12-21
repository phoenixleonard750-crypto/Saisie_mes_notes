package com.example.saisie_mes_notes.viewmodels;

import android.app.Application;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;

import com.example.saisie_mes_notes.data.CourseDatabaseHelper;
import com.example.saisie_mes_notes.models.Course;
import com.example.saisie_mes_notes.models.GradeCalculator;

import java.util.List;

/**
 * Lien entre la base et les écrans : garde la liste des cours et la moyenne,
 * et les met à jour après chaque ajout ou suppression.
 * Ce ViewModel ne connaît aucune vue : il ne fait jamais de findViewById.
 */
public class CourseViewModel extends AndroidViewModel {

    private final CourseDatabaseHelper base;
    private final MutableLiveData<List<Course>> cours = new MutableLiveData<>();
    private final MutableLiveData<Double> moyenne = new MutableLiveData<>();

    public CourseViewModel(@NonNull Application application) {
        super(application);
        base = new CourseDatabaseHelper(application);
    }

    /** Liste des cours, observée par l'écran principal. */
    public LiveData<List<Course>> getCours() {
        return cours;
    }

    /** Moyenne pondérée, NaN s'il n'y a aucun cours. */
    public LiveData<Double> getMoyenne() {
        return moyenne;
    }

    /** Relit la base et met à jour la liste et la moyenne. */
    public void charger() {
        List<Course> liste = base.lireTousLesCours();
        cours.setValue(liste);
        moyenne.setValue(GradeCalculator.moyennePonderee(liste));
    }

    /** Ajoute un cours déjà validé par l'écran, puis recharge. */
    public void ajouter(String nom, int credits, double note) {
        base.ajouterCours(nom, credits, note);
        charger();
    }

    /** Supprime un cours, puis recharge. */
    public void supprimer(long id) {
        base.supprimerCours(id);
        charger();
    }

    @Override
    protected void onCleared() {
        base.close();
    }
}
