package swing.tabele;

import java.util.ArrayList;
import java.util.List;

import javax.swing.table.AbstractTableModel;

import domain.Direktor;

public class DirektorTableModel extends AbstractTableModel {
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	private List<Direktor> direktori = new ArrayList<>();
    private final String[] columnNames = {"Ime", "Prezime", "Biografija", "Visina plate", "Kraj mandata"};

	public void dodajDirektora(Direktor direktor) {
    	direktori.add(direktor);
        fireTableRowsInserted(direktori.size() - 1, direktori.size() - 1);
    }

	public void izmeniDirektora(int index, Direktor direktor) {
    	direktori.set(index, direktor);
        fireTableRowsUpdated(index, index);
    }

    public void obrisiDirektora(int index) {
    	direktori.remove(index);
        fireTableRowsDeleted(index, index);
    }

    public Direktor getDirektora(int index) {
        return direktori.get(index);
    }

    @Override
    public int getRowCount() {
        return direktori.size();
    }

    @Override
    public int getColumnCount() {
        return columnNames.length;
    }

    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
    	Direktor direktor = direktori.get(rowIndex);
        switch (columnIndex) {
            case 0:
                return direktor.getIme();
            case 1:
                return direktor.getPrezime();
            case 2:
                return direktor.getBiografija();
            case 3:
                return direktor.getVisinaPlate();
            case 4:
            	return direktor.getKrajMandata();
            default:
                return null;
        }
    }

    @Override
    public String getColumnName(int column) {
        return columnNames[column];
    }
}
