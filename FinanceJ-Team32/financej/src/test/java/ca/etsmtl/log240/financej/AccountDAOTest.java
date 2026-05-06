package ca.etsmtl.log240.financej;

import ca.etsmtl.log240.financej.*;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;
import static org.junit.Assert.assertFalse;

import org.junit.Before;
import org.junit.Test;

public class AccountDAOTest {

    private AccountDAO data;

    @Before
    public void setUp() {
        data = new AccountDAO();
        resetDatabase();
    }

    private void resetDatabase() {
        while (data.count("name") > 0) {
            data.delete(0);
        }
    }

    @Test
    public void testAddAccount() {
        int initialCount = data.count("name");
        boolean result = data.add("CompteTest", "DescriptionTest");
        assertTrue("La méthode AddAccount devrait retourner true lors de l'ajout d'un compte valide.", result);
        assertEquals("Le nombre d'entrées devrait augmenter de 1 après l'ajout d'un nouveau compte.",
                initialCount + 1, data.count("name"));
    }

    @Test
    public void testDeleteAccount() {
        data.add("CompteÀSupprimer", "DescriptionÀSupprimer");
        int initialCount = data.count("name");
        boolean result = data.delete(0);
        assertTrue("La méthode DeleteAccount devrait retourner true lors de la suppression d'un compte existant.", result);
        assertEquals("Le nombre d'entrées devrait diminuer de 1 après la suppression d'un compte.",
                initialCount - 1, data.count("name"));
    }

    @Test
    public void testAddMultipleAccounts() {
        data.add("Compte1", "Description1");
        data.add("Compte2", "Description2");
        data.add("Compte3", "Description3");

        assertEquals("Le nombre de comptes ajoutés devrait correspondre au nombre total dans la base de données.",
                3, data.count("name"));
    }

    @Test
    public void testDeleteNonexistentAccount() {
        int initialCount = data.count("name");
        boolean deleteResult = data.delete(5);
        assertFalse("La suppression d'un compte inexistant devrait retourner false.", deleteResult);
        assertEquals("Le nombre d'entrées devrait rester inchangé après une tentative de suppression d'un compte inexistant.",
                initialCount, data.count("name"));
    }

    @Test
    public void testUpdateDescriptionOnly() {
        data.add("CompteÀMettreAJour", "AncienneDescription");
        data.update("NouvelleDescription", 0, 1);

        String updatedDescription = (String) data.read(0, 1);
        assertEquals("La description devrait être mise à jour avec la nouvelle valeur.",
                "NouvelleDescription", updatedDescription);

        String accountName = (String) data.read(0, 0);
        assertEquals("Le nom du compte devrait rester inchangé après la mise à jour de la description.",
                "CompteÀMettreAJour", accountName);
    }

    @Test
    public void testAddDuplicateAccountName() {
        data.add("CompteEnDouble", "Description1");
        boolean addResult = data.add("CompteEnDouble", "Description2");
        assertFalse("L'ajout d'un compte avec un nom en double devrait retourner false.", addResult);

        assertEquals("Le nombre d'entrées devrait rester le même après une tentative d'ajout d'un compte en double.",
                1, data.count("name"));
    }

    @Test
    public void testReadInvalidRow() {
        data.add("CompteValide", "DescriptionValide");
        Object invalidRead = data.read(5, 0);

        assertTrue("La lecture d'une ligne inexistante devrait retourner une chaîne vide.",
                "".equals(invalidRead));
    }



}
