package ca.etsmtl.log240.financej;

import javax.swing.table.AbstractTableModel;

public class CategoryTableModel extends AbstractTableModel {

    private String[] columnNames = { "Name", "Description", "Budget" };
    private CategoryDAO data = new CategoryDAO();
    
    public int getRowCount() { return data.count(); }
    
    public int getColumnCount() { return columnNames.length; }

    public boolean isCellEditable(int row, int col) { return col != 0; }
    
    public String getColumnName(int col) { return columnNames[col]; }
    
    public Class getColumnClass(int c) { return getValueAt(0, c).getClass(); }
    
    public Object getValueAt(int row, int col) { return data.read(row, col); }
    
    public void setValueAt(Object value, int row, int col) { if (data.update(value, row, col)) fireTableCellUpdated(row, col); }

    public void DeleteCategory(int row) { if (data.delete(row)) fireTableDataChanged(); }

    public int AddCategory(String Name, String Description, float budget) {
        if (data.add(Name, Description, budget)) {
            fireTableRowsInserted(getRowCount() + 1, getRowCount() + 1);
            return 0;
        }
        return 1;
    }
}
