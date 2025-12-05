package ui.components;

import ui.main.MainFrame;

import javax.swing.*;
import java.awt.*;

public class SearchBarPanel extends JPanel {

    private JTextField searchField;
    private JButton searchBtn;
    private MainFrame mainFrame;

    public SearchBarPanel(MainFrame mainFrame) {
        this.mainFrame = mainFrame;

        setLayout(new BorderLayout());
        setBackground(new Color(245, 240, 234));
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        searchField = new JTextField();
        searchField.setFont(new Font("Serif", Font.PLAIN, 16));
        searchField.setBorder(BorderFactory.createTitledBorder("Search a Book"));

        searchBtn = new JButton("Search");
        searchBtn.setBackground(new Color(140, 110, 60));
        searchBtn.setForeground(Color.WHITE);
        searchBtn.setFocusPainted(false);

        // Layout
        add(searchField, BorderLayout.CENTER);
        add(searchBtn, BorderLayout.EAST);

        // Action listener
        searchBtn.addActionListener(e -> performSearch());
        searchField.addActionListener(e -> performSearch()); // press Enter
    }

    private void performSearch() {
        String query = searchField.getText().trim();
        
        if (query.isEmpty()) {
            // Empty search -> show all books
            mainFrame.searchBooks(null); // or pass empty string
        } else {
            mainFrame.searchBooks(query); // normal search
        }

        mainFrame.showBooksPage(); // switch to books page
    }

}
