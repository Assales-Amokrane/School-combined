package ca.etsmtl.log240.financej;

import org.uispec4j.Table;
import org.uispec4j.Trigger;
import org.uispec4j.Window;
import org.uispec4j.interception.WindowHandler;
import org.uispec4j.interception.WindowInterceptor;

public class AccountTests extends FinancejAbstractTest {

    private Table accountsTable;

    public int fixtureDeleteBefore(Window window, int initialRowCount) {
        while (initialRowCount > 0) {
            initialRowCount--;
            accountsTable.selectRow(0);
            window.getButton("delete_button").click();
        }
        return initialRowCount;
    }

    public void testAddValidAccount() throws Exception {
        WindowInterceptor.init(accountsButton.triggerClick())
                .process(new WindowHandler() {
                    public Trigger process(Window window) {
                        accountsTable = window.getTable();
                        int initialRowCount = fixtureDeleteBefore(window, accountsTable.getRowCount());
                        window.getTextBox("name_textfield").setText(TestVariables.ACCOUNT_NAME_VALID);
                        window.getTextBox("description_field").setText(TestVariables.ACCOUNT_DESCRIPTION_VALID);
                        window.getButton("add_account").click();
                        assertEquals(accountsTable.getRowCount(), initialRowCount + 1);
                        return window.getButton("close").triggerClick();
                    }
                }).run();
    }

    public void testAddAccountWithEmptyName() throws Exception {
        WindowInterceptor.init(accountsButton.triggerClick())
                .process(new WindowHandler() {
                    public Trigger process(Window window) {
                        accountsTable = window.getTable();
                        int initialRowCount = fixtureDeleteBefore(window, accountsTable.getRowCount());
                        window.getTextBox("name_textfield").setText(TestVariables.ACCOUNT_NAME_EMPTY);
                        window.getTextBox("description_field").setText(TestVariables.ACCOUNT_DESCRIPTION_VALID);
                        window.getButton("add_account").click();
                        assertEquals(initialRowCount, accountsTable.getRowCount());
                        return window.getButton("close").triggerClick();
                    }
                }).run();
    }

    public void testAddAccountWithTooShortName() throws Exception {
        WindowInterceptor.init(accountsButton.triggerClick())
                .process(new WindowHandler() {
                    public Trigger process(Window window) {
                        accountsTable = window.getTable();
                        int initialRowCount = fixtureDeleteBefore(window, accountsTable.getRowCount());
                        window.getTextBox("name_textfield").setText(TestVariables.ACCOUNT_NAME_TOO_SHORT);
                        window.getTextBox("description_field").setText(TestVariables.ACCOUNT_DESCRIPTION_VALID);
                        window.getButton("add_account").click();
                        assertEquals(initialRowCount, accountsTable.getRowCount());
                        return window.getButton("close").triggerClick();
                    }
                }).run();
    }

    public void testAddAccountWithTooLongName() throws Exception {
        WindowInterceptor.init(accountsButton.triggerClick())
                .process(new WindowHandler() {
                    public Trigger process(Window window) {
                        accountsTable = window.getTable();
                        int initialRowCount = fixtureDeleteBefore(window, accountsTable.getRowCount());
                        window.getTextBox("name_textfield").setText(TestVariables.ACCOUNT_NAME_TOO_LONG);
                        window.getTextBox("description_field").setText(TestVariables.ACCOUNT_DESCRIPTION_VALID);
                        window.getButton("add_account").click();
                        assertEquals(initialRowCount, accountsTable.getRowCount());
                        return window.getButton("close").triggerClick();
                    }
                }).run();
    }

    public void testAddDuplicateAccountName() throws Exception {
        WindowInterceptor.init(accountsButton.triggerClick())
                .process(new WindowHandler() {
                    public Trigger process(Window window) {
                        accountsTable = window.getTable();
                        int initialRowCount = fixtureDeleteBefore(window, accountsTable.getRowCount());
                        window.getTextBox("name_textfield").setText(TestVariables.ACCOUNT_NAME_DUPLICATE);
                        window.getTextBox("description_field").setText(TestVariables.ACCOUNT_DESCRIPTION_VALID);
                        window.getButton("add_account").click();
                        window.getTextBox("name_textfield").setText(TestVariables.ACCOUNT_NAME_DUPLICATE);
                        window.getTextBox("description_field").setText(TestVariables.ACCOUNT_DESCRIPTION_VALID);
                        window.getButton("add_account").click();
                        assertEquals(initialRowCount + 1, accountsTable.getRowCount());
                        return window.getButton("close").triggerClick();
                    }
                }).run();
    }

    public void testAddAccountWithEmptyDescription() throws Exception {
        WindowInterceptor.init(accountsButton.triggerClick())
                .process(new WindowHandler() {
                    public Trigger process(Window window) {
                        accountsTable = window.getTable();
                        int initialRowCount = fixtureDeleteBefore(window, accountsTable.getRowCount());
                        window.getTextBox("name_textfield").setText(TestVariables.ACCOUNT_NAME_VALID);
                        window.getTextBox("description_field").setText(TestVariables.ACCOUNT_DESCRIPTION_EMPTY);
                        window.getButton("add_account").click();
                        assertEquals(initialRowCount, accountsTable.getRowCount());
                        return window.getButton("close").triggerClick();
                    }
                }).run();
    }

    public void testAddAccountWithTooShortDescription() throws Exception {
        WindowInterceptor.init(accountsButton.triggerClick())
                .process(new WindowHandler() {
                    public Trigger process(Window window) {
                        accountsTable = window.getTable();
                        int initialRowCount = fixtureDeleteBefore(window, accountsTable.getRowCount());
                        window.getTextBox("name_textfield").setText(TestVariables.ACCOUNT_NAME_VALID);
                        window.getTextBox("description_field").setText(TestVariables.ACCOUNT_DESCRIPTION_TOO_SHORT);
                        window.getButton("add_account").click();
                        assertEquals(initialRowCount, accountsTable.getRowCount());
                        return window.getButton("close").triggerClick();
                    }
                }).run();
    }

    public void testAddAccountWithTooLongDescription() throws Exception {
        WindowInterceptor.init(accountsButton.triggerClick())
                .process(new WindowHandler() {
                    public Trigger process(Window window) {
                        accountsTable = window.getTable();
                        int initialRowCount = fixtureDeleteBefore(window, accountsTable.getRowCount());
                        window.getTextBox("name_textfield").setText(TestVariables.ACCOUNT_NAME_VALID);
                        window.getTextBox("description_field").setText(TestVariables.ACCOUNT_DESCRIPTION_TOO_LONG);
                        window.getButton("add_account").click();
                        assertEquals(initialRowCount, accountsTable.getRowCount());
                        return window.getButton("close").triggerClick();
                    }
                }).run();
    }
}
