package com.example.saisie_mes_notes.models;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import org.junit.Test;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/** Vérifie les règles de calcul et de saisie, sans lancer l'application. */
public class GradeCalculatorTest {

    @Test
    public void moyennePondereeCorrespondALaMaquette() {
        List<Course> cours = Arrays.asList(
                new Course(1, "Programmation mobile", 4, 15),
                new Course(2, "Base de données", 3, 12),
                new Course(3, "Algorithmique", 3, 9),
                new Course(4, "Anglais", 2, 17));
        // (15×4 + 12×3 + 9×3 + 17×2) / 12 = 157 / 12
        assertEquals(157.0 / 12, GradeCalculator.moyennePonderee(cours), 0.0001);
    }

    @Test
    public void moyenneSansCoursEstNaN() {
        assertTrue(Double.isNaN(GradeCalculator.moyennePonderee(Collections.<Course>emptyList())));
    }

    @Test
    public void mentionSuitLesSeuils() {
        assertEquals(Mention.INSUFFISANT, GradeCalculator.mention(9.99));
        assertEquals(Mention.PASSABLE, GradeCalculator.mention(10));
        assertEquals(Mention.ASSEZ_BIEN, GradeCalculator.mention(13.08));
        assertEquals(Mention.BIEN, GradeCalculator.mention(14));
        assertEquals(Mention.TRES_BIEN, GradeCalculator.mention(16));
    }

    @Test
    public void nomVideEstRefuse() {
        assertFalse(CourseValidator.nomValide("   "));
        assertTrue(CourseValidator.nomValide("Anglais"));
    }

    @Test
    public void creditsDoiventEtreStrictementPositifs() {
        assertFalse(CourseValidator.creditsValides(0));
        assertFalse(CourseValidator.creditsValides(-1));
        assertTrue(CourseValidator.creditsValides(3));
    }

    @Test
    public void noteDoitEtreEntreZeroEtVingt() {
        assertTrue(CourseValidator.noteValide(0));
        assertTrue(CourseValidator.noteValide(20));
        assertFalse(CourseValidator.noteValide(20.5));
        assertFalse(CourseValidator.noteValide(Double.NaN));
    }
}
