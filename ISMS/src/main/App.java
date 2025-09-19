package main;

import javax.swing.JFrame;
import javax.swing.JTabbedPane;
import javax.swing.SwingUtilities;

import swing.paneli.DirektorPanel;
import swing.paneli.KucniAparatiPanel;
import swing.paneli.KvarljiviProizvodPanel;
import swing.paneli.ProizvodPanel;
import swing.paneli.PromoterPanel;
import swing.paneli.RadnikPanel;
import swing.paneli.QuickSearchPanel;



public class App extends JFrame {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	public App() {
		//Postavljanje osnovnih svojstava prozora
		setTitle("Prodavnica aplikacija");
		setSize(1100,700);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		
        JTabbedPane tabbedPane = new JTabbedPane();

        // Dodavanje panela na tabbedPane
        QuickSearchPanel quickSearch = new QuickSearchPanel();
        RadnikPanel radnikPanel = new RadnikPanel(quickSearch);
        DirektorPanel direktorPanel = new DirektorPanel(quickSearch);
        PromoterPanel promoterPanel = new PromoterPanel(quickSearch);
        ProizvodPanel proizvodPanel = new ProizvodPanel(quickSearch);
        KvarljiviProizvodPanel kvarljivProizvodPanel = new KvarljiviProizvodPanel(quickSearch);
        KucniAparatiPanel kucniAparatiPanel = new KucniAparatiPanel(quickSearch);
        

        tabbedPane.addTab("Radnik", radnikPanel);
        tabbedPane.addTab("Direktor", direktorPanel);
        tabbedPane.addTab("Promoter", promoterPanel);
        tabbedPane.addTab("Proizvod", proizvodPanel);
        tabbedPane.addTab("Kvarljivi proizvod", kvarljivProizvodPanel);
        tabbedPane.addTab("Kucni aparati", kucniAparatiPanel);
        tabbedPane.addTab("Pretraga", quickSearch);

        // Dodavanje tabbedPane-a na prozor
        add(tabbedPane);
        
        setVisible(true);
	}
	
	public static void main(String[] args) {
        //Pokretanje aplikacije
        SwingUtilities.invokeLater(() -> new App());
	}
}
