package swing.forme;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

import javax.swing.JButton;
import javax.swing.JFormattedTextField;
import javax.swing.JOptionPane;
import javax.swing.JTable;
import javax.swing.JTextArea;
import javax.swing.JTextField;

import domain.KvarljivProizvod;
import swing.paneli.QuickSearchPanel;
import swing.tabele.KvarljivProizvodTableModel;
import upis.Upisi;

public class KvarljivProizvodForma {
	private JTextField nazivField, cenaField, kategorijaField, modelField;
	private JTextArea opisField, uputstvoZaSkladistenjeField;
	private JFormattedTextField rokTrajanjaField;
    private JButton dodajButton, izmeniButton, obrisiButton;
    private JTable kvarljivProizvodTable;
    private KvarljivProizvodTableModel tableModel;
    
    Upisi upisi = new Upisi();
    
    private QuickSearchPanel quickSearchPanel;

    public KvarljivProizvodForma(QuickSearchPanel quickSearchPanel) {
    	
    	this.quickSearchPanel = quickSearchPanel;
    	
    	nazivField = new JTextField(20);
    	cenaField = new JTextField(20);
    	kategorijaField = new JTextField(20);
    	modelField = new JTextField(20);
    	opisField = new JTextArea();
    	opisField.setRows(5);
    	opisField.setColumns(20);
    	uputstvoZaSkladistenjeField = new JTextArea();
    	uputstvoZaSkladistenjeField.setRows(5);
    	uputstvoZaSkladistenjeField.setColumns(20);
    	rokTrajanjaField = new JFormattedTextField(new SimpleDateFormat("dd.MM.yyyy"));
    	rokTrajanjaField.setColumns(20);
    	

        dodajButton = new JButton("Dodaj");
        izmeniButton = new JButton("Izmeni");
        obrisiButton = new JButton("Obriši");

        tableModel = new KvarljivProizvodTableModel();
        kvarljivProizvodTable = new JTable(tableModel);

        dodajButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
            	dodajKvarljivProizvod();
            }
        });

        izmeniButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
            	izmeniKvarljivProizvod();
            }
        });

        obrisiButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
            	obrisiKvarljivProizvod();
            }
        });
    }

    public void dodajKvarljivProizvod() {
    	if(nazivField.getText().isEmpty() || cenaField.getText().isEmpty() || kategorijaField.getText().isEmpty() || 
    			modelField.getText().isEmpty() || opisField.getText().isEmpty() || rokTrajanjaField.getText().isEmpty() || 
    			uputstvoZaSkladistenjeField.getText().isEmpty()) {
            JOptionPane.showMessageDialog(null, "Morate uneti podatke u sva polja!");
        } else {
        	String naziv = nazivField.getText();
        	double cena; 
        	try {
                cena = Double.parseDouble(cenaField.getText());
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(null, "Cena plate mora biti broj!");
                return;
            }
        	String kategorija = kategorijaField.getText();
        	String model = modelField.getText();
        	String opis = opisField.getText();
        	LocalDate rokTrajanja;
        	try {
        		DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("dd.MM.yyyy");
        		rokTrajanja = LocalDate.parse(rokTrajanjaField.getText(), dateFormatter);
        	} catch (DateTimeParseException e) {
        		JOptionPane.showMessageDialog(null, "Unesite datum u ispravnom formatu (dd.MM.yyyy).");
        		return;
        	}
        	String uputstvoZaSkladistenje = uputstvoZaSkladistenjeField.getText();
        

        	KvarljivProizvod noviKvarljivProizvod = new KvarljivProizvod();
        	noviKvarljivProizvod.setNaziv(naziv);
        	noviKvarljivProizvod.setCena(cena);
        	noviKvarljivProizvod.setKategorija(kategorija);
        	noviKvarljivProizvod.setModel(model);
        	noviKvarljivProizvod.setOpis(opis);
        	noviKvarljivProizvod.setRokTrajanja(rokTrajanja);
        	noviKvarljivProizvod.setUputstvoZaSkladistenje(uputstvoZaSkladistenje);
        
        
        	tableModel.dodajKvarljivProizvod(noviKvarljivProizvod);
        	quickSearchPanel.dodajObjekat(noviKvarljivProizvod);
        	upisi.upisiObjekat("data/Objekti.txt", noviKvarljivProizvod);
        	ocistiPolja();
        }
    }

    public void izmeniKvarljivProizvod() {
    	int selektovaniRed = kvarljivProizvodTable.getSelectedRow();

        if (selektovaniRed != -1) {
        	String naziv = nazivField.getText();
        	double cena; 
        	try {
                cena = Double.parseDouble(cenaField.getText());
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(null, "Cena mora biti broj!");
                return;
            }
            String kategorija = kategorijaField.getText();
            String model = modelField.getText();
            String opis = opisField.getText();
            LocalDate rokTrajanja;
            try {
                DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("dd.MM.yyyy");
                rokTrajanja = LocalDate.parse(rokTrajanjaField.getText(), dateFormatter);
            } catch (DateTimeParseException e) {
                JOptionPane.showMessageDialog(null, "Unesite datum u ispravnom formatu (dd.MM.yyyy).");
                return;
            }
            String uputstvoZaSkladistenje = uputstvoZaSkladistenjeField.getText();

            KvarljivProizvod izmenjenKvarljivProizvod = new KvarljivProizvod();
            izmenjenKvarljivProizvod.setNaziv(naziv);
            izmenjenKvarljivProizvod.setCena(cena);
            izmenjenKvarljivProizvod.setKategorija(kategorija);
            izmenjenKvarljivProizvod.setModel(model);
            izmenjenKvarljivProizvod.setOpis(opis);
            izmenjenKvarljivProizvod.setRokTrajanja(rokTrajanja);
            izmenjenKvarljivProizvod.setUputstvoZaSkladistenje(uputstvoZaSkladistenje);

            tableModel.izmeniKvarljivProizvod(selektovaniRed, izmenjenKvarljivProizvod);
            ocistiPolja();
        } else {
            JOptionPane.showMessageDialog(null, "Molimo Vas da izaberete kvarljivi proizvod za izmenu.");
        }
    }

    public void obrisiKvarljivProizvod() {
        int selektovaniRed = kvarljivProizvodTable.getSelectedRow();
        KvarljivProizvod obrisan = tableModel.getKvarljivProizvod(selektovaniRed);

        if (selektovaniRed != -1) {
            tableModel.obrisiKvarljivProizvod(selektovaniRed);
            quickSearchPanel.obrisiObjekat(obrisan);
        } else {
            JOptionPane.showMessageDialog(null, "Molimo Vas da izaberete kvarljivi proizvod za brisanje.");
        }
    }

    private void ocistiPolja() {
    	nazivField.setText("");
        cenaField.setText("");
        kategorijaField.setText("");
        modelField.setText("");
        opisField.setText("");
        rokTrajanjaField.setText(null);
        uputstvoZaSkladistenjeField.setText("");
    }

	public JTextField getNazivField() {
		return nazivField;
	}

	public JTextField getCenaField() {
		return cenaField;
	}

	public JTextField getKategorijaField() {
		return kategorijaField;
	}

	public JTextField getModelField() {
		return modelField;
	}

	public JTextArea getOpisField() {
		return opisField;
	}

	public JTextArea getUputstvoZaSkladistenjeField() {
		return uputstvoZaSkladistenjeField;
	}

	public JFormattedTextField getRokTrajanjaField() {
		return rokTrajanjaField;
	}

	public JButton getDodajButton() {
		return dodajButton;
	}

	public JButton getIzmeniButton() {
		return izmeniButton;
	}

	public JButton getObrisiButton() {
		return obrisiButton;
	}

	public JTable getKvarljivProizvodTable() {
		return kvarljivProizvodTable;
	}

	public KvarljivProizvodTableModel getTableModel() {
		return tableModel;
	}
}
