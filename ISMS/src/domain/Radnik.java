package domain;

import swing.Searchable;

public class Radnik implements Searchable {
	
	private String ime;
	private String prezime;
	private String biografija;
	private double visinaPlate;
	
	public Radnik() {
		super();
	}

	public Radnik(String ime, String prezime, String biografija, double visinaPlate) {
		super();
		this.ime = ime;
		this.prezime = prezime;
		this.biografija = biografija;
		this.visinaPlate = visinaPlate;
	}

	public String getIme() {
		return ime;
	}

	public void setIme(String ime) {
		this.ime = ime;
	}

	public String getPrezime() {
		return prezime;
	}

	public void setPrezime(String prezime) {
		this.prezime = prezime;
	}

	public String getBiografija() {
		return biografija;
	}

	public void setBiografija(String biografija) {
		this.biografija = biografija;
	}

	public double getVisinaPlate() {
		return visinaPlate;
	}

	public void setVisinaPlate(double visinaPlate) {
		this.visinaPlate = visinaPlate;
	}
	
	public String toFileString() {
        return ime + " | " + prezime + " | " + biografija + " | " + visinaPlate;
    }

	@Override
	public String toString() {
		return "Radnik: " + ime + " " + prezime + ", Biografija: " + biografija + ", Visina plate: " + visinaPlate;
	}

	@Override
	public boolean matches(String query) {
		query = query.toLowerCase();
        return ime.toLowerCase().contains(query) ||
               prezime.toLowerCase().contains(query) ||
               biografija.toLowerCase().contains(query) ||
               Double.toString(visinaPlate).contains(query);
	}
}
