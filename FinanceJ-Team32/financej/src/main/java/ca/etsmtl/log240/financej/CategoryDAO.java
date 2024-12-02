package ca.etsmtl.log240.financej;
import java.sql.Connection;
import java.sql.Statement;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

class CategoryDAO {
    private final DerbyUtils db = DerbyUtils.getInstance();
    private Connection conn = db.getConn();

    public boolean add(String name, String description, float budget) {
        PreparedStatement psInsert;

        try {
            psInsert = conn.prepareStatement("insert into category(name, description, budget) values(?,?,?)");
            psInsert.setString(1, name);
            psInsert.setString(2, description);
            psInsert.setFloat(3, budget);

            psInsert.executeUpdate();
            return true;
        } catch (SQLException  e) {
            System.out.println(" . . . exception thrown: AddCategory");
            e.printStackTrace();

        }
        return false;
    }

    public boolean update(Object value, int row, int col) {
        String SQLString = "";
        String CategoryName;

        try {
            CategoryName = (String) read(row, 0);
            Statement s = conn.createStatement();
            if (col == 1) {
                SQLString = "update category set description ='" + (String) value + "' where name = '" + CategoryName
                        + "'";
            } else if (col == 2) {
                String StrValue;

                StrValue = value.toString();
                SQLString = "update category set budget = " + StrValue + " where name = '" + CategoryName + "'";
            }
            System.out.println(SQLString);
            s.execute(SQLString);
            return true;

        } catch (SQLException  e) {
            System.out.println(" . . . exception thrown: in setValueAt in Category.java");
            e.printStackTrace();
        }
        return false;
    }

    public boolean delete(int row) {
        Statement s;
        String CategoryName;
        String SQLString;

        if (!checkDbConnection()) { return false; }

        try {
            CategoryName = (String) read(row, 0);
            s = conn.createStatement();
            SQLString = "DELETE FROM category WHERE name = '" + CategoryName + "'";
            System.out.println(SQLString);
            s.executeUpdate(SQLString);
            return true;
        } catch (SQLException  e) {
            System.out.println(" . . . exception thrown: in CategoryTableModel DeleteAccount");
            e.printStackTrace();
        }
        return false;
    }

    public Object read(int row, int col) {
        ResultSet CategoryResult;
        Statement s;
        int CurrentRow = 0;

        if (!checkDbConnection()) { return ""; }
        try {
            s = conn.createStatement();
            CategoryResult = s.executeQuery("select * from category order by name");
            while (CategoryResult.next()) {
                if (CurrentRow == row) {
                    if (col == 0) {
                        return CategoryResult.getString(1);
                    } else if (col == 1) {
                        return CategoryResult.getString(2);
                    } else if (col == 2) {
                        return CategoryResult.getFloat(3);
                    }
                }
                CurrentRow++;
            }
        } catch (SQLException  e) {
            System.out.println("Error in CategoryListTableModel.getValueAt");
            e.printStackTrace();
        }
        return "";
    }

    public int count() {
        ResultSet AccountResult;
        Statement s;
        if (!checkDbConnection()) { return 0; }
        try {
            s = conn.createStatement();
            AccountResult = s.executeQuery("select count(name) from category");
            while (AccountResult.next()) {
                return AccountResult.getInt(1);
            }
        } catch (SQLException  e) {
            System.out.println(" Error in CategoryListTableModel.getRowCount()");
            e.printStackTrace();
            return 0;
        }
        return 0;
    }

    public boolean checkDbConnection() {
        if (conn == null) {
            System.out.println(" No db connection");
            return false;
        } else {
            return true;
        }
    }
}
