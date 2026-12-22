package com.example.saisie_mes_notes.views;

import android.os.Bundle;
import android.view.View;

import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;

import com.example.saisie_mes_notes.R;
import com.example.saisie_mes_notes.models.CourseValidator;
import com.example.saisie_mes_notes.viewmodels.CourseViewModel;
import com.google.android.material.appbar.MaterialToolbar;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;

/** Écran 2 : formulaire d'ajout d'un cours. */
public class AddCourseActivity extends AppCompatActivity {

    private MaterialToolbar mBarre;
    private TextInputLayout mConteneurNom;
    private TextInputLayout mConteneurCredits;
    private TextInputLayout mConteneurNote;
    private TextInputEditText mSaisieNom;
    private TextInputEditText mSaisieCredits;
    private TextInputEditText mSaisieNote;
    private MaterialButton mBoutonEnregistrer;
    private MaterialButton mBoutonAnnuler;

    private CourseViewModel mViewModel;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_course);
        mViewModel = new ViewModelProvider(this).get(CourseViewModel.class);
        init();
    }

    private void init() {
        mBarre = findViewById(R.id.barre_ajout);
        mConteneurNom = findViewById(R.id.conteneur_nom);
        mConteneurCredits = findViewById(R.id.conteneur_credits);
        mConteneurNote = findViewById(R.id.conteneur_note);
        mSaisieNom = findViewById(R.id.saisie_nom);
        mSaisieCredits = findViewById(R.id.saisie_credits);
        mSaisieNote = findViewById(R.id.saisie_note);
        mBoutonEnregistrer = findViewById(R.id.bouton_enregistrer);
        mBoutonAnnuler = findViewById(R.id.bouton_annuler);
        ecouteursAjout();
    }

    private void ecouteursAjout() {
        mBarre.setNavigationOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });

        mBoutonAnnuler.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });

        mBoutonEnregistrer.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                enregistrerCours();
            }
        });
    }

    /** Vérifie les trois saisies. Si tout est juste, enregistre le cours et revient à l'écran principal. */
    private void enregistrerCours() {
        // On efface les anciens messages d'erreur avant de vérifier
        mConteneurNom.setError(null);
        mConteneurCredits.setError(null);
        mConteneurNote.setError(null);

        String nom = mSaisieNom.getText().toString().trim();
        int credits = lireCredits(mSaisieCredits.getText().toString());
        double note = lireNote(mSaisieNote.getText().toString());

        boolean valide = true;

        if (!CourseValidator.nomValide(nom)) {
            mConteneurNom.setError(getString(R.string.add_erreur_nom));
            valide = false;
        }
        if (!CourseValidator.creditsValides(credits)) {
            mConteneurCredits.setError(getString(R.string.add_erreur_credits));
            valide = false;
        }
        if (!CourseValidator.noteValide(note)) {
            mConteneurNote.setError(getString(R.string.add_erreur_note));
            valide = false;
        }

        if (!valide) {
            return;
        }

        mViewModel.ajouter(nom, credits, note);
        finish();
    }

    /** Renvoie les crédits saisis, ou -1 si le texte n'est pas un entier. */
    private int lireCredits(String texte) {
        try {
            return Integer.parseInt(texte.trim());
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    /**
     * Renvoie la note saisie, ou NaN si le texte n'est pas un nombre.
     * Le clavier français met une virgule (14,5) : on la remplace par un point,
     * car Double.parseDouble n'accepte que le point.
     */
    private double lireNote(String texte) {
        try {
            return Double.parseDouble(texte.trim().replace(',', '.'));
        } catch (NumberFormatException e) {
            return Double.NaN;
        }
    }
}
