package swing.tabele;

import java.util.List;

import javax.swing.table.AbstractTableModel;

import swing.Searchable;

public class SearchResaultTableModel extends AbstractTableModel {
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private List<Searchable> objects;
    private String[] columnNames = {"Class", "Details"};

    public SearchResaultTableModel(List<Searchable> objects) {
        this.objects = objects;
    }

    public void setObjects(List<Searchable> objects) {
        this.objects = objects;
        fireTableDataChanged();
    }

    @Override
    public int getRowCount() {
        return objects.size();
    }

    @Override
    public int getColumnCount() {
        return columnNames.length;
    }

    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        Searchable obj = objects.get(rowIndex);
        switch (columnIndex) {
            case 0: return obj.getClass().getSimpleName();
            case 1: return obj.toString(); 
            default: return null;
        }
    }

    @Override
    public String getColumnName(int column) {
        return columnNames[column];
    }
    
}
