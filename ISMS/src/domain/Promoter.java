package domain;

import java.util.ArrayList;

public class Promoter extends Radnik {
	
	private ArrayList<String> odsustva;
	private ArrayList<String> primedbe;
	
	public Promoter() {
		super();
	}

	public Promoter(ArrayList<String> odsustva, ArrayList<String> primedbe, String ime, String prezime, String biografija, double visinaPlate) {
		super(ime, prezime, biografija, visinaPlate);
		this.odsustva = odsustva;
		this.primedbe = primedbe;
	}

	public ArrayList<String> getOdsustva() {
		return odsustva;
	}

	public void setOdsustva(ArrayList<String> odsustva) {
		this.odsustva = odsustva;
	}

	public ArrayList<String> getPrimedbe() {
		return primedbe;
	}

	public void setPrimedbe(ArrayList<String> primedbe) {
		this.primedbe = primedbe;
	}
	
	@Override
    public String toFileString() {
        return super.toFileString() + " | " + odsustva + " | " + primedbe;
    }
	
	 @Override
	 public String toString() {
	    return super.toString() + ", Odsustva: " + odsustva + ", Primedbe: " + primedbe;
	 }
	
	@Override
    public boolean matches(String query) {
        return super.matches(query) || odsustva.toString().contains(query) || primedbe.toString().contains(query);
    }
}
