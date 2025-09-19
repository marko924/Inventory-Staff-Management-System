package swing.tabele;

import java.util.ArrayList;
import java.util.List;

import javax.swing.table.AbstractTableModel;

import domain.Proizvod;

public class ProizvodTableModel extends AbstractTableModel {
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	private List<Proizvod> proizvodi = new ArrayList<>();
    private final String[] columnNames = {"Naziv", "Cena", "Kategorija", "Model", "Opis"};
    
    public ProizvodTableModel() {
		super();
	}    

	public List<Proizvod> getProizvodi() {
		return proizvodi;
	}

	public void dodajProizvod(Proizvod proizvod) {
    	proizvodi.add(proizvod);
        fireTableRowsInserted(proizvodi.size() - 1, proizvodi.size() - 1);
    }

    public void izmeniProizvod(int index, Proizvod proizvod) {
    	proizvodi.set(index, proizvod);
        fireTableRowsUpdated(index, index);
    }

    public void obrisiProizvod(int index) {
    	proizvodi.remove(index);
        fireTableRowsDeleted(index, index);
    }

    public Proizvod getProizvod(int index) {
        return proizvodi.get(index);
    }

    @Override
    public int getRowCount() {
        return proizvodi.size();
    }

    @Override
    public int getColumnCount() {
        return columnNames.length;
    }

    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
    	Proizvod proizvod = proizvodi.get(rowIndex);
        switch (columnIndex) {
            case 0:
                return proizvod.getNaziv();
            case 1:
                return proizvod.getCena();
            case 2:
                return proizvod.getKategorija();
            case 3:
                return proizvod.getModel();
            case 4:
            	return proizvod.getOpis();
            default:
                return null;
        }
    }

    @Override
    public String getColumnName(int column) {
        return columnNames[column];
    }
}
