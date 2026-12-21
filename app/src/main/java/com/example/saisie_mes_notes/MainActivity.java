package com.example.saisie_mes_notes;

import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;

import com.example.saisie_mes_notes.models.Course;
import com.example.saisie_mes_notes.models.GradeCalculator;
import com.example.saisie_mes_notes.models.Mention;
import com.example.saisie_mes_notes.viewmodels.CourseViewModel;
import com.example.saisie_mes_notes.views.CourseAdapter;
import com.example.saisie_mes_notes.views.Formatage;
import com.google.android.material.floatingactionbutton.FloatingActionButton;

import java.util.List;

/** Écran 1 : liste des cours, moyenne, mention et suppression. */
public class MainActivity extends AppCompatActivity {

    private TextView mTextMoyenne;
    private TextView mTextMention;
    private ListView mListeCours;
    private TextView mTextListeVide;
    private TextView mTextAide;
    private FloatingActionButton mBoutonAjouter;

    private CourseAdapter mAdapter;
    private CourseViewModel mViewModel;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets barresSysteme = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(barresSysteme.left, barresSysteme.top, barresSysteme.right, barresSysteme.bottom);
            return insets;
        });
        init();
    }

    @Override
    protected void onResume() {
        super.onResume();
        // Au retour de l'écran d'ajout, on relit la base pour afficher le nouveau cours
        mViewModel.charger();
    }

    private void init() {
        mTextMoyenne = findViewById(R.id.texte_moyenne);
        mTextMention = findViewById(R.id.texte_mention);
        mListeCours = findViewById(R.id.liste_cours);
        mTextListeVide = findViewById(R.id.texte_liste_vide);
        mTextAide = findViewById(R.id.texte_aide);
        mBoutonAjouter = findViewById(R.id.bouton_ajouter);

        mAdapter = new CourseAdapter(this);
        mListeCours.setAdapter(mAdapter);

        mViewModel = new ViewModelProvider(this).get(CourseViewModel.class);
        ecouteursMain();
        observerDonnees();
    }

    private void ecouteursMain() {
        mBoutonAjouter.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(MainActivity.this, AddCourseActivity.class));
            }
        });

        // Appui long sur une ligne : on demande confirmation avant de supprimer
        mListeCours.setOnItemLongClickListener(new AdapterView.OnItemLongClickListener() {
            @Override
            public boolean onItemLongClick(AdapterView<?> parent, View view, int position, long id) {
                demanderSuppression(mAdapter.getItem(position));
                return true;
            }
        });
    }

    /** Dès que la liste ou la moyenne change dans le ViewModel, l'écran se met à jour. */
    private void observerDonnees() {
        mViewModel.getCours().observe(this, new Observer<List<Course>>() {
            @Override
            public void onChanged(List<Course> cours) {
                afficherCours(cours);
            }
        });

        mViewModel.getMoyenne().observe(this, new Observer<Double>() {
            @Override
            public void onChanged(Double moyenne) {
                afficherMoyenne(moyenne);
            }
        });
    }

    private void afficherCours(List<Course> cours) {
        mAdapter.remplacerCours(cours);
        boolean vide = cours.isEmpty();
        mListeCours.setVisibility(vide ? View.GONE : View.VISIBLE);
        mTextListeVide.setVisibility(vide ? View.VISIBLE : View.GONE);
        mTextAide.setVisibility(vide ? View.GONE : View.VISIBLE);
    }

    private void afficherMoyenne(double moyenne) {
        if (Double.isNaN(moyenne)) {
            // Aucun cours : la carte affiche « -- » et pas de mention
            mTextMoyenne.setText(getString(R.string.main_moyenne_vide));
            mTextMention.setVisibility(View.GONE);
            return;
        }
        mTextMoyenne.setText(getString(R.string.main_moyenne_format, Formatage.moyenne(moyenne)));
        mTextMention.setText(getString(R.string.main_mention_format,
                getString(libelleMention(GradeCalculator.mention(moyenne)))));
        mTextMention.setVisibility(View.VISIBLE);
    }

    /** Renvoie l'identifiant du texte de la mention, défini dans strings.xml. */
    private int libelleMention(Mention mention) {
        switch (mention) {
            case INSUFFISANT:
                return R.string.mention_insuffisant;
            case PASSABLE:
                return R.string.mention_passable;
            case ASSEZ_BIEN:
                return R.string.mention_assez_bien;
            case BIEN:
                return R.string.mention_bien;
            default:
                return R.string.mention_tres_bien;
        }
    }

    private void demanderSuppression(Course cours) {
        AlertDialog dialogue = new AlertDialog.Builder(this)
                .setTitle(R.string.dialog_suppression_titre)
                .setMessage(getString(R.string.dialog_suppression_message, cours.getNom()))
                .setPositiveButton(R.string.dialog_bouton_supprimer, new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {
                        mViewModel.supprimer(cours.getId());
                    }
                })
                .setNegativeButton(R.string.common_annuler, null)
                .create();
        dialogue.show();
        // Le bouton « Supprimer » est en rouge, comme sur la maquette
        dialogue.getButton(AlertDialog.BUTTON_POSITIVE)
                .setTextColor(ContextCompat.getColor(this, R.color.error));
    }
}
