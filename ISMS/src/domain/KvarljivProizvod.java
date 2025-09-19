package domain;

import java.time.LocalDate;

public class KvarljivProizvod extends Proizvod {
	
	private LocalDate rokTrajanja;   
	private String uputstvoZaSkladistenje;
	
	public KvarljivProizvod() {
		super();
	}

	public KvarljivProizvod(String naziv, double cena, String kategorija, String model, String opis, LocalDate rokTrajanja, String uputstvoZaSkladistenje) {
		super(naziv, cena, kategorija, model, opis);
		this.rokTrajanja = rokTrajanja;
		this.uputstvoZaSkladistenje = uputstvoZaSkladistenje;
	}

	public LocalDate getRokTrajanja() {
		return rokTrajanja;
	}

	public void setRokTrajanja(LocalDate rokTrajanja) {
		this.rokTrajanja = rokTrajanja;
	}

	public String getUputstvoZaSkladistenje() {
		return uputstvoZaSkladistenje;
	}

	public void setUputstvoZaSkladistenje(String uputstvoZaSkladistenje) {
		this.uputstvoZaSkladistenje = uputstvoZaSkladistenje;
	}
	
	@Override
    public String toFileString() {
        return super.toFileString() + " | " + rokTrajanja + " | " + uputstvoZaSkladistenje;
    }
	
	@Override
    public String toString() {
        return super.toString() + ", Rok trajanja: " + rokTrajanja + ", Uputstvo za skladištenje: " + uputstvoZaSkladistenje;
    }
	
	@Override
    public boolean matches(String query) {
        return super.matches(query) || rokTrajanja.toString().contains(query) || uputstvoZaSkladistenje.toString().contains(query);
    }
}
