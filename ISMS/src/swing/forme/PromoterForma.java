package swing.forme;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JOptionPane;
import javax.swing.JTable;
import javax.swing.JTextArea;
import javax.swing.JTextField;

import domain.Promoter;
import swing.paneli.QuickSearchPanel;
import swing.tabele.PromoterTableModel;
import upis.Upisi;

public class PromoterForma {
	private JTextField imeField, prezimeField, visinaPlateField;
	private JTextArea biografijaField;
	private JCheckBox bolovanje, porodiljsko, neplaceno, studijsko, posebno, radnoOkruzenje, poslovniProcesi, komunikacija,
                      radnaOpterecenost, bezbednost, tehnologija;
    private JButton dodajButton, izmeniButton, obrisiButton;
    private JTable promoterTable;
    private PromoterTableModel tableModel;
    private ArrayList<String> odsustva;
    private ArrayList<String> primedbe;
    
    Upisi upisi = new Upisi();
    
    private QuickSearchPanel quickSearchPanel;

    public PromoterForma(QuickSearchPanel quickSearchPanel) {
    	this.quickSearchPanel = quickSearchPanel;
    	imeField = new JTextField(20);
    	prezimeField = new JTextField(20);
    	biografijaField = new JTextArea();
    	biografijaField.setRows(5);
    	biografijaField.setColumns(20);
    	visinaPlateField = new JTextField(20);
        bolovanje = new JCheckBox("Bolovanje");
        porodiljsko = new JCheckBox("Porodiljsko");
        neplaceno = new JCheckBox("Neplaceno");
        studijsko = new JCheckBox("Studijsko");
        posebno = new JCheckBox("Posebno");
        radnoOkruzenje = new JCheckBox("Radno okruzenje");
        poslovniProcesi = new JCheckBox("Poslovni procesi");
        komunikacija = new JCheckBox("Komunikacija");
        radnaOpterecenost = new JCheckBox("Radna opterecenost");
        bezbednost = new JCheckBox("Bezbednost");
        tehnologija = new JCheckBox("Tehnologija");
        
        odsustva = new ArrayList<String>();
        primedbe = new ArrayList<String>();

        dodajButton = new JButton("Dodaj");
        izmeniButton = new JButton("Izmeni");
        obrisiButton = new JButton("Obriši");

        tableModel = new PromoterTableModel();
        promoterTable = new JTable(tableModel);

        dodajButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
            	dodajPromotera();
            }
        });

        izmeniButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
            	izmeniPromotera();
            }
        });

        obrisiButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
            	obrisiPromotera();
            }
        });
    }

    public void dodajPromotera() {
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
        	if (bolovanje.isSelected()) {
        		odsustva.add(bolovanje.getText());
        	}
        	if (porodiljsko.isSelected()) {
        		odsustva.add(porodiljsko.getText());
        	}
        	if (neplaceno.isSelected()) {
        		odsustva.add(neplaceno.getText());
        	}
        	if (studijsko.isSelected()) {
        		odsustva.add(studijsko.getText());
        	}
        	if (posebno.isSelected()) {
        		odsustva.add(posebno.getText());
        	}
        
        	if (radnoOkruzenje.isSelected()) {
        		primedbe.add(radnoOkruzenje.getText());
        	}
        	if (poslovniProcesi.isSelected()) {
        		primedbe.add(poslovniProcesi.getText());
        	}
        	if (komunikacija.isSelected()) {
        		primedbe.add(komunikacija.getText());
        	}
        	if (radnaOpterecenost.isSelected()) {
        		primedbe.add(radnaOpterecenost.getText());
        	}
        	if (bezbednost.isSelected()) {
        		primedbe.add(bezbednost.getText());
        	}
        	if (tehnologija.isSelected()) {
        		primedbe.add(tehnologija.getText());
        	}

        	Promoter noviPromoter = new Promoter();
        	noviPromoter.setIme(ime);
        	noviPromoter.setPrezime(prezime);
        	noviPromoter.setBiografija(biografija);
        	noviPromoter.setVisinaPlate(visinaPlate);
        	noviPromoter.setOdsustva(odsustva);
        	noviPromoter.setPrimedbe(primedbe);
        
        	tableModel.dodajPromotera(noviPromoter);
        	quickSearchPanel.dodajObjekat(noviPromoter);
        	upisi.upisiObjekat("data/Objekti.txt", noviPromoter);
        	ocistiPolja();
        }
    }

    public void izmeniPromotera() {
        int selektovaniRed = promoterTable.getSelectedRow();
        
        odsustva.clear();
        primedbe.clear();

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
            if (bolovanje.isSelected()) {
            	odsustva.add(bolovanje.getText());
            }
            if (porodiljsko.isSelected()) {
            	odsustva.add(porodiljsko.getText());
            }
            if (neplaceno.isSelected()) {
            	odsustva.add(neplaceno.getText());
            }
            if (studijsko.isSelected()) {
            	odsustva.add(studijsko.getText());
            }
            if (posebno.isSelected()) {
            	odsustva.add(posebno.getText());
            }
            
            if (radnoOkruzenje.isSelected()) {
            	primedbe.add(radnoOkruzenje.getText());
            }
            if (poslovniProcesi.isSelected()) {
            	primedbe.add(poslovniProcesi.getText());
            }
            if (komunikacija.isSelected()) {
            	primedbe.add(komunikacija.getText());
            }
            if (radnaOpterecenost.isSelected()) {
            	primedbe.add(radnaOpterecenost.getText());
            }
            if (bezbednost.isSelected()) {
            	primedbe.add(bezbednost.getText());
            }
            if (tehnologija.isSelected()) {
            	primedbe.add(tehnologija.getText());
            }

            Promoter izmenjenPromoter = new Promoter();
            izmenjenPromoter.setIme(ime);
            izmenjenPromoter.setPrezime(prezime);
            izmenjenPromoter.setBiografija(biografija);
            izmenjenPromoter.setVisinaPlate(visinaPlate);
            izmenjenPromoter.setOdsustva(odsustva);
            izmenjenPromoter.setPrimedbe(primedbe);

            tableModel.izmeniPromotera(selektovaniRed, izmenjenPromoter);
            ocistiPolja();
        } else {
            JOptionPane.showMessageDialog(null, "Molimo Vas da izaberete promotera za izmenu.");
        }
    }

    public void obrisiPromotera() {
        int selektovaniRed = promoterTable.getSelectedRow();
        Promoter obrisan = tableModel.getPromotera(selektovaniRed);

        if (selektovaniRed != -1) {
            tableModel.obrisiPromotera(selektovaniRed);
            quickSearchPanel.obrisiObjekat(obrisan);
        } else {
            JOptionPane.showMessageDialog(null, "Molimo Vas da izaberete promotera za brisanje.");
        }
    }

    private void ocistiPolja() {
    	imeField.setText("");
        prezimeField.setText("");
        biografijaField.setText("");
        visinaPlateField.setText("");
        bolovanje.setSelected(false); 
        porodiljsko.setSelected(false); 
        neplaceno.setSelected(false); 
        studijsko.setSelected(false);
        posebno.setSelected(false); 
        radnoOkruzenje.setSelected(false); 
        poslovniProcesi.setSelected(false); 
        komunikacija.setSelected(false);
        radnaOpterecenost.setSelected(false); 
        bezbednost.setSelected(false);
        tehnologija.setSelected(false);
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

	public JCheckBox getBolovanje() {
		return bolovanje;
	}

	public JCheckBox getPorodiljsko() {
		return porodiljsko;
	}

	public JCheckBox getNeplaceno() {
		return neplaceno;
	}

	public JCheckBox getStudijsko() {
		return studijsko;
	}

	public JCheckBox getPosebno() {
		return posebno;
	}

	public JCheckBox getRadnoOkruzenje() {
		return radnoOkruzenje;
	}

	public JCheckBox getPoslovniProcesi() {
		return poslovniProcesi;
	}

	public JCheckBox getKomunikacija() {
		return komunikacija;
	}

	public JCheckBox getRadnaOpterecenost() {
		return radnaOpterecenost;
	}

	public JCheckBox getBezbednost() {
		return bezbednost;
	}

	public JCheckBox getTehnologija() {
		return tehnologija;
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

	public JTable getPromoterTable() {
		return promoterTable;
	}

	public PromoterTableModel getTableModel() {
		return tableModel;
	}

	public ArrayList<String> getOdsustva() {
		return odsustva;
	}

	public ArrayList<String> getPrimedbe() {
		return primedbe;
	}
}
