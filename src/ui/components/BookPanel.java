package ui.components;

import model.Book;

import javax.imageio.ImageIO;
import javax.swing.*;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.net.URL;

public class BookPanel extends JPanel {
    public BookPanel(Book book) {
        setLayout(new BorderLayout());
        setPreferredSize(new Dimension(220, 300));
        setBorder(BorderFactory.createLineBorder(Color.LIGHT_GRAY, 1));
        setBackground(Color.WHITE);

        // ---------- Book Image ----------
        JLabel imageLabel = new JLabel();
        imageLabel.setHorizontalAlignment(SwingConstants.CENTER);
        loadBookImage(imageLabel, book.getImagePath(), 180, 180);
        add(imageLabel, BorderLayout.NORTH);

        // ---------- Book Info ----------
        JPanel infoPanel = new JPanel();
        infoPanel.setLayout(new BoxLayout(infoPanel, BoxLayout.Y_AXIS));
        infoPanel.setBackground(Color.WHITE);

        JLabel titleLabel = new JLabel(book.getTitle());
        titleLabel.setFont(new Font("Serif", Font.BOLD, 14));
        titleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel authorLabel = new JLabel("by " + book.getAuthor());
        authorLabel.setFont(new Font("Serif", Font.PLAIN, 12));
        authorLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel priceLabel = new JLabel("$" + book.getPrice());
        priceLabel.setFont(new Font("Serif", Font.PLAIN, 14));
        priceLabel.setForeground(new Color(85, 60, 30));
        priceLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        JButton addToCartBtn = new JButton("Add to Cart");
        addToCartBtn.setAlignmentX(Component.CENTER_ALIGNMENT);

        infoPanel.add(titleLabel);
        infoPanel.add(authorLabel);
        infoPanel.add(priceLabel);
        infoPanel.add(Box.createRigidArea(new Dimension(0,5)));
        infoPanel.add(addToCartBtn);

        add(infoPanel, BorderLayout.CENTER);
    }

    private void loadBookImage(JLabel target, String path, int width, int height) {
        URL u = getClass().getResource(path);
        if (u != null) {
            try {
                BufferedImage src = ImageIO.read(u);
                Image scaled = src.getScaledInstance(width, height, Image.SCALE_SMOOTH);
                target.setIcon(new ImageIcon(scaled));
            } catch (IOException e) {
                System.out.println("Error loading book image: " + path);
            }
        } else {
            System.out.println("Book image not found: " + path);
        }
    }
}
