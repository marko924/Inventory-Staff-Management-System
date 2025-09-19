package swing.tabele;

import java.util.ArrayList;
import java.util.List;

import javax.swing.table.AbstractTableModel;

import domain.KucniAparati;

public class KucniAparatiTableModel extends AbstractTableModel {
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	private List<KucniAparati> kucniAparati = new ArrayList<>();
    private final String[] columnNames = {"Naziv", "Cena", "Kategorija", "Model", "Opis", "Boja", "Nominalna snaga", "Dimenzije"};

    public KucniAparatiTableModel() {
		super();
	}    

	public List<KucniAparati> getKucniAparati() {
		return kucniAparati;
	}

	public void dodajKucniAparat(KucniAparati kucniAparat) {
    	kucniAparati.add(kucniAparat);
        fireTableRowsInserted(kucniAparati.size() - 1, kucniAparati.size() - 1);
    }

    public void izmeniKucniAparat(int index, KucniAparati kucniAparat) {
    	kucniAparati.set(index, kucniAparat);
        fireTableRowsUpdated(index, index);
    }

    public void obrisiKucniAparat(int index) {
    	kucniAparati.remove(index);
        fireTableRowsDeleted(index, index);
    }

    public KucniAparati getKucniAparat(int index) {
        return kucniAparati.get(index);
    }

    @Override
    public int getRowCount() {
        return kucniAparati.size();
    }

    @Override
    public int getColumnCount() {
        return columnNames.length;
    }

    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
    	KucniAparati kucniAparat = kucniAparati.get(rowIndex);
        switch (columnIndex) {
            case 0:
                return kucniAparat.getNaziv();
            case 1:
                return kucniAparat.getCena();
            case 2:
                return kucniAparat.getKategorija();
            case 3:
                return kucniAparat.getModel();
            case 4:
            	return kucniAparat.getOpis();
            case 5:
            	return kucniAparat.getBoja();
            case 6:
            	return kucniAparat.getNominalnaSnaga();
            case 7:
            	return kucniAparat.getDimenzije();
            default:
                return null;
        }
    }

    @Override
    public String getColumnName(int column) {
        return columnNames[column];
    }
}
