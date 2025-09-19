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

import swing.forme.ProizvodForma;

public class ProizvodPanel extends JPanel {
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	private JPanel prviPanel;
    private JPanel drugiPanel;
    
    private ProizvodForma forma;
    
    private QuickSearchPanel quickSearchPanel;
    
    public ProizvodPanel(QuickSearchPanel quickSearchPanel) {
    	
    	this.quickSearchPanel = quickSearchPanel;

        prviPanel = new JPanel();
        drugiPanel = new JPanel();
        
        forma = new ProizvodForma(quickSearchPanel);
        
        prviPanel.setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.anchor = GridBagConstraints.EAST;
        gbc.insets = new Insets(5, 5, 5, 5);

        dodajKomponentu1(new JLabel("Naziv: "), gbc, 0, 0);
        dodajKomponentu1(forma.getNazivField(), gbc, 1, 0);
        dodajKomponentu1(new JLabel("Cena:"), gbc, 0, 1);
        dodajKomponentu1(forma.getCenaField(), gbc, 1, 1);
        dodajKomponentu1(new JLabel("Kategorija:"), gbc, 0, 2);
        dodajKomponentu1(forma.getKategorijaField(), gbc, 1, 2);
        dodajKomponentu1(new JLabel("Model:"), gbc, 0, 3);
        dodajKomponentu1(forma.getModelField(), gbc, 1, 3);
        dodajKomponentu1(new JLabel("Opis:"), gbc, 0, 4);
        dodajKomponentu1(forma.getOpisField(), gbc, 1, 4);

        dodajKomponentu1(forma.getDodajButton(), gbc, 0, 5);
        dodajKomponentu1(forma.getIzmeniButton(), gbc, 1, 5);
        dodajKomponentu1(forma.getObrisiButton(), gbc, 0, 6);
        
        dodajKomponentu2(new JScrollPane(forma.getProizvodTable()), gbc, 0, 1);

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
        tabbedPane1.add("Proizvod forma", prviPanel);
        tabbedPane2.add("Proizvod tabela", drugiPanel);

        setLayout(new GridLayout());
        add(tabbedPane1);
        add(tabbedPane2);
    }
}
