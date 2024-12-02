package ca.etsmtl.log240.financej;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;

class AccountDAO {

    private final DerbyUtils db = DerbyUtils.getInstance();
    private Connection conn = db.getConnection();

    public boolean update(Object value, int row, int col) {
        String SQLString;
        String AccountName;

        try {
            AccountName = (String) read(row, 0);
            Statement s = conn.createStatement();
            SQLString = "update account set description ='" + (String) value + "' where name = '" + AccountName + "'";
            System.out.println(SQLString);
            s.execute(SQLString);
            return true;
        } catch (Throwable e) {
            System.out.println(" . . . exception thrown: in setValueAt in Account.java");
            e.printStackTrace();
        }
        return false;
    }

    public boolean add(String name, String description) {
        PreparedStatement psInsert;

        try {
            psInsert = conn.prepareStatement("insert into account(name, description) values(?,?)");
            psInsert.setString(1, name);
            psInsert.setString(2, description);
            psInsert.executeUpdate();
            return true;
        } catch (Throwable e) {
            System.out.println(" . . . exception thrown: AddAccount");
            e.printStackTrace();
        }
        return false;
    }

    public boolean delete(int row) {
        Statement s;
        String AccountName;
        String SQLString;

        if (conn != null) {
            try {
                AccountName = (String) read(row, 0);
                s = conn.createStatement();
                SQLString = "DELETE FROM account WHERE name = '" + AccountName + "'";
                System.out.println(SQLString);
                s.executeUpdate(SQLString);
                return true;
            } catch (Throwable e) {
                System.out.println(" . . . exception thrown: in AccountListTableModel DeleteAccount");
                e.printStackTrace();
            }
        }
        return false;
    }

    public Object read(int row, int col) {
        ResultSet AccountResult;
        Statement s;
        int CurrentRow = 0;

        if (conn != null) {
            try {
                s = conn.createStatement();
                AccountResult = s.executeQuery("select * from account order by name");
                while (AccountResult.next()) {
                    if (CurrentRow == row) {
                        if (col == 0) {
                            return AccountResult.getString(1);
                        } else if (col == 1) {
                            return AccountResult.getString(2);
                        }
                    }
                    CurrentRow++;
                }
            } catch (Throwable e) {
                System.out.println(" . . . exception thrown: in AccountListTableModel getValueAt");
                e.printStackTrace();
            }
        }
        return "";
    }

    public int count(String row) {
        ResultSet AccountResult;
        Statement s;

        if (conn != null) {
            try {
                s = conn.createStatement();
                AccountResult = s.executeQuery(String.format("select count(%s) from account", row));
                while (AccountResult.next()) {
                    return AccountResult.getInt(1);
                }
            } catch (Throwable e) {
                System.out.println(" . . . exception thrown: in AccountListTableModel getRowCount");
                e.printStackTrace();
            }
        }
        return 0;
    }
}
