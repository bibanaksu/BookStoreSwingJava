package ui.components;

import ui.main.MainFrame;

import javax.imageio.ImageIO;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.FocusAdapter;
import java.awt.event.FocusEvent;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.net.URL;

public class HeaderPanel extends JPanel {

    public final JTextField searchField;
    public final RoundedButton searchBtn;
    public final JButton homeBtn;
    public final JButton cartBtn;
    public final JButton accountBtn;
    private final JLabel logoLabel;
    private final JLabel cartBadge;

    private final MainFrame mainFrame;

    public HeaderPanel(MainFrame mainFrame) {
        this.mainFrame = mainFrame;

        setLayout(new BorderLayout());
        setBackground(new Color(0xF5F0EA));
        setBorder(new EmptyBorder(8, 18, 8, 18));

        // ---------- LEFT: LOGO ----------
        logoLabel = new JLabel();
        logoLabel.setPreferredSize(new Dimension(200, 60));
        loadLogo("/resources/logo.png");
        add(logoLabel, BorderLayout.WEST);

        // ---------- CENTER: SEARCH ----------
        JPanel center = new JPanel(new GridBagLayout());
        center.setOpaque(false);

        // TEXT FIELD WITH PLACEHOLDER
        searchField = new JTextField();
        searchField.setFont(new Font("Serif", Font.PLAIN, 16));
        searchField.setBorder(null);
        setPlaceholderText();

        searchField.addFocusListener(new FocusAdapter() {
            @Override
            public void focusGained(FocusEvent e) {
                if (searchField.getForeground().equals(Color.GRAY)) {
                    searchField.setForeground(Color.BLACK);
                    searchField.setText("");
                }
            }

            @Override
            public void focusLost(FocusEvent e) {
                if (searchField.getText().trim().isEmpty()) {
                    setPlaceholderText();
                }
            }
        });

        // SEARCH BUTTON
        searchBtn = new RoundedButton("Search");
        searchBtn.setPreferredSize(new Dimension(90, 32));
        searchBtn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        searchBtn.addActionListener(e -> runSearch());
        searchField.addActionListener(e -> runSearch());

        // ROUNDED PANEL WITH CC9600 BORDER
        RoundedPanel searchBox = new RoundedPanel(22, new Color(255, 255, 250));
        searchBox.setLayout(new BorderLayout(8, 0));
        searchBox.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(0xCC9600), 2),
                BorderFactory.createEmptyBorder(6, 10, 6, 10)
        ));
        searchBox.setPreferredSize(new Dimension(520, 44));

        searchBox.add(searchField, BorderLayout.CENTER);
        searchBox.add(searchBtn, BorderLayout.EAST);

        center.add(searchBox);
        add(center, BorderLayout.CENTER);

        // ---------- RIGHT ICONS ----------
        JPanel right = new JPanel(new FlowLayout(FlowLayout.RIGHT, 18, 0));
        right.setOpaque(false);

        homeBtn = createIconButton("/images/home.png", "Home");
        cartBtn = createIconButton("/images/shopping_cart_24dp_1F1F1F_FILL0_wght400_GRAD0_opsz24.png", "Cart");
        accountBtn = createIconButton("/images/account.png", "Account");

        homeBtn.addActionListener(e -> mainFrame.showHomePage());
        accountBtn.addActionListener(e -> mainFrame.showAccountPage());

        homeBtn.setFocusPainted(false);
        homeBtn.setBorderPainted(false);
        homeBtn.setContentAreaFilled(false);

        cartBtn.setFocusPainted(false);
        cartBtn.setBorderPainted(false);
        cartBtn.setContentAreaFilled(false);

        accountBtn.setFocusPainted(false);
        accountBtn.setBorderPainted(false);
        accountBtn.setContentAreaFilled(false);

        // CART BADGE
        JLayeredPane cartLayer = new JLayeredPane();
        cartLayer.setPreferredSize(new Dimension(70, 40));
        cartBtn.setBounds(0, 0, 70, 40);
        cartLayer.add(cartBtn, JLayeredPane.DEFAULT_LAYER);

        cartBadge = new JLabel("0", SwingConstants.CENTER);
        cartBadge.setFont(new Font("Serif", Font.BOLD, 12));
        cartBadge.setForeground(Color.WHITE);
        cartBadge.setOpaque(true);
        cartBadge.setBackground(Color.RED);
        cartBadge.setBorder(BorderFactory.createEmptyBorder(2, 6, 2, 6));
        cartBadge.setBounds(45, 0, 20, 20);
        cartBadge.setVisible(false);
        cartLayer.add(cartBadge, JLayeredPane.PALETTE_LAYER);

        right.add(homeBtn);
        right.add(cartLayer);
        right.add(accountBtn);

        add(right, BorderLayout.EAST);
    }

    private void runSearch() {
        String query = searchField.getText().trim();
        if (searchField.getForeground().equals(Color.GRAY) || query.isEmpty()) {
            mainFrame.searchBooks("");
        } else {
            mainFrame.searchBooks(query);
        }
        mainFrame.showBooksPage();
    }

    private void loadLogo(String resourcePath) {
        try {
            URL url = getClass().getResource(resourcePath);
            if (url != null) {
                BufferedImage src = ImageIO.read(url);
                Image scaled = src.getScaledInstance(160, 50, Image.SCALE_SMOOTH);
                logoLabel.setIcon(new ImageIcon(scaled));
            } else {
                logoLabelFallback();
            }
        } catch (IOException ex) {
            logoLabelFallback();
        }
    }

    private void logoLabelFallback() {
        logoLabel.setText("LIBRIS");
        logoLabel.setFont(new Font("Serif", Font.BOLD, 28));
    }

    private JButton createIconButton(String iconResource, String text) {
        JButton b = new JButton();
        b.setLayout(new BorderLayout(4, 0));
        b.setOpaque(false);
        b.setContentAreaFilled(false);
        b.setBorder(BorderFactory.createEmptyBorder(4, 6, 4, 6));
        b.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));

        JLabel iconLabel = new JLabel();
        URL u = getClass().getResource(iconResource);
        if (u != null) {
            try {
                BufferedImage img = ImageIO.read(u);
                Image s = img.getScaledInstance(28, 28, Image.SCALE_SMOOTH);
                iconLabel.setIcon(new ImageIcon(s));
            } catch (IOException ignored) {}
        }

        JLabel txt = new JLabel(text);
        txt.setFont(new Font("Serif", Font.PLAIN, 14));

        b.add(iconLabel, BorderLayout.WEST);
        b.add(txt, BorderLayout.CENTER);
        return b;
    }

    public void updateCartCount(int count) {
        cartBadge.setVisible(count > 0);
        cartBadge.setText(String.valueOf(count));
    }

    private void setPlaceholderText() {
        searchField.setForeground(Color.GRAY);
        searchField.setText("Search a Book");
    }

    public void resetSearchField() {
        setPlaceholderText();
    }
}
