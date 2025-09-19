package swing.forme;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JButton;
import javax.swing.JOptionPane;
import javax.swing.JTable;
import javax.swing.JTextArea;
import javax.swing.JTextField;

import domain.Radnik;
import swing.paneli.QuickSearchPanel;
import swing.tabele.RadnikTableModel;
import upis.Upisi;

public class RadnikForma {
	
	private JTextField imeField, prezimeField, visinaPlateField;
	private JTextArea biografijaField;
    private JButton dodajButton, izmeniButton, obrisiButton;
    private JTable radnikTable;
    private RadnikTableModel tableModel;
    
    Upisi upisi = new Upisi();
    
    private QuickSearchPanel quickSearchPanel;

    public RadnikForma(QuickSearchPanel quickSearchPanel) {
    	
        this.quickSearchPanel = quickSearchPanel;
    	
    	imeField = new JTextField(20);
    	prezimeField = new JTextField(20);
    	biografijaField = new JTextArea();
    	biografijaField.setRows(5);
    	biografijaField.setColumns(20);
    	visinaPlateField = new JTextField(20);

        dodajButton = new JButton("Dodaj");
        izmeniButton = new JButton("Izmeni");
        obrisiButton = new JButton("Obriši");

        tableModel = new RadnikTableModel();
        radnikTable = new JTable(tableModel);

        dodajButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
            	dodajRadnika();
            }
        });

        izmeniButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
            	izmeniRadnika();
            }
        });

        obrisiButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
            	obrisiRadnika();
            }
        });
    }

    public void dodajRadnika() {
    	if(imeField.getText().isEmpty() || prezimeField.getText().isEmpty() || biografijaField.getText().isEmpty() || 
    			visinaPlateField.getText().isEmpty()) {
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
        
        	Radnik noviRadnik = new Radnik();
        	noviRadnik.setIme(ime);
        	noviRadnik.setPrezime(prezime);
        	noviRadnik.setBiografija(biografija);
        	noviRadnik.setVisinaPlate(visinaPlate);
                
        
        	tableModel.dodajRadnika(noviRadnik);
        	quickSearchPanel.dodajObjekat(noviRadnik);
        	upisi.upisiObjekat("data/Objekti.txt", noviRadnik);
        	ocistiPolja();
        }
        
    }

    public void izmeniRadnika() {
        int selektovaniRed = radnikTable.getSelectedRow();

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

            Radnik izmenjenRadnik = new Radnik();
            izmenjenRadnik.setIme(ime);
            izmenjenRadnik.setPrezime(prezime);
            izmenjenRadnik.setBiografija(biografija);
            izmenjenRadnik.setVisinaPlate(visinaPlate);

            tableModel.izmeniRadnika(selektovaniRed, izmenjenRadnik);
            ocistiPolja();
        } else {
            JOptionPane.showMessageDialog(null, "Molimo Vas da izaberete radnika za izmenu.");
        }
    }

    public void obrisiRadnika() {
        int selektovaniRed = radnikTable.getSelectedRow();
        Radnik obrisan = tableModel.getRadnika(selektovaniRed);

        if (selektovaniRed != -1) {
            tableModel.obrisiRadnika(selektovaniRed);
            quickSearchPanel.obrisiObjekat(obrisan);
        } else {
            JOptionPane.showMessageDialog(null, "Molimo Vas da izaberete radnika za brisanje.");
        }
    }

    private void ocistiPolja() {
    	imeField.setText("");
        prezimeField.setText("");
        biografijaField.setText("");
        visinaPlateField.setText("");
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

	public JButton getDodajButton() {
		return dodajButton;
	}

	public JButton getIzmeniButton() {
		return izmeniButton;
	}

	public JButton getObrisiButton() {
		return obrisiButton;
	}

	public JTable getRadnikTable() {
		return radnikTable;
	}

	public RadnikTableModel getTableModel() {
		return tableModel;
	}
}
