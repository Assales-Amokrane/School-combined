package ca.etsmtl.log240.financej;

import javax.swing.table.AbstractTableModel;

public class AccountTableModel extends AbstractTableModel {
    private String[] columnNames = { "Name", "Description" };
    private AccountDAO data = new AccountDAO();

    public int getColumnCount() { return columnNames.length; }

    public int getRowCount() {  return data.count("name"); }

    public String getColumnName(int col) { return columnNames[col]; }

    public Object getValueAt(int row, int col) { return data.read(row, col); }

    public Class getColumnClass(int c) { return getValueAt(0, c).getClass(); }

    public boolean isCellEditable(int row, int col) { return (col == 0) ? false : true; }

    public void setValueAt(Object value, int row, int col) { if (data.update(value, row, col)) fireTableCellUpdated(row, col); }

    public void DeleteAccount(int row) { if(data.delete(row)) fireTableDataChanged(); }

    public int AddAccount(String Name, String Description) {
        if(data.add(Name,Description )){
            fireTableRowsInserted(getRowCount() + 1, getRowCount() + 1);
            return 0;
        }
        return 1;
    }
}
