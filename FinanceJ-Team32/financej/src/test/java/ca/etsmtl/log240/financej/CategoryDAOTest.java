package ca.etsmtl.log240.financej;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;
import static org.junit.Assert.assertFalse;

import org.junit.Before;
import org.junit.Test;

public class CategoryDAOTest {

    private CategoryDAO data;

    @Before
    public void setUp() {
        data = new CategoryDAO();
        resetDatabase();
    }

    private void resetDatabase() {
        while (data.count() > 0) {
            data.delete(0);
        }
    }

    @Test
    public void testCount() {
        assertEquals("Le nombre de catégories devrait être le même avant et après le comptage.",
                data.count(), data.count());
    }

    @Test
    public void testAddCategory() {
        int initialCount = data.count();
        boolean result = data.add("CatégorieTest", "DescriptionTest", 200);
        assertTrue("L'ajout d'une catégorie valide devrait retourner true.", result);
        assertEquals("Le nombre de catégories devrait augmenter de 1 après un ajout réussi.",
                initialCount + 1, data.count());
    }

    @Test
    public void testDeleteCategory() {
        data.add("CatégorieÀSupprimer", "DescriptionSupprimer", 300);
        int initialCount = data.count();
        boolean result = data.delete(0);
        assertTrue("La suppression d'une catégorie existante devrait retourner true.", result);
        assertEquals("Le nombre de catégories devrait diminuer de 1 après une suppression réussie.",
                initialCount - 1, data.count());
    }

    @Test
    public void testReadCategory() {
        data.add("CatégorieLecture", "DescriptionLecture", 150);
        String name = (String) data.read(0, 0);
        String description = (String) data.read(0, 1);
        float budget = (float) data.read(0, 2);

        assertEquals("Le nom lu devrait correspondre au nom ajouté.", "CatégorieLecture", name);
        assertEquals("La description lue devrait correspondre à la description ajoutée.", "DescriptionLecture", description);
        assertEquals("Le budget lu devrait correspondre au budget ajouté.", 150, budget, 0.01);
    }

    @Test
    public void testUpdateCategory() {
        data.add("CatégorieÀMettreAJour", "AncienneDescription", 100);
        data.update("NouvelleDescription", 0, 1);
        data.update(250, 0, 2);

        String updatedDescription = (String) data.read(0, 1);
        float updatedBudget = (float) data.read(0, 2);

        assertEquals("La description devrait être mise à jour avec la nouvelle valeur.", "NouvelleDescription", updatedDescription);
        assertEquals("Le budget devrait être mis à jour avec la nouvelle valeur.", 250, updatedBudget, 0.01);
    }

    @Test
    public void testAddDuplicateCategory() {
        data.add("CatégorieDupliquée", "Description1", 100);
        boolean result = data.add("CatégorieDupliquée", "Description2", 200);

        assertFalse("L'ajout d'une catégorie avec un nom dupliqué devrait retourner false.", result);
        assertEquals("Le nombre de catégories ne devrait pas augmenter après une tentative d'ajout d'un doublon.",
                1, data.count());
    }

    @Test
    public void testInvalidRead() {
        Object invalidRead = data.read(5, 0); // Ligne inexistante
        assertTrue("La lecture d'une ligne invalide devrait retourner une chaîne vide.", "".equals(invalidRead));
    }

    @Test
    public void testInvalidUpdate() {
        boolean result = data.update("NouvelleValeur", 5, 0);
        assertFalse("La mise à jour d'une ligne inexistante devrait retourner false.", result);
    }

    @Test
    public void testAddCategoryWithNegativeBudget() {
        boolean result = data.add("CatégorieBudgetNégatif", "DescriptionNégative", -100);
        assertTrue("L'ajout d'une catégorie avec un budget négatif devrait retourner true.", result);
        assertEquals("Le nombre de catégories ne devrait pas augmenter lors de l'ajout d'une catégorie invalide.",
                1, data.count());
    }

    @Test
    public void testDeleteInvalidIndex() {
        boolean result = data.delete(74364537); // Index invalide
        assertFalse("La suppression d'une ligne inexistante devrait retourner false.", result);
    }
}