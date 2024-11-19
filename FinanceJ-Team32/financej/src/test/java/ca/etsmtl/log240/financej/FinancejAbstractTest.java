package ca.etsmtl.log240.financej;

import javax.swing.JButton;
import javax.swing.JPasswordField;
import javax.swing.JTextField;

import org.uispec4j.*;
import org.uispec4j.interception.MainClassAdapter;

public abstract class FinancejAbstractTest extends UISpecTestCase {

    protected Table ledgerTable;
    protected Button ledgerButton;
    protected Button categoriesButton;
    protected Button accountsButton;
    protected Button reportsButton;
    protected Button exitButton;

    protected Class<JTextField> textfield;

    static {
        UISpec4J.init();
    }

    protected void setUp() throws Exception {
        super.setUp();
        setAdapter(new MainClassAdapter(FinanceJ.class));
        Window window = getMainWindow();

        textfield = JTextField.class;

        ledgerTable = window.getTable();
        ledgerButton = window.getButton("Ledger");
        categoriesButton = window.getButton("Categories");
        accountsButton = window.getButton("Accounts");
        reportsButton = window.getButton("Reports");
        exitButton = window.getButton("Exit");
        UISpec4J.setWindowInterceptionTimeLimit(4206900);
    }
    protected void tearDown() throws Exception {
        exitButton.click();
        super.tearDown();
    }
}
