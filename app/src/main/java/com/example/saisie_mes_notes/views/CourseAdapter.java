package com.example.saisie_mes_notes.views;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;

import com.example.saisie_mes_notes.R;
import com.example.saisie_mes_notes.models.Course;

import java.util.List;

/** Remplit chaque ligne de la liste avec un cours : nom, crédits et note. */
public class CourseAdapter extends ArrayAdapter<Course> {

    public CourseAdapter(Context context) {
        super(context, 0);
    }

    /** Remplace le contenu de la liste par les cours donnés. */
    public void remplacerCours(List<Course> cours) {
        clear();
        addAll(cours);
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        // On réutilise une ligne déjà créée quand c'est possible : la liste défile plus vite
        View ligne = convertView;
        if (ligne == null) {
            ligne = LayoutInflater.from(getContext()).inflate(R.layout.item_cours, parent, false);
        }

        Course cours = getItem(position);

        TextView nom = ligne.findViewById(R.id.texte_nom_cours);
        TextView credits = ligne.findViewById(R.id.texte_credits_cours);
        TextView note = ligne.findViewById(R.id.texte_note_cours);

        nom.setText(cours.getNom());
        credits.setText(getContext().getResources().getQuantityString(
                R.plurals.main_credits, cours.getCredits(), cours.getCredits()));
        note.setText(getContext().getString(
                R.string.main_note_format, Formatage.note(cours.getNote())));

        return ligne;
    }
}
