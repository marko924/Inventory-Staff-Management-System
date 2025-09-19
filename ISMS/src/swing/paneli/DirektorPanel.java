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
import swing.forme.DirektorForma;

public class DirektorPanel extends JPanel {
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	private JPanel prviPanel;
    private JPanel drugiPanel;
    
    private DirektorForma forma;
    
    private QuickSearchPanel quickSearchPanel;
    
    public DirektorPanel(QuickSearchPanel quickSearchPanel) {
    	this.quickSearchPanel = quickSearchPanel;

        prviPanel = new JPanel();
        drugiPanel = new JPanel();
        
        forma = new DirektorForma(quickSearchPanel);
        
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
        dodajKomponentu1(new JLabel("Kraj mandata:"), gbc, 0, 4);
        dodajKomponentu1(forma.getKrajMandataField(), gbc, 1, 4);

        dodajKomponentu1(forma.getDodajButton(), gbc, 0, 5);
        dodajKomponentu1(forma.getIzmeniButton(), gbc, 1, 5);
        dodajKomponentu1(forma.getObrisiButton(), gbc, 0, 6);
        
        dodajKomponentu2(new JScrollPane(forma.getDirektorTable()), gbc, 0, 1);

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
        tabbedPane1.add("Direktor forma", prviPanel);
        tabbedPane2.add("Direktor tabela", drugiPanel);

        setLayout(new GridLayout());
        add(tabbedPane1);
        add(tabbedPane2);
    }
}
