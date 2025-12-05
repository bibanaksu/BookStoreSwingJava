package ui.pages;

import ui.main.MainFrame;
import model.Book;
import dao.BookDAO;
import ui.components.RoundedButton;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class ProductDetailPanel extends JPanel {

    private MainFrame mainFrame;
    private Book book;
    private BookDAO bookDAO;

    public ProductDetailPanel(MainFrame frame, Book book) {
        this.mainFrame = frame;
        this.bookDAO = new BookDAO();

        // Fetch updated book from database
        Book dbBook = bookDAO.getBookById(book.getId());
        this.book = dbBook != null ? dbBook : book;

        setLayout(new BorderLayout());
        setBackground(new Color(245, 240, 234));

        JPanel container = new JPanel();
        container.setLayout(new BoxLayout(container, BoxLayout.X_AXIS));
        container.setBorder(new EmptyBorder(40, 40, 40, 40));
        container.setOpaque(false);

        // Left rectangle
        JPanel leftRect = new JPanel();
        leftRect.setPreferredSize(new Dimension(120, 0));
        leftRect.setBackground(new Color(230, 220, 210));
        container.add(leftRect);

        container.add(Box.createRigidArea(new Dimension(40, 0)));

        // Book image
        JLabel imageLabel = new JLabel();
        imageLabel.setPreferredSize(new Dimension(300, 420));
        try {
            ImageIcon icon = new ImageIcon(getClass().getResource(book.getImagePath()));
            Image scaled = icon.getImage().getScaledInstance(300, 420, Image.SCALE_SMOOTH);
            imageLabel.setIcon(new ImageIcon(scaled));
        } catch (Exception e) {
            imageLabel.setText("No Image");
            imageLabel.setHorizontalAlignment(SwingConstants.CENTER);
        }
        container.add(imageLabel);

        container.add(Box.createRigidArea(new Dimension(40, 0)));

        // Info section
        JPanel info = new RoundedPanel(20, new Color(255, 250, 240));
        info.setLayout(new BoxLayout(info, BoxLayout.Y_AXIS));
        info.setOpaque(false);
        info.setBorder(new EmptyBorder(20, 20, 20, 20));

        JLabel titleLabel = new JLabel("<html><h1>" + book.getTitle() + "</h1></html>");
        titleLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        info.add(titleLabel);

        JLabel category = new JLabel("Category: " + (book.getCategory() != null ? book.getCategory() : "N/A"));
        category.setFont(new Font("Serif", Font.ITALIC, 16));
        category.setForeground(new Color(90, 60, 30));
        category.setAlignmentX(Component.LEFT_ALIGNMENT);
        info.add(category);

        JLabel aboutTitle = new JLabel("<html><h2>About This Book</h2></html>");
        aboutTitle.setAlignmentX(Component.LEFT_ALIGNMENT);
        info.add(aboutTitle);

        JTextArea description = new JTextArea(
                book.getDescription() != null ? book.getDescription() : "No description available."
        );
        description.setWrapStyleWord(true);
        description.setLineWrap(true);
        description.setEditable(false);
        description.setFont(new Font("Serif", Font.PLAIN, 15));
        description.setBackground(new Color(255, 250, 240));
        description.setBorder(new EmptyBorder(10, 0, 10, 0));
        description.setAlignmentX(Component.LEFT_ALIGNMENT);
        info.add(description);

        info.add(Box.createRigidArea(new Dimension(0, 20)));

        JLabel priceLabel = new JLabel("Price: " + book.getPrice() + " DA");
        priceLabel.setFont(new Font("Serif", Font.BOLD, 20));
        priceLabel.setForeground(new Color(140, 90, 50));
        priceLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        info.add(priceLabel);

        JLabel stockLabel = new JLabel("Stock: " + book.getStockQuantity());
        stockLabel.setForeground(new Color(165, 42, 42));
        stockLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        info.add(stockLabel);

        info.add(Box.createRigidArea(new Dimension(0, 20)));

        RoundedButton addBtn = new RoundedButton("Add to Cart");
        addBtn.setBackground(new Color(140, 110, 60));
        addBtn.setForeground(Color.WHITE);
        addBtn.setFocusPainted(false);
        addBtn.setAlignmentX(Component.LEFT_ALIGNMENT);
        addBtn.addActionListener(e -> mainFrame.addToCart(book)); // only once
        info.add(addBtn);

        container.add(info);
        add(container, BorderLayout.CENTER);
    }

    // ---------------- Rounded Panel ----------------
    static class RoundedPanel extends JPanel {
        private int cornerRadius;
        private Color bgColor;

        public RoundedPanel(int radius, Color bgColor) {
            this.cornerRadius = radius;
            this.bgColor = bgColor;
            setOpaque(false);
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            Graphics2D g2 = (Graphics2D) g;
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setColor(bgColor);
            g2.fillRoundRect(0, 0, getWidth(), getHeight(), cornerRadius, cornerRadius);
        }
    }
}
