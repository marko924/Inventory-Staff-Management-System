package domain;

import java.time.LocalDate;

public class Direktor extends Radnik {
	
	private LocalDate krajMandata;  

	public Direktor() {
		super();
	}

	public Direktor(String ime, String prezime, String biografija, double visinaPlate, LocalDate krajMandata) {
		super(ime, prezime, biografija, visinaPlate);
		this.krajMandata = krajMandata;
	}

	public LocalDate getKrajMandata() {
		return krajMandata;
	}

	public void setKrajMandata(LocalDate krajMandata) {
		this.krajMandata = krajMandata;
	}
	
	public void vazenjeZvanjaDirektora() {  
		if(krajMandata.isBefore(LocalDate.now()) || krajMandata.isEqual(LocalDate.now())) {
			System.out.println("Vazenje zvanja direktora je isteklo.");
		}else {
			System.out.println("Vazenje zvanja direktora nije isteklo.");
		}
	}
	
	@Override
    public String toFileString() {
        return super.toFileString() + " | " + krajMandata;
    }
	
	@Override
    public String toString() {
        return super.toString() + ", Kraj mandata: " + krajMandata;
    }
	
	@Override
    public boolean matches(String query) {
        return super.matches(query) || krajMandata.toString().contains(query);
    }
}
