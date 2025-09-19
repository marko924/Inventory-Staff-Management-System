package citanje;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;

public class CitanjeIzFajla {

	public CitanjeIzFajla() {
		super();
	}
	public static String readFileAsString(String filePath) {
        String content = "";
        try {
            content = new String(Files.readAllBytes(Paths.get(filePath)));
            System.out.println(content);
        } catch (IOException e) {
            e.printStackTrace();
        }
        return content;
    }
}
