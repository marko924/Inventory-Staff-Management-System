package swing.paneli;

import java.awt.Component;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.GridLayout;
import java.awt.Insets;

import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTabbedPane;
import javax.swing.JTable;

import swing.forme.PromoterForma;

public class PromoterPanel extends JPanel{
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	private JPanel prviPanel;
    private JPanel drugiPanel;
    
    private PromoterForma forma;
    
    private QuickSearchPanel quickSearchPanel;
    
    public PromoterPanel(QuickSearchPanel quickSearchPanel) {
    	
    	this.quickSearchPanel = quickSearchPanel;

        prviPanel = new JPanel();
        drugiPanel = new JPanel();
        
        forma = new PromoterForma(quickSearchPanel);
        
        prviPanel.setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.anchor = GridBagConstraints.EAST;
        gbc.insets = new Insets(5, 5, 5, 5);

        dodajKomponentu1(new JLabel("Ime: "), gbc, 0, 0);
        dodajKomponentu1(forma.getImeField(), gbc, 1, 0);
        dodajKomponentu1(new JLabel("Prezime:"), gbc, 0, 1);
        dodajKomponentu1(forma.getPrezimeField(), gbc, 1, 1);
        dodajKomponentu1(new JLabel("Biografija:"), gbc, 0, 2);
        dodajKomponentu1(forma.getBiografijaField(), gbc, 1, 2);
        dodajKomponentu1(new JLabel("Visina plate:"), gbc, 0, 3);
        dodajKomponentu1(forma.getVisinaPlateField(), gbc, 1, 3);
        
        dodajKomponentu1(new JLabel("Odsustva:"), gbc, 0, 4);
        dodajKomponentu1(forma.getNeplaceno(), gbc, 0, 5);
        dodajKomponentu1(forma.getBolovanje(), gbc, 1, 5);
        dodajKomponentu1(forma.getPorodiljsko(), gbc, 0, 6);
        dodajKomponentu1(forma.getStudijsko(), gbc, 1, 6);
        dodajKomponentu1(forma.getPosebno(), gbc, 0, 7);
        
        dodajKomponentu1(new JLabel("Primedbe:"), gbc, 0, 8);
        dodajKomponentu1(forma.getRadnoOkruzenje(), gbc, 0, 9);
        dodajKomponentu1(forma.getPoslovniProcesi(), gbc, 1, 9);
        dodajKomponentu1(forma.getKomunikacija(), gbc, 0, 10);
        dodajKomponentu1(forma.getRadnaOpterecenost(), gbc, 1, 10);
        dodajKomponentu1(forma.getBezbednost(), gbc, 0, 11);
        dodajKomponentu1(forma.getTehnologija(), gbc, 1, 11);

        dodajKomponentu1(forma.getDodajButton(), gbc, 0, 12);
        dodajKomponentu1(forma.getIzmeniButton(), gbc, 1, 12);
        dodajKomponentu1(forma.getObrisiButton(), gbc, 0, 13);

        forma.getPromoterTable().setAutoResizeMode(JTable.AUTO_RESIZE_OFF);
        
        JScrollPane skrolPane = new JScrollPane(forma.getPromoterTable());
        
        dodajKomponentu2(skrolPane, gbc, 0, 1);

        postaviPanele();
    }
    
    public QuickSearchPanel getQuickSearchPanel() {
		return quickSearchPanel;
	}

    private void dodajKomponentu1(Component komponenta, GridBagConstraints gbc, int gridx, int gridy) {
        gbc.gridx = gridx;
        gbc.gridy = gridy;
        prviPanel.add(komponenta, gbc);
    }

    private void dodajKomponentu2(Component komponenta, GridBagConstraints gbc, int gridx, int gridy) {
        gbc.gridx = gridx;
        gbc.gridy = gridy;
        drugiPanel.add(komponenta, gbc);
    }

    private void postaviPanele() {
        JTabbedPane tabbedPane1 = new JTabbedPane();
        JTabbedPane tabbedPane2 = new JTabbedPane();
        tabbedPane1.add("Promoter forma", prviPanel);
        tabbedPane2.add("Promoter tabela", drugiPanel);

        setLayout(new GridLayout());
        add(tabbedPane1);
        add(tabbedPane2);
    }
}
