package swing.tabele;

import java.util.ArrayList;
import java.util.List;

import javax.swing.table.AbstractTableModel;

import domain.Promoter;

public class PromoterTableModel extends AbstractTableModel {
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	private List<Promoter> promoteri = new ArrayList<>();
    private final String[] columnNames = {"Ime", "Prezime", "Biografija", "Visina plate", "Odsustva", "Primedbe"};
    
    public PromoterTableModel() {
		super();
	}

	public List<Promoter> getPromoteri() {
		return promoteri;
	}

	public void dodajPromotera(Promoter promoter) {
    	promoteri.add(promoter);
        fireTableRowsInserted(promoteri.size() - 1, promoteri.size() - 1);
    }

    public void izmeniPromotera(int index, Promoter promoter) {
    	promoteri.set(index, promoter);
        fireTableRowsUpdated(index, index);
    }

    public void obrisiPromotera(int index) {
    	promoteri.remove(index);
        fireTableRowsDeleted(index, index);
    }

    public Promoter getPromotera(int index) {
        return promoteri.get(index);
    }

    @Override
    public int getRowCount() {
        return promoteri.size();
    }

    @Override
    public int getColumnCount() {
        return columnNames.length;
    }

    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
    	Promoter promoter = promoteri.get(rowIndex);
        switch (columnIndex) {
            case 0:
                return promoter.getIme();
            case 1:
                return promoter.getPrezime();
            case 2:
                return promoter.getBiografija();
            case 3:
                return promoter.getVisinaPlate();
            case 4:
            	ArrayList<String> odsustva = promoter.getOdsustva();
            	for (String odsustvo : odsustva) {
            	    return odsustvo;
            	}
            case 5:
            	ArrayList<String> primedbe = promoter.getPrimedbe();
            	for (String primedba : primedbe) {
            	    return primedba;
            	}
            default:
                return null;
        }
    }

    @Override
    public String getColumnName(int column) {
        return columnNames[column];
    }
}
