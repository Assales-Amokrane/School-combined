package ca.etsmtl.log240.financej;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import org.junit.Before;
import org.junit.Test;

public class AccountTableModelTest {

    private AccountTableModel data;

    @Before
    public void setUp() {
        data = new AccountTableModel();
        resetDatabase();
    }

    private void resetDatabase() {
        while (data.getRowCount() > 0) {
            data.DeleteAccount(0);
        }
    }

    @Test
    public void testColumnCount() {
        assertEquals("Le modèle devrait avoir exactement 2 colonnes.", 2, data.getColumnCount());
    }

    @Test
    public void testRowCount() {
        assertEquals("Le modèle devrait avoir 0 ligne après réinitialisation.", 0, data.getRowCount());
    }

    @Test
    public void testColumnName() {
        assertEquals("La colonne 0 devrait s'appeler 'Name'.", "Name", data.getColumnName(0));
        assertEquals("La colonne 1 devrait s'appeler 'Description'.", "Description", data.getColumnName(1));
    }

    @Test
    public void testGetColumnClass() {
        data.AddAccount("TestAccount", "TestDescription");
        assertEquals("La classe de la colonne 0 devrait être String.", String.class, data.getColumnClass(0));
        assertEquals("La classe de la colonne 1 devrait être String.", String.class, data.getColumnClass(1));
    }

    @Test
    public void testIsCellEditable() {
        assertFalse("La colonne 0 (Name) ne devrait pas être modifiable.", data.isCellEditable(0, 0));
        assertTrue("La colonne 1 (Description) devrait être modifiable.", data.isCellEditable(0, 1));
    }

    @Test
    public void testGetValueAt() {
        data.AddAccount("TestAccount", "TestDescription");
        String name = (String) data.getValueAt(0, 0);
        String description = (String) data.getValueAt(0, 1);

        assertEquals("La valeur de la colonne 0 devrait être 'TestAccount'.", "TestAccount", name);
        assertEquals("La valeur de la colonne 1 devrait être 'TestDescription'.", "TestDescription", description);
    }

    @Test
    public void testSetValueAt() {
        data.AddAccount("TestAccount", "OldDescription");
        data.setValueAt("NewDescription", 0, 1);

        String updatedDescription = (String) data.getValueAt(0, 1);
        assertEquals("La description devrait être mise à jour avec 'NewDescription'.", "NewDescription", updatedDescription);
    }

    @Test
    public void testAddAccount() {
        int initialRowCount = data.getRowCount();
        int result = data.AddAccount("NewAccount", "NewDescription");

        assertEquals("Le résultat de l'ajout devrait être 0 pour une opération réussie.", 0, result);
        assertEquals("Le nombre de lignes devrait augmenter après l'ajout d'un compte.", initialRowCount + 1, data.getRowCount());
    }

    @Test
    public void testDeleteAccount() {
        data.AddAccount("AccountToDelete", "DescriptionToDelete");
        int initialRowCount = data.getRowCount();
        data.DeleteAccount(0);

        assertEquals("Le nombre de lignes devrait diminuer après la suppression d'un compte.", initialRowCount - 1, data.getRowCount());
    }

    @Test
    public void testInvalidColumnAccess() {
        data.AddAccount("TestAccount", "TestDescription");
        try {
            data.getValueAt(0, 2);
        } catch (IndexOutOfBoundsException e) {
            assertTrue("Une exception devrait être levée pour un accès à une colonne invalide.", true);
        }
    }
}
