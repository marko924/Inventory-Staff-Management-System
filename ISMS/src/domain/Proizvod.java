package domain;

import swing.Searchable;

public class Proizvod implements Searchable {
	
	private String naziv;
	private double cena;
	private String kategorija;
	private String model;
	private String opis;
	
	public Proizvod() {
		super();
	}

	public Proizvod(String naziv, double cena, String kategorija, String model, String opis) {
		super();
		this.naziv = naziv;
		this.cena = cena;
		this.kategorija = kategorija;
		this.model = model;
		this.opis = opis;
	}

	public String getNaziv() {
		return naziv;
	}

	public void setNaziv(String naziv) {
		this.naziv = naziv;
	}

	public double getCena() {
		return cena;
	}

	public void setCena(double cena) {
		this.cena = cena;
	}

	public String getKategorija() {
		return kategorija;
	}

	public void setKategorija(String kategorija) {
		this.kategorija = kategorija;
	}

	public String getModel() {
		return model;
	}

	public void setModel(String model) {
		this.model = model;
	}

	public String getOpis() {
		return opis;
	}

	public void setOpis(String opis) {
		this.opis = opis;
	}
	
	public String toFileString() {
        return naziv + " | " + cena + " | " + kategorija + " | " + model + " | " + opis;
    }
	
	@Override
    public String toString() {
        return "Proizvod: " + naziv + ", Cena: " + cena + ", Kategorija: " + kategorija + ", Model: " + model + ", Opis: " + opis;
    }
	
	@Override
	public boolean matches(String query) {
		query = query.toLowerCase();
        return naziv.toLowerCase().contains(query) ||
               kategorija.toLowerCase().contains(query) ||
               model.toLowerCase().contains(query) ||
               Double.toString(cena).contains(query) ||
               opis.toLowerCase().contains(query);
	}
}
