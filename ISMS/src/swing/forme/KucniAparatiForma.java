package swing.forme;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JOptionPane;
import javax.swing.JTable;
import javax.swing.JTextArea;
import javax.swing.JTextField;

import domain.KucniAparati;
import swing.paneli.QuickSearchPanel;
import swing.tabele.KucniAparatiTableModel;
import upis.Upisi;

public class KucniAparatiForma {
	private JTextField nazivField, cenaField, kategorijaField, modelField, bojaField, nominalnaSnagaField, dimenzijeField;
	private JTextArea opisField;
    private JButton dodajButton, izmeniButton, obrisiButton;
    private JTable kucniAparatiTable;
    private KucniAparatiTableModel tableModel;
    
    Upisi upisi = new Upisi();
    
    private QuickSearchPanel quickSearchPanel;

    public KucniAparatiForma(QuickSearchPanel quickSearchPanel) {
    	
    	this.quickSearchPanel = quickSearchPanel;
    	
    	nazivField = new JTextField(20);
    	cenaField = new JTextField(20);
    	kategorijaField = new JTextField(20);
    	modelField = new JTextField(20);
    	opisField = new JTextArea();
    	opisField.setRows(5);
    	opisField.setColumns(20);
    	bojaField = new JTextField(20);
    	nominalnaSnagaField = new JTextField(20); 
    	dimenzijeField = new JTextField(20);

        dodajButton = new JButton("Dodaj");
        izmeniButton = new JButton("Izmeni");
        obrisiButton = new JButton("Obriši");

        tableModel = new KucniAparatiTableModel();
        kucniAparatiTable = new JTable(tableModel);

        dodajButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
            	dodajKucniAparat();
            }
        });

        izmeniButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
            	izmeniKucniAparat();
            }
        });

        obrisiButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
            	obrisiKucniAparat();
            }
        });
    }

    public void dodajKucniAparat() {
    	if(nazivField.getText().isEmpty() || cenaField.getText().isEmpty() || kategorijaField.getText().isEmpty() || 
    			modelField.getText().isEmpty() || opisField.getText().isEmpty() || bojaField.getText().isEmpty() || 
    			nominalnaSnagaField.getText().isEmpty() || dimenzijeField.getText().isEmpty()) {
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
        	String boja = bojaField.getText();
        	double nominalnaSnaga; 
        	try {
        		nominalnaSnaga = Double.parseDouble(nominalnaSnagaField.getText());
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(null, "Nominalna snaga mora biti broj!");
                return;
            }
        	String dimenzije = dimenzijeField.getText();

        	KucniAparati noviKucniAparat = new KucniAparati();
        	noviKucniAparat.setNaziv(naziv);
        	noviKucniAparat.setCena(cena);
        	noviKucniAparat.setKategorija(kategorija);
        	noviKucniAparat.setModel(model);
        	noviKucniAparat.setOpis(opis);
        	noviKucniAparat.setBoja(boja);
        	noviKucniAparat.setNominalnaSnaga(nominalnaSnaga);
        	noviKucniAparat.setDimenzije(dimenzije);
        
        	tableModel.dodajKucniAparat(noviKucniAparat);
        	quickSearchPanel.dodajObjekat(noviKucniAparat);
        	upisi.upisiObjekat("data/Objekti.txt", noviKucniAparat);
        	ocistiPolja();
        }
    }

    public void izmeniKucniAparat() {
        int selektovaniRed = kucniAparatiTable.getSelectedRow();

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
            String boja = bojaField.getText();
            double nominalnaSnaga; 
        	try {
        		nominalnaSnaga = Double.parseDouble(nominalnaSnagaField.getText());
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(null, "Nominalna snaga mora biti broj!");
                return;
            }
            String dimenzije = dimenzijeField.getText();

            KucniAparati izmenjenKucniAparat = new KucniAparati();
            izmenjenKucniAparat.setNaziv(naziv);
            izmenjenKucniAparat.setCena(cena);
            izmenjenKucniAparat.setKategorija(kategorija);
            izmenjenKucniAparat.setModel(model);
            izmenjenKucniAparat.setOpis(opis);
            izmenjenKucniAparat.setBoja(boja);
            izmenjenKucniAparat.setNominalnaSnaga(nominalnaSnaga);
            izmenjenKucniAparat.setDimenzije(dimenzije);

            tableModel.izmeniKucniAparat(selektovaniRed, izmenjenKucniAparat);
            ocistiPolja();
        } else {
            JOptionPane.showMessageDialog(null, "Molimo Vas da izaberete kucni aparat za izmenu.");
        }
    }

    public void obrisiKucniAparat() {
        int selektovaniRed = kucniAparatiTable.getSelectedRow();
        KucniAparati obrisan = tableModel.getKucniAparat(selektovaniRed);

        if (selektovaniRed != -1) {
            tableModel.obrisiKucniAparat(selektovaniRed);
            quickSearchPanel.obrisiObjekat(obrisan);
        } else {
            JOptionPane.showMessageDialog(null, "Molimo Vas da izaberete kucni aparat za brisanje.");
        }
    }

    private void ocistiPolja() {
    	nazivField.setText("");
        cenaField.setText("");
        kategorijaField.setText("");
        modelField.setText("");
        opisField.setText("");
        bojaField.setText(""); 
        nominalnaSnagaField.setText(""); 
        dimenzijeField.setText("");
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

	public JTextField getBojaField() {
		return bojaField;
	}

	public JTextField getNominalnaSnagaField() {
		return nominalnaSnagaField;
	}

	public JTextField getDimenzijeField() {
		return dimenzijeField;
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

	public JTable getKucniAparatiTable() {
		return kucniAparatiTable;
	}

	public KucniAparatiTableModel getTableModel() {
		return tableModel;
	}
}
