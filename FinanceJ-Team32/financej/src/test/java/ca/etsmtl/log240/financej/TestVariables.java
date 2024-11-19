package ca.etsmtl.log240.financej;

public class TestVariables {

    // Ledger - Date
    public static final String DATE_VALID = "2023-12-25";
    public static final String DATE_EMPTY = "";
    public static final String DATE_INVALID_FORMAT = "31-12-2023";
    public static final String DATE_NON_EXISTENT = "2024-02-30";
    public static final String DATE_OUT_OF_RANGE = "10000-01-01";

    // Ledger - Payee
    public static final String PAYEE_VALID = "JohnDoe";
    public static final String PAYEE_EMPTY = "";
    public static final String PAYEE_TOO_SHORT = "J";
    public static final String PAYEE_TOO_LONG = "JohnDoeWithAVeryLongNameExceedingFiftyCharacters";
    public static final String PAYEE_WITH_SYMBOL = "John@Doe";

    // Ledger - Description
    public static final String DESCRIPTION_VALID = "This is a valid transaction description.";
    public static final String DESCRIPTION_EMPTY = "";
    public static final String DESCRIPTION_TOO_SHORT = "A";
    public static final String DESCRIPTION_TOO_LONG = "This description exceeds the limit of two hundred and fifty characters. It is too lengthy and does not comply with the requirements for a valid description field in the Ledger.";

    // Ledger - Amount
    public static final String AMOUNT_VALID = "123.45";
    public static final String AMOUNT_NEGATIVE = "-123.45";
    public static final String AMOUNT_EMPTY = "";
    public static final String AMOUNT_WITH_LETTERS = "123e45";
    public static final String AMOUNT_WITH_SYMBOLS = "123,45";
    public static final String AMOUNT_LARGE = "9999999999";
    public static final String AMOUNT_ZERO = "00.00";

    // Account - Name
    public static final String ACCOUNT_NAME_VALID = "SavingsAccount";
    public static final String ACCOUNT_NAME_EMPTY = "";
    public static final String ACCOUNT_NAME_TOO_SHORT = "A";
    public static final String ACCOUNT_NAME_TOO_LONG = "SavingsAccountWithAVeryLongNameExceedingFiftyCharacters";
    public static final String ACCOUNT_NAME_WITH_SYMBOL = "Account#1";
    public static final String ACCOUNT_NAME_DUPLICATE = "PrimaryAccount";
    public static final String ACCOUNT_NAME_NOT_EXIST = "NonExistantAccount";

    // Account - Description
    public static final String ACCOUNT_DESCRIPTION_VALID = "Main savings account for emergencies.";
    public static final String ACCOUNT_DESCRIPTION_EMPTY = "";
    public static final String ACCOUNT_DESCRIPTION_TOO_SHORT = "A";
    public static final String ACCOUNT_DESCRIPTION_TOO_LONG = "This is a very detailed account description that exceeds two hundred and fifty characters, which is the upper limit for this field. The description must be concise and to the point, ensuring it adheres to the required character length.";

    // Category - Name
    public static final String CATEGORY_NAME_VALID = "FoodExpenses";
    public static final String CATEGORY_NAME_EMPTY = "";
    public static final String CATEGORY_NAME_TOO_SHORT = "F";
    public static final String CATEGORY_NAME_TOO_LONG = "FoodExpensesWithAnOverlyLongNameExceedingFiftyCharacters";
    public static final String CATEGORY_NAME_WITH_SYMBOL = "Food@Home";
    public static final String CATEGORY_NAME_DUPLICATE = "Rent";
    public static final String CATEGORY_NAME_NOT_EXIST = "NonExistantCategory";

    // Category - Description
    public static final String CATEGORY_DESCRIPTION_VALID = "Expenses related to food and dining.";
    public static final String CATEGORY_DESCRIPTION_EMPTY = "";
    public static final String CATEGORY_DESCRIPTION_TOO_SHORT = "F";
    public static final String CATEGORY_DESCRIPTION_TOO_LONG = "This category description is an extensive and overly detailed explanation of expenses that pertains to food and dining, exceeding the character limit of two hundred and fifty.";

    // Category - Budget
    public static final String CATEGORY_BUDGET_VALID = "1000.00";
    public static final String CATEGORY_BUDGET_NEGATIVE = "-1000.00";
    public static final String CATEGORY_BUDGET_EMPTY = "";
    public static final String CATEGORY_BUDGET_WITH_LETTERS = "1000e00";
    public static final String CATEGORY_BUDGET_WITH_SYMBOLS = "1,000.00";

}
