package ca.etsmtl.log240.financej;

import org.uispec4j.Table;
import org.uispec4j.Trigger;
import org.uispec4j.Window;
import org.uispec4j.interception.WindowHandler;
import org.uispec4j.interception.WindowInterceptor;


public class LedgerTests extends FinancejAbstractTest{
    private Table ledgerTable;

    protected void setUp() throws Exception {
        super.setUp();
        try {
            WindowInterceptor.init(categoriesButton.triggerClick()).process(new WindowHandler() {
                public Trigger process(Window window) {
                    window.findSwingComponent(textfield, "name").setText(TestVariables.CATEGORY_NAME_VALID);
                    window.findSwingComponent(textfield, "description").setText(TestVariables.CATEGORY_DESCRIPTION_VALID);
                    window.findSwingComponent(textfield, "budget").setText(TestVariables.CATEGORY_BUDGET_VALID);
                    window.getButton("add_category_button").click();
                    return window.getButton("close_button").triggerClick();
                }
            }).run();
            WindowInterceptor.init(accountsButton.triggerClick()).process(new WindowHandler() {
                public Trigger process(Window window) {
                    window.getTextBox("name_textfield").setText(TestVariables.ACCOUNT_NAME_VALID);
                    window.getTextBox("description_field").setText(TestVariables.ACCOUNT_DESCRIPTION_VALID);
                    window.getButton("add_account").click();
                    return window.getButton("close").triggerClick();
                }
            }).run();
        } catch (Exception e) {
            System.out.println("already done");
        }
    }

    public int fixtureDeleteBefore(Window window, int initialRowCount) {
        while (initialRowCount > 0) {
            initialRowCount--;
            ledgerTable.selectRow(0);
            window.getButton("delete_button").click();
        }
        return initialRowCount;
    }    

    /* --  Valid Data Tests -- */

    public void testValidLedgerEntry() throws Exception {
        WindowInterceptor.init(ledgerButton.triggerClick()).process(new WindowHandler() {
            public Trigger process(Window window) {
                ledgerTable = window.getTable();
                int initialRowCount = fixtureDeleteBefore(window, ledgerTable.getRowCount());
                window.findSwingComponent(textfield, "payee").setText(TestVariables.PAYEE_VALID);
                window.findSwingComponent(textfield, "description").setText(TestVariables.DESCRIPTION_VALID);
                window.findSwingComponent(textfield, "date").setText(TestVariables.DATE_VALID);
                window.findSwingComponent(textfield, "amount").setText(TestVariables.AMOUNT_VALID);
                window.getButton("add_ledger_button").click();
                assertEquals(ledgerTable.getRowCount(), initialRowCount + 1);

                return window.getButton("close_button").triggerClick();
            }
        }).run();
    }

    public void testValidNegativeAmount() throws Exception {
        WindowInterceptor.init(ledgerButton.triggerClick()).process(new WindowHandler() {
            public Trigger process(Window window) {
                ledgerTable = window.getTable();
                int initialRowCount = fixtureDeleteBefore(window, ledgerTable.getRowCount());
                window.findSwingComponent(textfield, "payee").setText(TestVariables.PAYEE_VALID);
                window.findSwingComponent(textfield, "description").setText(TestVariables.DESCRIPTION_VALID);
                window.findSwingComponent(textfield, "date").setText(TestVariables.DATE_VALID);
                window.findSwingComponent(textfield, "amount").setText(TestVariables.AMOUNT_NEGATIVE);
                window.getButton("add_ledger_button").click();
                assertEquals(ledgerTable.getRowCount(), initialRowCount + 1);
    
                return window.getButton("close_button").triggerClick();
            }
        }).run();
    }
    

    /* -- Date Validation Tests -- */

    public void testEmptyDate() throws Exception {
        WindowInterceptor.init(ledgerButton.triggerClick()).process(new WindowHandler() {
            public Trigger process(Window window) {
                ledgerTable = window.getTable();
                int initialRowCount = fixtureDeleteBefore(window, ledgerTable.getRowCount());
                window.findSwingComponent(textfield, "payee").setText(TestVariables.PAYEE_VALID);
                window.findSwingComponent(textfield, "description").setText(TestVariables.DESCRIPTION_VALID);
                window.findSwingComponent(textfield, "date").setText(TestVariables.DATE_EMPTY); // Empty date
                window.findSwingComponent(textfield, "amount").setText(TestVariables.AMOUNT_VALID);
                window.getButton("add_ledger_button").click();
                
                // Assert that the row count does not change due to validation failure
                assertEquals(ledgerTable.getRowCount(), initialRowCount);

                return window.getButton("close_button").triggerClick();
            }
        }).run();
    }

    public void testInvalidDateFormat() throws Exception {
        WindowInterceptor.init(ledgerButton.triggerClick()).process(new WindowHandler() {
            public Trigger process(Window window) {
                ledgerTable = window.getTable();
                int initialRowCount = fixtureDeleteBefore(window, ledgerTable.getRowCount());
                window.findSwingComponent(textfield, "payee").setText(TestVariables.PAYEE_VALID);
                window.findSwingComponent(textfield, "description").setText(TestVariables.DESCRIPTION_VALID);
                window.findSwingComponent(textfield, "date").setText(TestVariables.DATE_INVALID_FORMAT); // Invalid format
                window.findSwingComponent(textfield, "amount").setText(TestVariables.AMOUNT_VALID);
                window.getButton("add_ledger_button").click();

                // Assert that the row count does not change due to validation failure
                assertEquals(ledgerTable.getRowCount(), initialRowCount);

                return window.getButton("close_button").triggerClick();
            }
        }).run();
    }

    public void testNonExistentDate() throws Exception {
        WindowInterceptor.init(ledgerButton.triggerClick()).process(new WindowHandler() {
            public Trigger process(Window window) {
                ledgerTable = window.getTable();
                int initialRowCount = fixtureDeleteBefore(window, ledgerTable.getRowCount());
                window.findSwingComponent(textfield, "payee").setText(TestVariables.PAYEE_VALID);
                window.findSwingComponent(textfield, "description").setText(TestVariables.DESCRIPTION_VALID);
                window.findSwingComponent(textfield, "date").setText(TestVariables.DATE_NON_EXISTENT); // Non-existent date
                window.findSwingComponent(textfield, "amount").setText(TestVariables.AMOUNT_VALID);
                window.getButton("add_ledger_button").click();

                // Assert that the row count does not change due to validation failure
                assertEquals(ledgerTable.getRowCount(), initialRowCount);

                return window.getButton("close_button").triggerClick();
            }
        }).run();
    }

    public void testOutOfRangeDate() throws Exception {
        WindowInterceptor.init(ledgerButton.triggerClick()).process(new WindowHandler() {
            public Trigger process(Window window) {
                ledgerTable = window.getTable();
                int initialRowCount = fixtureDeleteBefore(window, ledgerTable.getRowCount());
                window.findSwingComponent(textfield, "payee").setText(TestVariables.PAYEE_VALID);
                window.findSwingComponent(textfield, "description").setText(TestVariables.DESCRIPTION_VALID);
                window.findSwingComponent(textfield, "date").setText(TestVariables.DATE_OUT_OF_RANGE); // Out-of-range date
                window.findSwingComponent(textfield, "amount").setText(TestVariables.AMOUNT_VALID);
                window.getButton("add_ledger_button").click();

                // Assert that the row count does not change due to validation failure
                assertEquals(ledgerTable.getRowCount(), initialRowCount);

                return window.getButton("close_button").triggerClick();
            }
        }).run();
    }


    /* Payee Validation Tests */

    public void testEmptyPayee() throws Exception {
        WindowInterceptor.init(ledgerButton.triggerClick()).process(new WindowHandler() {
            public Trigger process(Window window) {
                ledgerTable = window.getTable();
                int initialRowCount = fixtureDeleteBefore(window, ledgerTable.getRowCount());
                window.findSwingComponent(textfield, "payee").setText(TestVariables.PAYEE_EMPTY); // Empty payee
                window.findSwingComponent(textfield, "description").setText(TestVariables.DESCRIPTION_VALID);
                window.findSwingComponent(textfield, "date").setText(TestVariables.DATE_VALID);
                window.findSwingComponent(textfield, "amount").setText(TestVariables.AMOUNT_VALID);
                window.getButton("add_ledger_button").click();
                
                // Assert that the row count does not change due to validation failure
                assertEquals(ledgerTable.getRowCount(), initialRowCount);

                return window.getButton("close_button").triggerClick();
            }
        }).run();
    }

    public void testShortPayee() throws Exception {
        WindowInterceptor.init(ledgerButton.triggerClick()).process(new WindowHandler() {
            public Trigger process(Window window) {
                ledgerTable = window.getTable();
                int initialRowCount = fixtureDeleteBefore(window, ledgerTable.getRowCount());
                window.findSwingComponent(textfield, "payee").setText(TestVariables.PAYEE_TOO_SHORT); // Short payee (less than 2 characters)
                window.findSwingComponent(textfield, "description").setText(TestVariables.DESCRIPTION_VALID);
                window.findSwingComponent(textfield, "date").setText(TestVariables.DATE_VALID);
                window.findSwingComponent(textfield, "amount").setText(TestVariables.AMOUNT_VALID);
                window.getButton("add_ledger_button").click();

                // Assert that the row count does not change due to validation failure
                assertEquals(ledgerTable.getRowCount(), initialRowCount);

                return window.getButton("close_button").triggerClick();
            }
        }).run();
    }

    public void testLongPayee() throws Exception {
        WindowInterceptor.init(ledgerButton.triggerClick()).process(new WindowHandler() {
            public Trigger process(Window window) {
                ledgerTable = window.getTable();
                int initialRowCount = fixtureDeleteBefore(window, ledgerTable.getRowCount());
                window.findSwingComponent(textfield, "payee").setText(TestVariables.PAYEE_TOO_LONG); // Long payee (more than 50 characters)
                window.findSwingComponent(textfield, "description").setText(TestVariables.DESCRIPTION_VALID);
                window.findSwingComponent(textfield, "date").setText(TestVariables.DATE_VALID);
                window.findSwingComponent(textfield, "amount").setText(TestVariables.AMOUNT_VALID);
                window.getButton("add_ledger_button").click();

                // Assert that the row count does not change due to validation failure
                assertEquals(ledgerTable.getRowCount(), initialRowCount);

                return window.getButton("close_button").triggerClick();
            }
        }).run();
    }

    public void testPayeeWithSymbols() throws Exception {
        WindowInterceptor.init(ledgerButton.triggerClick()).process(new WindowHandler() {
            public Trigger process(Window window) {
                ledgerTable = window.getTable();
                int initialRowCount = fixtureDeleteBefore(window, ledgerTable.getRowCount());
                window.findSwingComponent(textfield, "payee").setText(TestVariables.PAYEE_WITH_SYMBOL); // Payee with symbols (e.g., John@Doe)
                window.findSwingComponent(textfield, "description").setText(TestVariables.DESCRIPTION_VALID);
                window.findSwingComponent(textfield, "date").setText(TestVariables.DATE_VALID);
                window.findSwingComponent(textfield, "amount").setText(TestVariables.AMOUNT_VALID);
                window.getButton("add_ledger_button").click();

                // Assert that the row count does not change due to validation failure
                assertEquals(ledgerTable.getRowCount(), initialRowCount);

                return window.getButton("close_button").triggerClick();
            }
        }).run();
    }

    
    /* Description Validation Tests */

    public void TestEmptyDescription() throws Exception {
        WindowInterceptor.init(ledgerButton.triggerClick()).process(new WindowHandler() {
            public Trigger process(Window window) {
                ledgerTable = window.getTable();
                int initialRowCount = fixtureDeleteBefore(window, ledgerTable.getRowCount());
                window.findSwingComponent(textfield, "payee").setText(TestVariables.PAYEE_VALID);
                window.findSwingComponent(textfield, "description").setText(TestVariables.DESCRIPTION_EMPTY); // Empty description
                window.findSwingComponent(textfield, "date").setText(TestVariables.DATE_VALID);
                window.findSwingComponent(textfield, "amount").setText(TestVariables.AMOUNT_VALID);
                window.getButton("add_ledger_button").click();
                
                // Assert that the row count does not change due to validation failure
                assertEquals(ledgerTable.getRowCount(), initialRowCount);

                return window.getButton("close_button").triggerClick();
            }
        }).run();
    }

    public void TestShortDescription() throws Exception {
        WindowInterceptor.init(ledgerButton.triggerClick()).process(new WindowHandler() {
            public Trigger process(Window window) {
                ledgerTable = window.getTable();
                int initialRowCount = fixtureDeleteBefore(window, ledgerTable.getRowCount());
                window.findSwingComponent(textfield, "payee").setText(TestVariables.PAYEE_VALID);
                window.findSwingComponent(textfield, "description").setText(TestVariables.DESCRIPTION_TOO_SHORT); // Short description (less than 2 characters)
                window.findSwingComponent(textfield, "date").setText(TestVariables.DATE_VALID);
                window.findSwingComponent(textfield, "amount").setText(TestVariables.AMOUNT_VALID);
                window.getButton("add_ledger_button").click();

                // Assert that the row count does not change due to validation failure
                assertEquals(ledgerTable.getRowCount(), initialRowCount);

                return window.getButton("close_button").triggerClick();
            }
        }).run();
    }

    public void TestLongDescription() throws Exception {
        WindowInterceptor.init(ledgerButton.triggerClick()).process(new WindowHandler() {
            public Trigger process(Window window) {
                ledgerTable = window.getTable();
                int initialRowCount = fixtureDeleteBefore(window, ledgerTable.getRowCount());
                window.findSwingComponent(textfield, "payee").setText(TestVariables.PAYEE_VALID);
                window.findSwingComponent(textfield, "description").setText(TestVariables.DESCRIPTION_TOO_LONG); // Long description (more than 250 characters)
                window.findSwingComponent(textfield, "date").setText(TestVariables.DATE_VALID);
                window.findSwingComponent(textfield, "amount").setText(TestVariables.AMOUNT_VALID);
                window.getButton("add_ledger_button").click();

                // Assert that the row count does not change due to validation failure
                assertEquals(ledgerTable.getRowCount(), initialRowCount);

                return window.getButton("close_button").triggerClick();
            }
        }).run();
    }

    /* Amount Validation Tests */

    public void TestEmptyAmount() throws Exception {
        WindowInterceptor.init(ledgerButton.triggerClick()).process(new WindowHandler() {
            public Trigger process(Window window) {
                ledgerTable = window.getTable();
                int initialRowCount = fixtureDeleteBefore(window, ledgerTable.getRowCount());
                window.findSwingComponent(textfield, "payee").setText(TestVariables.PAYEE_VALID);
                window.findSwingComponent(textfield, "description").setText(TestVariables.DESCRIPTION_VALID);
                window.findSwingComponent(textfield, "date").setText(TestVariables.DATE_VALID);
                window.findSwingComponent(textfield, "amount").setText(TestVariables.AMOUNT_EMPTY); // Empty amount
                window.getButton("add_ledger_button").click();
                
                // Assert that the row count does not change due to validation failure
                assertEquals(ledgerTable.getRowCount(), initialRowCount);

                return window.getButton("close_button").triggerClick();
            }
        }).run();
    }

    public void TestAmountWithLetters() throws Exception {
        WindowInterceptor.init(ledgerButton.triggerClick()).process(new WindowHandler() {
            public Trigger process(Window window) {
                ledgerTable = window.getTable();
                int initialRowCount = fixtureDeleteBefore(window, ledgerTable.getRowCount());
                window.findSwingComponent(textfield, "payee").setText(TestVariables.PAYEE_VALID);
                window.findSwingComponent(textfield, "description").setText(TestVariables.DESCRIPTION_VALID);
                window.findSwingComponent(textfield, "date").setText(TestVariables.DATE_VALID);
                window.findSwingComponent(textfield, "amount").setText(TestVariables.AMOUNT_WITH_LETTERS); // Amount containing letters
                window.getButton("add_ledger_button").click();

                // Assert that the row count does not change due to validation failure
                assertEquals(ledgerTable.getRowCount(), initialRowCount);

                return window.getButton("close_button").triggerClick();
            }
        }).run();
    }

    public void TestAmountWithInvalidSymbols() throws Exception {
        WindowInterceptor.init(ledgerButton.triggerClick()).process(new WindowHandler() {
            public Trigger process(Window window) {
                ledgerTable = window.getTable();
                int initialRowCount = fixtureDeleteBefore(window, ledgerTable.getRowCount());
                window.findSwingComponent(textfield, "payee").setText(TestVariables.PAYEE_VALID);
                window.findSwingComponent(textfield, "description").setText(TestVariables.DESCRIPTION_VALID);
                window.findSwingComponent(textfield, "date").setText(TestVariables.DATE_VALID);
                window.findSwingComponent(textfield, "amount").setText(TestVariables.AMOUNT_WITH_SYMBOLS); // Amount containing invalid symbols
                window.getButton("add_ledger_button").click();

                // Assert that the row count does not change due to validation failure
                assertEquals(ledgerTable.getRowCount(), initialRowCount);

                return window.getButton("close_button").triggerClick();
            }
        }).run();
    }

    public void TestAmountValidFormat() throws Exception {
        WindowInterceptor.init(ledgerButton.triggerClick()).process(new WindowHandler() {
            public Trigger process(Window window) {
                ledgerTable = window.getTable();
                int initialRowCount = fixtureDeleteBefore(window, ledgerTable.getRowCount());
                window.findSwingComponent(textfield, "payee").setText(TestVariables.PAYEE_VALID);
                window.findSwingComponent(textfield, "description").setText(TestVariables.DESCRIPTION_VALID);
                window.findSwingComponent(textfield, "date").setText(TestVariables.DATE_VALID);
                window.findSwingComponent(textfield, "amount").setText(TestVariables.AMOUNT_VALID); // Amount in valid format
                window.getButton("add_ledger_button").click();
                
                // Assert that the row count increases by 1 due to successful addition
                assertEquals(ledgerTable.getRowCount(), initialRowCount + 1);

                return window.getButton("close_button").triggerClick();
            }
        }).run();
    }

    /* Account Association Tests */
    /*
    public void TestLedgerEntryWithoutAccount() throws Exception {
        WindowInterceptor.init(ledgerButton.triggerClick()).process(new WindowHandler() {
            public Trigger process(Window window) {
                ledgerTable = window.getTable();
                int initialRowCount = fixtureDeleteBefore(window, ledgerTable.getRowCount());
                window.findSwingComponent(textfield, "payee").setText(TestVariables.PAYEE_VALID);
                window.findSwingComponent(textfield, "description").setText(TestVariables.DESCRIPTION_VALID);
                window.findSwingComponent(textfield, "date").setText(TestVariables.DATE_VALID);
                window.findSwingComponent(textfield, "amount").setText(TestVariables.AMOUNT_VALID);

                // Leave account field unselected or set it to an empty value
                window.findSwingComponent(combobox, "account_dropdown").clearSelection();
                window.getButton("add_ledger_button").click();

                // Assert that the row count does not change due to missing account
                assertEquals(ledgerTable.getRowCount(), initialRowCount);

                return window.getButton("close_button").triggerClick();
            }
        }).run();
    }
    */

    /*
    public void TestLedgerEntryWithInvalidAccount() throws Exception {
        WindowInterceptor.init(ledgerButton.triggerClick()).process(new WindowHandler() {
            public Trigger process(Window window) {
                ledgerTable = window.getTable();
                int initialRowCount = fixtureDeleteBefore(window, ledgerTable.getRowCount());
                window.findSwingComponent(textfield, "payee").setText(TestVariables.PAYEE_VALID);
                window.findSwingComponent(textfield, "description").setText(TestVariables.DESCRIPTION_VALID);
                window.findSwingComponent(textfield, "date").setText(TestVariables.DATE_VALID);
                window.findSwingComponent(textfield, "amount").setText(TestVariables.AMOUNT_VALID);

                // Set account to an invalid value
                window.findSwingComponent(combobox, "account_dropdown").selectItem(TestVariables.ACCOUNT_NAME_NOT_EXIST);
                window.getButton("add_ledger_button").click();

                // Assert that the row count does not change due to invalid account
                assertEquals(ledgerTable.getRowCount(), initialRowCount);

                return window.getButton("close_button").triggerClick();
            }
        }).run();
    }
    */
    
    /* Category Association Tests */
    /*
    public void TestLedgerEntryWithoutCategory() throws Exception {
        WindowInterceptor.init(ledgerButton.triggerClick()).process(new WindowHandler() {
            public Trigger process(Window window) {
                ledgerTable = window.getTable();
                int initialRowCount = fixtureDeleteBefore(window, ledgerTable.getRowCount());
                window.findSwingComponent(textfield, "payee").setText(TestVariables.PAYEE_VALID);
                window.findSwingComponent(textfield, "description").setText(TestVariables.DESCRIPTION_VALID);
                window.findSwingComponent(textfield, "date").setText(TestVariables.DATE_VALID);
                window.findSwingComponent(textfield, "amount").setText(TestVariables.AMOUNT_VALID);

                // Leave category field unselected or set it to an empty value
                window.findSwingComponent(combobox, "category_dropdown").clearSelection();
                window.getButton("add_ledger_button").click();

                // Assert that the row count does not change due to missing category
                assertEquals(ledgerTable.getRowCount(), initialRowCount);

                return window.getButton("close_button").triggerClick();
            }
        }).run();
    }
    */

    /*
    public void TestLedgerEntryWithInvalidCategory() throws Exception {
        WindowInterceptor.init(ledgerButton.triggerClick()).process(new WindowHandler() {
            public Trigger process(Window window) {
                ledgerTable = window.getTable();
                int initialRowCount = fixtureDeleteBefore(window, ledgerTable.getRowCount());
                window.findSwingComponent(textfield, "payee").setText(TestVariables.PAYEE_VALID);
                window.findSwingComponent(textfield, "description").setText(TestVariables.DESCRIPTION_VALID);
                window.findSwingComponent(textfield, "date").setText(TestVariables.DATE_VALID);
                window.findSwingComponent(textfield, "amount").setText(TestVariables.AMOUNT_VALID);

                // Set category to an invalid value
                window.findSwingComponent(combobox, "category_dropdown").selectItem(TestVariables.CATEGORY_NAME_NOT_EXIST);
                window.getButton("add_ledger_button").click();

                // Assert that the row count does not change due to invalid category
                assertEquals(ledgerTable.getRowCount(), initialRowCount);

                return window.getButton("close_button").triggerClick();
            }
        }).run();
    }
    */

    /* Deletion Tests */

    public void TestDeleteLedgerEntry() throws Exception {
        WindowInterceptor.init(ledgerButton.triggerClick()).process(new WindowHandler() {
            public Trigger process(Window window) {
                ledgerTable = window.getTable();
                int initialRowCount = fixtureDeleteBefore(window, ledgerTable.getRowCount());
                
                // Add a valid ledger entry
                window.findSwingComponent(textfield, "payee").setText(TestVariables.PAYEE_VALID);
                window.findSwingComponent(textfield, "description").setText(TestVariables.DESCRIPTION_VALID);
                window.findSwingComponent(textfield, "date").setText(TestVariables.DATE_VALID);
                window.findSwingComponent(textfield, "amount").setText(TestVariables.AMOUNT_VALID);
                window.getButton("add_ledger_button").click();
                
                assertEquals(ledgerTable.getRowCount(), initialRowCount + 1);

                // Delete the newly added ledger entry
                ledgerTable.selectRow(0);
                window.getButton("delete_button").click();

                // Assert that the row count returns to the initial state
                assertEquals(ledgerTable.getRowCount(), initialRowCount);

                return window.getButton("close_button").triggerClick();
            }
        }).run();
    }

    public void TestDeleteAllLedgerEntries() throws Exception {
        WindowInterceptor.init(ledgerButton.triggerClick()).process(new WindowHandler() {
            public Trigger process(Window window) {
                ledgerTable = window.getTable();
                int initialRowCount = fixtureDeleteBefore(window, ledgerTable.getRowCount());

                // Add multiple ledger entries
                for (int i = 0; i < 3; i++) {
                    window.findSwingComponent(textfield, "payee").setText(TestVariables.PAYEE_VALID);
                    window.findSwingComponent(textfield, "description").setText(TestVariables.DESCRIPTION_VALID);
                    window.findSwingComponent(textfield, "date").setText(TestVariables.DATE_VALID);
                    window.findSwingComponent(textfield, "amount").setText(TestVariables.AMOUNT_VALID);
                    window.getButton("add_ledger_button").click();
                }

                assertEquals(ledgerTable.getRowCount(), initialRowCount + 3);

                // Delete all entries one by one
                fixtureDeleteBefore(window, ledgerTable.getRowCount());

                // Assert all entries are deleted
                assertEquals(ledgerTable.getRowCount(), 0);

                return window.getButton("close_button").triggerClick();
            }
        }).run();
    }

    public void TestDeleteNonExistentEntry() throws Exception {
        WindowInterceptor.init(ledgerButton.triggerClick()).process(new WindowHandler() {
            public Trigger process(Window window) {
                ledgerTable = window.getTable();
                int initialRowCount = fixtureDeleteBefore(window, ledgerTable.getRowCount());

                // Attempt to delete without selecting a row
                window.getButton("delete_button").click();

                // Assert that the row count remains unchanged
                assertEquals(ledgerTable.getRowCount(), initialRowCount);

                return window.getButton("close_button").triggerClick();
            }
        }).run();
    }

    /* Edge Case Tests */

    public void TestLargeAmount() throws Exception {
        WindowInterceptor.init(ledgerButton.triggerClick()).process(new WindowHandler() {
            public Trigger process(Window window) {
                ledgerTable = window.getTable();
                int initialRowCount = fixtureDeleteBefore(window, ledgerTable.getRowCount());

                window.findSwingComponent(textfield, "payee").setText(TestVariables.PAYEE_VALID);
                window.findSwingComponent(textfield, "description").setText(TestVariables.DESCRIPTION_VALID);
                window.findSwingComponent(textfield, "date").setText(TestVariables.DATE_VALID);
                window.findSwingComponent(textfield, "amount").setText(TestVariables.AMOUNT_LARGE); // Large amount
                window.getButton("add_ledger_button").click();

                // Assert that the ledger entry is added successfully
                assertEquals(ledgerTable.getRowCount(), initialRowCount + 1);

                return window.getButton("close_button").triggerClick();
            }
        }).run();
    }

    public void TestZeroAmount() throws Exception {
        WindowInterceptor.init(ledgerButton.triggerClick()).process(new WindowHandler() {
            public Trigger process(Window window) {
                ledgerTable = window.getTable();
                int initialRowCount = fixtureDeleteBefore(window, ledgerTable.getRowCount());

                window.findSwingComponent(textfield, "payee").setText(TestVariables.PAYEE_VALID);
                window.findSwingComponent(textfield, "description").setText(TestVariables.DESCRIPTION_VALID);
                window.findSwingComponent(textfield, "date").setText(TestVariables.DATE_VALID);
                window.findSwingComponent(textfield, "amount").setText(TestVariables.AMOUNT_ZERO); // Zero amount
                window.getButton("add_ledger_button").click();

                // Assert that the ledger entry is added successfully
                assertEquals(ledgerTable.getRowCount(), initialRowCount + 1);

                return window.getButton("close_button").triggerClick();
            }
        }).run();
    }

    public void TestMultipleLedgerEntries() throws Exception {
        WindowInterceptor.init(ledgerButton.triggerClick()).process(new WindowHandler() {
            public Trigger process(Window window) {
                ledgerTable = window.getTable();
                int initialRowCount = fixtureDeleteBefore(window, ledgerTable.getRowCount());

                // Add multiple ledger entries
                for (int i = 0; i < 5; i++) {
                    window.findSwingComponent(textfield, "payee").setText(TestVariables.PAYEE_VALID + i);
                    window.findSwingComponent(textfield, "description").setText(TestVariables.DESCRIPTION_VALID + i);
                    window.findSwingComponent(textfield, "date").setText(TestVariables.DATE_VALID);
                    window.findSwingComponent(textfield, "amount").setText(String.valueOf(100 + i)); // Varying amounts
                    window.getButton("add_ledger_button").click();
                }

                // Assert that all entries are added successfully
                assertEquals(ledgerTable.getRowCount(), initialRowCount + 5);

                return window.getButton("close_button").triggerClick();
            }
        }).run();
    }
}
