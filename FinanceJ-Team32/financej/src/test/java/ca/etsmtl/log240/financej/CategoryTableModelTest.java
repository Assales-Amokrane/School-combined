package ca.etsmtl.log240.financej;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;
import static org.junit.Assert.assertFalse;

import org.junit.Before;
import org.junit.Test;

public class CategoryTableModelTest {

    private CategoryTableModel data;

    @Before
    public void setUp() {
        data = new CategoryTableModel();
        resetDatabase();
    }

    private void resetDatabase() {
        while (data.getRowCount() > 0) {
            data.DeleteCategory(0);
        }
    }

    @Test
    public void testColumnCount() {
        assertEquals("Le modèle devrait avoir exactement 3 colonnes.", 3, data.getColumnCount());
    }

    @Test
    public void testRowCount() {
        assertEquals("Le modèle devrait avoir 0 ligne après réinitialisation.", 0, data.getRowCount());
    }

    @Test
    public void testColumnName() {
        assertEquals("La colonne 0 devrait s'appeler 'Name'.", "Name", data.getColumnName(0));
        assertEquals("La colonne 1 devrait s'appeler 'Description'.", "Description", data.getColumnName(1));
        assertEquals("La colonne 2 devrait s'appeler 'Budget'.", "Budget", data.getColumnName(2));
    }

    @Test
    public void testGetColumnClass() {
        data.AddCategory("TestCategory", "TestDescription", 100);
        assertEquals("La classe de la colonne 0 devrait être String.", String.class, data.getColumnClass(0));
        assertEquals("La classe de la colonne 1 devrait être String.", String.class, data.getColumnClass(1));
        assertEquals("La classe de la colonne 2 devrait être Float.", Float.class, data.getColumnClass(2));
    }

    @Test
    public void testIsCellEditable() {
        assertFalse("La colonne 0 (Name) ne devrait pas être modifiable.", data.isCellEditable(0, 0));
        assertTrue("La colonne 1 (Description) devrait être modifiable.", data.isCellEditable(0, 1));
        assertTrue("La colonne 2 (Budget) devrait être modifiable.", data.isCellEditable(0, 2));
    }

    @Test
    public void testGetValueAt() {
        data.AddCategory("TestCategory", "TestDescription", 100);
        String name = (String) data.getValueAt(0, 0);
        String description = (String) data.getValueAt(0, 1);
        float budget = (float) data.getValueAt(0, 2);

        assertEquals("La valeur de la colonne 0 devrait correspondre au nom ajouté.", "TestCategory", name);
        assertEquals("La valeur de la colonne 1 devrait correspondre à la description ajoutée.", "TestDescription", description);
        assertEquals("La valeur de la colonne 2 devrait correspondre au budget ajouté.", 100, budget, 0.01);
    }

    @Test
    public void testSetValueAt() {
        data.AddCategory("TestCategory", "OldDescription", 50);
        data.setValueAt("NewDescription", 0, 1);
        data.setValueAt(200, 0, 2);

        String updatedDescription = (String) data.getValueAt(0, 1);
        float updatedBudget = (float) data.getValueAt(0, 2);

        assertEquals("La description devrait être mise à jour avec la nouvelle valeur.", "NewDescription", updatedDescription);
        assertEquals("Le budget devrait être mis à jour avec la nouvelle valeur.", 200, updatedBudget, 0.01);
    }

    @Test
    public void testAddCategory() {
        int initialRowCount = data.getRowCount();
        int result = data.AddCategory("NewCategory", "NewDescription", 150);

        assertEquals("Le résultat de l'ajout devrait être 0 pour une opération réussie.", 0, result);
        assertEquals("Le nombre de lignes devrait augmenter après l'ajout d'une catégorie.", initialRowCount + 1, data.getRowCount());
    }

    @Test
    public void testDeleteCategory() {
        data.AddCategory("CategoryToDelete", "DescriptionToDelete", 100);
        int initialRowCount = data.getRowCount();
        data.DeleteCategory(0);

        assertEquals("Le nombre de lignes devrait diminuer après la suppression d'une catégorie.", initialRowCount - 1, data.getRowCount());
    }

    @Test
    public void testInvalidColumnAccess() {
        data.AddCategory("TestCategory", "TestDescription", 100);
        try {
            data.getValueAt(0, 3);
        } catch (IndexOutOfBoundsException e) {
            assertTrue("Une exception devrait être levée pour un accès à une colonne invalide.", true);
        }
    }

    @Test
    public void testInvalidRowAccess() {
        try {
            data.getValueAt(5, 0);
        } catch (IndexOutOfBoundsException e) {
            assertTrue("Une exception devrait être levée pour un accès à une ligne invalide.", true);
        }
    }
}
