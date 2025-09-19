package upis;

import java.io.IOException;
import java.io.PrintWriter;
import java.io.FileWriter;
import java.io.BufferedWriter;

import domain.Direktor;
import domain.KucniAparati;
import domain.KvarljivProizvod;
import domain.Proizvod;
import domain.Promoter;
import domain.Radnik;

public class Upisi {
	
	String prethodniTip;

    public Upisi() {
        
    }

    public void upisiObjekat(String nazivFajla, Object obj) {
        String trenutniTip = obj.getClass().getSimpleName();

        try (PrintWriter out = new PrintWriter(new BufferedWriter(new FileWriter(nazivFajla, true)))) {
            if (!trenutniTip.equals(prethodniTip)) {
                out.println("$");
            }

            if (obj instanceof Radnik) {
                out.println(((Radnik) obj).toFileString());
            } else if (obj instanceof Direktor) {
                out.println(((Direktor) obj).toFileString());
            } else if (obj instanceof Promoter) {
                out.println(((Promoter) obj).toFileString());
            } else if (obj instanceof Proizvod) {
                out.println(((Proizvod) obj).toFileString());
            } else if (obj instanceof KvarljivProizvod) {
                out.println(((KvarljivProizvod) obj).toFileString());
            } else if (obj instanceof KucniAparati) {
                out.println(((KucniAparati) obj).toFileString());
            }

            prethodniTip = trenutniTip;
        } catch (IOException e) {
            System.err.println("Greska prilikom upisa u fajl: " + e.getMessage());
        }
    }
}
