package swing.paneli;

import java.awt.BorderLayout;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;

import swing.Searchable;
import swing.tabele.SearchResaultTableModel;

public class QuickSearchPanel extends JPanel {
    private static final long serialVersionUID = 1L;
    private JTextField searchField;
    private JTable resultTable;
    private SearchResaultTableModel tableModel;
    public List<Searchable> allObjects;

    public QuickSearchPanel() {
    	allObjects = new ArrayList<>();
    	
        // Inicijalizacija ostalih komponenti, kao što ste već implementirali

        searchField = new JTextField();
        searchField.addKeyListener(new KeyAdapter() {
            public void keyReleased(KeyEvent e) {
                String query = searchField.getText();
                List<Searchable> results = searchObjects(query);
                tableModel.setObjects(results);
            }
        });

        tableModel = new SearchResaultTableModel(new ArrayList<>());
        resultTable = new JTable(tableModel);
        
        setLayout(new BorderLayout());

        add(searchField, BorderLayout.NORTH);
        add(new JScrollPane(resultTable), BorderLayout.CENTER);
    }

    private List<Searchable> searchObjects(String query) {
        List<Searchable> results = new ArrayList<>();
        for (Searchable obj : allObjects) {
            if (obj.matches(query)) {
                results.add(obj);
            }
        }
        return results;
    }
    
    public void dodajObjekat(Searchable objekat) {
        allObjects.add(objekat);
    }
    
    public void obrisiObjekat(Searchable objekat) {
    	allObjects.remove(objekat);
    }
    
}