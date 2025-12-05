package ui.components;

import ui.main.MainFrame;
import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class NavigationPanel extends JPanel {

    public JButton shopAllBooksBtn, romanceBtn, historicalBtn, mysteryBtn, technologyBtn, classicBtn;

    private MainFrame mainFrame;
    private List<JButton> buttons = new ArrayList<>();

    private Color defaultColor = new Color(140, 110, 60);
    private Color selectedColor = new Color(204, 150, 0); // dark orange

    public NavigationPanel(MainFrame parentFrame) {
        this.mainFrame = parentFrame;

        setLayout(new FlowLayout(FlowLayout.CENTER, 20, 15));
        setBackground(new Color(245, 240, 234));

        shopAllBooksBtn = createButton("Shop All Books");
        romanceBtn = createButton("Romance");
        historicalBtn = createButton("Historical");
        mysteryBtn = createButton("Mystery");
        technologyBtn = createButton("Technology");
        classicBtn = createButton("Classic Literature");

        add(shopAllBooksBtn);
        add(romanceBtn);
        add(historicalBtn);
        add(mysteryBtn);
        add(technologyBtn);
        add(classicBtn);

        buttons.add(shopAllBooksBtn);
        buttons.add(romanceBtn);
        buttons.add(historicalBtn);
        buttons.add(mysteryBtn);
        buttons.add(technologyBtn);
        buttons.add(classicBtn);

        // Button actions
        shopAllBooksBtn.addActionListener(e -> {
            mainFrame.getBookPage().displayBooks(mainFrame.getBookPage().getAllBooks());
            mainFrame.showBooksPage();
            setSelectedButton(shopAllBooksBtn);
        });
        romanceBtn.addActionListener(e -> filterByCategory("Romance", romanceBtn));
        historicalBtn.addActionListener(e -> filterByCategory("Historical", historicalBtn));
        mysteryBtn.addActionListener(e -> filterByCategory("Mystery", mysteryBtn));
        technologyBtn.addActionListener(e -> filterByCategory("Technology", technologyBtn));
        classicBtn.addActionListener(e -> filterByCategory("Classic Literature", classicBtn));

        // IMPORTANT: Clear selection on initialization
        clearSelection();
    }

    private JButton createButton(String text) {
        JButton btn = new JButton(text);
        btn.setFont(new Font("Serif", Font.BOLD, 16));
        btn.setBackground(defaultColor);
        btn.setForeground(Color.WHITE);
        btn.setBorder(BorderFactory.createEmptyBorder(8, 20, 8, 20));
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));

        // RECTANGULAR BUTTON
        btn.setFocusPainted(false);
        btn.setContentAreaFilled(true); // opaque
        btn.setBorderPainted(false);
        btn.setOpaque(true);

        return btn;
    }

    public void setSelectedButton(JButton selectedBtn) {
        for (JButton btn : buttons) {
            btn.setBackground(btn == selectedBtn ? selectedColor : defaultColor);
        }
    }

    private void filterByCategory(String category, JButton btn) {
        if (mainFrame == null) return;

        if ("All".equalsIgnoreCase(category) || "Shop All Books".equalsIgnoreCase(category)) {
            mainFrame.displayAllBooks();
        } else {
            mainFrame.displayBooksByCategoryName(category);
        }

        setSelectedButton(btn);
    }

    public void clearSelection() {
        for (JButton btn : buttons) {
            btn.setBackground(defaultColor);
        }
    }
}