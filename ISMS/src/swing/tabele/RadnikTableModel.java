package swing.tabele;

import java.util.ArrayList;
import java.util.List;

import javax.swing.table.AbstractTableModel;

import domain.Radnik;

public class RadnikTableModel extends AbstractTableModel {
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	private List<Radnik> radnici = new ArrayList<>();
    private final String[] columnNames = {"Ime", "Prezime", "Biografija", "Visina plate"};

	public void dodajRadnika(Radnik radnik) {
    	radnici.add(radnik);
        fireTableRowsInserted(radnici.size() - 1, radnici.size() - 1);
    }

    public void izmeniRadnika(int index, Radnik radnik) {
    	radnici.set(index, radnik);
        fireTableRowsUpdated(index, index);
    }

    public void obrisiRadnika(int index) {
    	radnici.remove(index);
        fireTableRowsDeleted(index, index);
    }

    public Radnik getRadnika(int index) {
        return radnici.get(index);
    }

    @Override
    public int getRowCount() {
        return radnici.size();
    }

    @Override
    public int getColumnCount() {
        return columnNames.length;
    }

    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
    	Radnik radnik = radnici.get(rowIndex);
        switch (columnIndex) {
            case 0:
                return radnik.getIme();
            case 1:
                return radnik.getPrezime();
            case 2:
                return radnik.getBiografija();
            case 3:
                return radnik.getVisinaPlate();
            default:
                return null;
        }
    }

    @Override
    public String getColumnName(int column) {
        return columnNames[column];
    }
}
