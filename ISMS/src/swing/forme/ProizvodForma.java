package swing.forme;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JOptionPane;
import javax.swing.JTable;
import javax.swing.JTextArea;
import javax.swing.JTextField;

import domain.Proizvod;
import swing.paneli.QuickSearchPanel;
import swing.tabele.ProizvodTableModel;
import upis.Upisi;

public class ProizvodForma {
	private JTextField nazivField, cenaField, kategorijaField, modelField;
	private JTextArea opisField;
    private JButton dodajButton, izmeniButton, obrisiButton;
    private JTable proizvodTable;
    private ProizvodTableModel tableModel;
    
    Upisi upisi = new Upisi();
    
    private QuickSearchPanel quickSearchPanel;

    public ProizvodForma(QuickSearchPanel quickSearchPanel) {
    	
    	this.quickSearchPanel = quickSearchPanel;
    	
    	nazivField = new JTextField(20);
    	cenaField = new JTextField(20);
    	kategorijaField = new JTextField(20);
    	modelField = new JTextField(20);
    	opisField = new JTextArea();
    	opisField.setRows(5);
    	opisField.setColumns(20);

        dodajButton = new JButton("Dodaj");
        izmeniButton = new JButton("Izmeni");
        obrisiButton = new JButton("Obriši");

        tableModel = new ProizvodTableModel();
        proizvodTable = new JTable(tableModel);

        dodajButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
            	dodajProizvod();
            }
        });

        izmeniButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
            	izmeniProizvod();
            }
        });

        obrisiButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
            	obrisiProizvod();
            }
        });
    }

    public void dodajProizvod() {
    	if(nazivField.getText().isEmpty() || cenaField.getText().isEmpty() || kategorijaField.getText().isEmpty() || 
    			modelField.getText().isEmpty() || opisField.getText().isEmpty()) {
            JOptionPane.showMessageDialog(null, "Morate uneti podatke u sva polja!");
        } else {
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

        	Proizvod noviProizvod = new Proizvod();
        	noviProizvod.setNaziv(naziv);
        	noviProizvod.setCena(cena);
        	noviProizvod.setKategorija(kategorija);
        	noviProizvod.setModel(model);
        	noviProizvod.setOpis(opis);
        
        	tableModel.dodajProizvod(noviProizvod);
        	quickSearchPanel.dodajObjekat(noviProizvod);
        	upisi.upisiObjekat("data/Objekti.txt", noviProizvod);
        	ocistiPolja();
        }
    }

    public void izmeniProizvod() {
        int selektovaniRed = proizvodTable.getSelectedRow();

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

            Proizvod izmenjenProizvod = new Proizvod();
            izmenjenProizvod.setNaziv(naziv);
            izmenjenProizvod.setCena(cena);
            izmenjenProizvod.setKategorija(kategorija);
            izmenjenProizvod.setModel(model);
            izmenjenProizvod.setOpis(opis);

            tableModel.izmeniProizvod(selektovaniRed, izmenjenProizvod);
            ocistiPolja();
        } else {
            JOptionPane.showMessageDialog(null, "Molimo Vas da izaberete proizvod za izmenu.");
        }
    }

    public void obrisiProizvod() {
        int selektovaniRed = proizvodTable.getSelectedRow();
        Proizvod obrisan = tableModel.getProizvod(selektovaniRed);

        if (selektovaniRed != -1) {
            tableModel.obrisiProizvod(selektovaniRed);
            quickSearchPanel.obrisiObjekat(obrisan);
        } else {
            JOptionPane.showMessageDialog(null, "Molimo Vas da izaberete proizvod za brisanje.");
        }
    }

    private void ocistiPolja() {
    	nazivField.setText("");
        cenaField.setText("");
        kategorijaField.setText("");
        modelField.setText("");
        opisField.setText("");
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

	public JButton getDodajButton() {
		return dodajButton;
	}

	public JButton getIzmeniButton() {
		return izmeniButton;
	}

	public JButton getObrisiButton() {
		return obrisiButton;
	}

	public JTable getProizvodTable() {
		return proizvodTable;
	}

	public ProizvodTableModel getTableModel() {
		return tableModel;
	}  
}
