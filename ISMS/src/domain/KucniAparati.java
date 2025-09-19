package domain;

public class KucniAparati extends Proizvod {

	private String boja;
	private double nominalnaSnaga;
	private String dimenzije;
	
	public KucniAparati() {
		super();
	}
	
	public KucniAparati(String naziv, double cena, String kategorija, String model, String opis, String boja, double nominalnaSnaga, String dimenzije) {
		super(naziv, cena, kategorija, model, opis);
		this.boja = boja;
		this.nominalnaSnaga = nominalnaSnaga;
		this.dimenzije = dimenzije;
	}

	public String getBoja() {
		return boja;
	}

	public void setBoja(String boja) {
		this.boja = boja;
	}

	public double getNominalnaSnaga() {
		return nominalnaSnaga;
	}

	public void setNominalnaSnaga(double nominalnaSnaga) {
		this.nominalnaSnaga = nominalnaSnaga;
	}

	public String getDimenzije() {
		return dimenzije;
	}

	public void setDimenzije(String dimenzije) {
		this.dimenzije = dimenzije;
	}
	
	@Override
    public String toFileString() {
        return super.toFileString() + " | " + nominalnaSnaga + " | " + boja + " | " + dimenzije;
    }
	
	@Override
    public String toString() {
        return super.toString() + ", Nominalna snaga: " + nominalnaSnaga + ", Boja: " + boja + ", Dimenzije: " + dimenzije;
    }
	
	@Override
    public boolean matches(String query) {
        return super.matches(query) || boja.toString().contains(query) || 
        		                       Double.toString(nominalnaSnaga).contains(query) ||
        		                       dimenzije.toString().contains(query);
    }
}
