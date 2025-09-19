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

import domain.Direktor;
import swing.paneli.QuickSearchPanel;
import swing.tabele.DirektorTableModel;
import upis.Upisi;

public class DirektorForma {
	private JTextField imeField, prezimeField, visinaPlateField;
	private JTextArea biografijaField;
	private JFormattedTextField krajMandataField;
    private JButton dodajButton, izmeniButton, obrisiButton;
    private JTable direktorTable;
    private DirektorTableModel tableModel;
    
    Upisi upisi = new Upisi();
    
    private QuickSearchPanel quickSearchPanel;

    public DirektorForma(QuickSearchPanel quickSearchPanel) {
    	
    	this.quickSearchPanel = quickSearchPanel;
    	
    	imeField = new JTextField(20);
    	prezimeField = new JTextField(20);
    	biografijaField = new JTextArea();
    	biografijaField.setRows(5);
    	biografijaField.setColumns(20);
    	visinaPlateField = new JTextField(20);
    	krajMandataField = new JFormattedTextField(new SimpleDateFormat("dd.MM.yyyy"));
    	krajMandataField.setColumns(20);
    	

        dodajButton = new JButton("Dodaj");
        izmeniButton = new JButton("Izmeni");
        obrisiButton = new JButton("Obriši");

        tableModel = new DirektorTableModel();
        direktorTable = new JTable(tableModel);

        dodajButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
            	dodajDirektora();
            }
        });

        izmeniButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
            	izmeniDirektora();
            }
        });

        obrisiButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
            	obrisiDirektora();
            }
        });
    }

    public void dodajDirektora() {
    	if(imeField.getText().isEmpty() || prezimeField.getText().isEmpty() || biografijaField.getText().isEmpty() || 
    			visinaPlateField.getText().isEmpty() || krajMandataField.getText().isEmpty()) {
            JOptionPane.showMessageDialog(null, "Morate uneti podatke u sva polja!");
        } else {
        	String ime = imeField.getText();
        	String prezime = prezimeField.getText();
        	String biografija = biografijaField.getText();
        	double visinaPlate; 
        	try {
                visinaPlate = Double.parseDouble(visinaPlateField.getText());
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(null, "Visina plate mora biti broj!");
                return;
            }
        	LocalDate krajMandata;
        	try {
        		DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("dd.MM.yyyy");
        		krajMandata = LocalDate.parse(krajMandataField.getText(), dateFormatter);
        	} catch (DateTimeParseException e) {
        		JOptionPane.showMessageDialog(null, "Unesite datum u ispravnom formatu (dd.MM.yyyy).");
        		return;
        	}
        
        	Direktor noviDirektor = new Direktor();
        	noviDirektor.setIme(ime);
        	noviDirektor.setPrezime(prezime);
        	noviDirektor.setBiografija(biografija);
        	noviDirektor.setVisinaPlate(visinaPlate);
        	noviDirektor.setKrajMandata(krajMandata);
        
        	tableModel.dodajDirektora(noviDirektor);
        	quickSearchPanel.dodajObjekat(noviDirektor);
        	upisi.upisiObjekat("data/Objekti.txt", noviDirektor);
        	ocistiPolja();
        }
    }
    
    public void izmeniDirektora() {
        int selektovaniRed = direktorTable.getSelectedRow();

        if (selektovaniRed != -1) {
        	String ime = imeField.getText();
        	String prezime = prezimeField.getText();
            String biografija = biografijaField.getText();
            double visinaPlate; 
        	try {
                visinaPlate = Double.parseDouble(visinaPlateField.getText());
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(null, "Visina plate mora biti broj!");
                return;
            }
            LocalDate krajMandata;
            try {
                DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("dd.MM.yyyy");
                krajMandata = LocalDate.parse(krajMandataField.getText(), dateFormatter);
            } catch (DateTimeParseException e) {
                JOptionPane.showMessageDialog(null, "Unesite datum u ispravnom formatu (dd.MM.yyyy).");
                return;
            }
            
            Direktor izmenjenDirektor = new Direktor();
            izmenjenDirektor.setIme(ime);
            izmenjenDirektor.setPrezime(prezime);
            izmenjenDirektor.setBiografija(biografija);
            izmenjenDirektor.setVisinaPlate(visinaPlate);
            izmenjenDirektor.setKrajMandata(krajMandata);

            tableModel.izmeniDirektora(selektovaniRed, izmenjenDirektor);
            ocistiPolja();
        } else {
            JOptionPane.showMessageDialog(null, "Molimo Vas da izaberete direktora za izmenu.");
        }
    }

    public void obrisiDirektora() {
        int selektovaniRed = direktorTable.getSelectedRow();
        Direktor obrisan = tableModel.getDirektora(selektovaniRed);

        if (selektovaniRed != -1) {
            tableModel.obrisiDirektora(selektovaniRed);
            quickSearchPanel.obrisiObjekat(obrisan);
        } else {
            JOptionPane.showMessageDialog(null, "Molimo Vas da izaberete direktora za brisanje.");
        }
    }

    private void ocistiPolja() {
    	imeField.setText("");
        prezimeField.setText("");
        biografijaField.setText("");
        visinaPlateField.setText("");
        krajMandataField.setText(null);
    }

	public JTextField getImeField() {
		return imeField;
	}

	public JTextField getPrezimeField() {
		return prezimeField;
	}

	public JTextField getVisinaPlateField() {
		return visinaPlateField;
	}

	public JTextArea getBiografijaField() {
		return biografijaField;
	}

	public JFormattedTextField getKrajMandataField() {
		return krajMandataField;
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

	public JTable getDirektorTable() {
		return direktorTable;
	}

	public DirektorTableModel getTableModel() {
		return tableModel;
	}
}
