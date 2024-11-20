package ca.etsmtl.log240.financej;

import org.uispec4j.Table;
import org.uispec4j.Trigger;
import org.uispec4j.Window;
import org.uispec4j.interception.WindowHandler;
import org.uispec4j.interception.WindowInterceptor;


public class CategoryTests extends FinancejAbstractTest {
    private Table categoryTable;

    public int fixtureDeleteBefore(Window window, int initialRowCount) {
        while (initialRowCount > 0) {
            initialRowCount--;
            categoryTable.selectRow(0);
            window.getButton("delete_button").click();
        }
        return initialRowCount;
    }

    public void testAddValidCategory() throws Exception {
        WindowInterceptor.init(categoriesButton.triggerClick())
                .process(new WindowHandler() {
                    public Trigger process(Window window) {
                        categoryTable = window.getTable();
                        int initialRowCount = fixtureDeleteBefore(window, categoryTable.getRowCount());
                        window.findSwingComponent(textfield, "name").setText(TestVariables.CATEGORY_NAME_VALID);
                        window.findSwingComponent(textfield, "description").setText(TestVariables.DESCRIPTION_VALID);
                        window.findSwingComponent(textfield, "budget").setText(TestVariables.CATEGORY_BUDGET_VALID);
                        window.getButton("add_category_button").click();
                        assertEquals(categoryTable.getRowCount(), initialRowCount + 1);
                        return window.getButton("close_button").triggerClick();
                    }
                }).run();
    }

    public void testAddDuplicateCategoryName() throws Exception {
        WindowInterceptor.init(categoriesButton.triggerClick())
                .process(new WindowHandler() {
                    public Trigger process(Window window) {
                        categoryTable = window.getTable();
                        int initialRowCount = categoryTable.getRowCount();
                        window.findSwingComponent(textfield, "name").setText(TestVariables.CATEGORY_NAME_DUPLICATE);
                        window.findSwingComponent(textfield, "description").setText(TestVariables.DESCRIPTION_VALID);
                        window.findSwingComponent(textfield, "budget").setText(TestVariables.CATEGORY_BUDGET_VALID);
                        window.getButton("add_category_button").click();
                        assertEquals(categoryTable.getRowCount(), initialRowCount + 1);
                        categoryTable.selectRow(0);
                        window.getButton("delete_button").click();
                        assertEquals(initialRowCount, categoryTable.getRowCount());
                        return window.getButton("close_button").triggerClick();
                    }
                }).run();
    }

    public void testAddCategoryWithTooShortName() throws Exception {
        WindowInterceptor.init(categoriesButton.triggerClick())
                .process(new WindowHandler() {
                    public Trigger process(Window window) {
                        categoryTable = window.getTable();
                        int initialRowCount = fixtureDeleteBefore(window, categoryTable.getRowCount());
                        window.findSwingComponent(textfield, "name").setText(TestVariables.CATEGORY_NAME_TOO_SHORT);
                        window.findSwingComponent(textfield, "description").setText(TestVariables.DESCRIPTION_VALID);
                        window.findSwingComponent(textfield, "budget").setText(TestVariables.CATEGORY_BUDGET_VALID);
                        window.getButton("add_category_button").click();
                        assertEquals(initialRowCount, categoryTable.getRowCount());
                        return window.getButton("close_button").triggerClick();
                    }
                }).run();
    }

    public void testAddCategoryWithTooLongName() throws Exception {
        WindowInterceptor.init(categoriesButton.triggerClick())
                .process(new WindowHandler() {
                    public Trigger process(Window window) {
                        categoryTable = window.getTable();
                        int initialRowCount = fixtureDeleteBefore(window, categoryTable.getRowCount());
                        window.findSwingComponent(textfield, "name").setText(TestVariables.CATEGORY_NAME_TOO_LONG);
                        window.findSwingComponent(textfield, "description").setText(TestVariables.DESCRIPTION_VALID);
                        window.findSwingComponent(textfield, "budget").setText(TestVariables.CATEGORY_BUDGET_VALID);
                        window.getButton("add_category_button").click();
                        assertEquals(initialRowCount, categoryTable.getRowCount());
                        return window.getButton("close_button").triggerClick();
                    }
                }).run();
    }

    public void testAddCategoryWithEmptyDescription() throws Exception {
        WindowInterceptor.init(categoriesButton.triggerClick())
                .process(new WindowHandler() {
                    public Trigger process(Window window) {
                        categoryTable = window.getTable();
                        int initialRowCount = fixtureDeleteBefore(window, categoryTable.getRowCount());
                        window.findSwingComponent(textfield, "name").setText(TestVariables.CATEGORY_NAME_VALID);
                        window.findSwingComponent(textfield, "description").setText(TestVariables.DESCRIPTION_EMPTY);
                        window.findSwingComponent(textfield, "budget").setText(TestVariables.CATEGORY_BUDGET_VALID);
                        window.getButton("add_category_button").click();
                        assertEquals(initialRowCount, categoryTable.getRowCount());
                        return window.getButton("close_button").triggerClick();
                    }
                }).run();
    }

    public void testAddCategoryWithTooLongDescription() throws Exception {
        WindowInterceptor.init(categoriesButton.triggerClick())
                .process(new WindowHandler() {
                    public Trigger process(Window window) {
                        categoryTable = window.getTable();
                        int initialRowCount = fixtureDeleteBefore(window, categoryTable.getRowCount());
                        window.findSwingComponent(textfield, "name").setText(TestVariables.CATEGORY_NAME_VALID);
                        window.findSwingComponent(textfield, "description").setText(TestVariables.DESCRIPTION_TOO_LONG);
                        window.findSwingComponent(textfield, "budget").setText(TestVariables.CATEGORY_BUDGET_VALID);
                        window.getButton("add_category_button").click();
                        assertEquals(initialRowCount, categoryTable.getRowCount());
                        return window.getButton("close_button").triggerClick();
                    }
                }).run();
    }

    public void testAddCategoryWithEmptyBudget() throws Exception {
        WindowInterceptor.init(categoriesButton.triggerClick())
                .process(new WindowHandler() {
                    public Trigger process(Window window) {
                        categoryTable = window.getTable();
                        int initialRowCount = fixtureDeleteBefore(window, categoryTable.getRowCount());
                        window.findSwingComponent(textfield, "name").setText(TestVariables.CATEGORY_NAME_VALID);
                        window.findSwingComponent(textfield, "description").setText(TestVariables.DESCRIPTION_VALID);
                        window.findSwingComponent(textfield, "budget").setText(TestVariables.CATEGORY_BUDGET_EMPTY);
                        window.getButton("add_category_button").click();
                        assertEquals(initialRowCount, categoryTable.getRowCount());
                        return window.getButton("close_button").triggerClick();
                    }
                }).run();
    }

    public void testAddCategoryWithSpecialCharactersInBudget() throws Exception {
        WindowInterceptor.init(categoriesButton.triggerClick())
                .process(new WindowHandler() {
                    public Trigger process(Window window) {
                        categoryTable = window.getTable();
                        int initialRowCount = fixtureDeleteBefore(window, categoryTable.getRowCount());
                        window.findSwingComponent(textfield, "name").setText(TestVariables.CATEGORY_NAME_VALID);
                        window.findSwingComponent(textfield, "description").setText(TestVariables.DESCRIPTION_VALID);
                        window.findSwingComponent(textfield, "budget").setText(TestVariables.CATEGORY_BUDGET_WITH_SYMBOLS);
                        window.getButton("add_category_button").click();
                        assertEquals(initialRowCount, categoryTable.getRowCount());
                        return window.getButton("close_button").triggerClick();
                    }
                }).run();
    }

    public void testAddCategoryWithAlphanumericBudget() throws Exception {
        WindowInterceptor.init(categoriesButton.triggerClick())
                .process(new WindowHandler() {
                    public Trigger process(Window window) {
                        categoryTable = window.getTable();
                        int initialRowCount = fixtureDeleteBefore(window, categoryTable.getRowCount());
                        window.findSwingComponent(textfield, "name").setText(TestVariables.CATEGORY_NAME_VALID);
                        window.findSwingComponent(textfield, "description").setText(TestVariables.DESCRIPTION_VALID);
                        window.findSwingComponent(textfield, "budget").setText(TestVariables.CATEGORY_BUDGET_WITH_LETTERS);
                        window.getButton("add_category_button").click();
                        assertEquals(initialRowCount, categoryTable.getRowCount());
                        return window.getButton("close_button").triggerClick();
                    }
                }).run();
    }
}
