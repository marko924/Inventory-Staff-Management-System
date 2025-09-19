package swing.tabele;

import java.util.ArrayList;
import java.util.List;

import javax.swing.table.AbstractTableModel;

import domain.KvarljivProizvod;

public class KvarljivProizvodTableModel extends AbstractTableModel {
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	private List<KvarljivProizvod> kvarljiviProizvodi = new ArrayList<>();
    private final String[] columnNames = {"Naziv", "Cena", "Kategorija", "Model", "Opis", "Rok trajanja", "Uputstvo za skladistenje"};    

    public KvarljivProizvodTableModel() {
		super();
	}    

	public List<KvarljivProizvod> getKvarljiviProizvodi() {
		return kvarljiviProizvodi;
	}

	public void dodajKvarljivProizvod(KvarljivProizvod kvarljivProizvod) {
    	kvarljiviProizvodi.add(kvarljivProizvod);
        fireTableRowsInserted(kvarljiviProizvodi.size() - 1, kvarljiviProizvodi.size() - 1);
    }

    public void izmeniKvarljivProizvod(int index, KvarljivProizvod kvarljivProizvod) {
    	kvarljiviProizvodi.set(index, kvarljivProizvod);
        fireTableRowsUpdated(index, index);
    }

    public void obrisiKvarljivProizvod(int index) {
    	kvarljiviProizvodi.remove(index);
        fireTableRowsDeleted(index, index);
    }

    public KvarljivProizvod getKvarljivProizvod(int index) {
        return kvarljiviProizvodi.get(index);
    }

    @Override
    public int getRowCount() {
        return kvarljiviProizvodi.size();
    }

    @Override
    public int getColumnCount() {
        return columnNames.length;
    }

    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
    	KvarljivProizvod kvarljivProizvod = kvarljiviProizvodi.get(rowIndex);
        switch (columnIndex) {
            case 0:
                return kvarljivProizvod.getNaziv();
            case 1:
                return kvarljivProizvod.getCena();
            case 2:
                return kvarljivProizvod.getKategorija();
            case 3:
                return kvarljivProizvod.getModel();
            case 4:
            	return kvarljivProizvod.getOpis();
            case 5:
            	return kvarljivProizvod.getRokTrajanja();
            case 6:
            	return kvarljivProizvod.getUputstvoZaSkladistenje();
            default:
                return null;
        }
    }

    @Override
    public String getColumnName(int column) {
        return columnNames[column];
    }
}
