package ui.pages;

import ui.main.MainFrame;
import model.Book;
import dao.BookDAO;
import ui.components.RoundedButton;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.util.List;

public class BookPagePanel extends JPanel {

    private MainFrame mainFrame;
    private JPanel gridPanel;
    private JScrollPane scrollPane;
    private BookDAO bookDAO;
    private List<Book> allBooks;

    public BookPagePanel(MainFrame mainFrame) {
        this.mainFrame = mainFrame;
        this.bookDAO = new BookDAO();

        setLayout(new BorderLayout());
        setBackground(new Color(245, 240, 234));

        // Title Panel
        JPanel titlePanel = new JPanel(new BorderLayout());
        titlePanel.setBackground(new Color(245, 240, 234));
        
        JLabel titleLabel = new JLabel("All Books", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Serif", Font.BOLD, 28));
        titleLabel.setBorder(new EmptyBorder(20, 0, 20, 0));
        titlePanel.add(titleLabel, BorderLayout.CENTER);
        
        add(titlePanel, BorderLayout.NORTH);

        // Grid panel for books
        gridPanel = new JPanel();
        gridPanel.setLayout(new BoxLayout(gridPanel, BoxLayout.Y_AXIS));
        gridPanel.setBorder(new EmptyBorder(20, 20, 20, 20));
        gridPanel.setBackground(new Color(245, 240, 234));

        scrollPane = new JScrollPane(gridPanel);
        scrollPane.setBorder(null);
        scrollPane.getVerticalScrollBar().setUnitIncrement(16);
        scrollPane.setBackground(new Color(245, 240, 234));
        scrollPane.getViewport().setBackground(new Color(245, 240, 234));
        
        add(scrollPane, BorderLayout.CENTER);

        // Load all books
        loadAllBooks();
    }

    // Load all books from database
    public void loadAllBooks() {
        System.out.println("Loading all books...");
        allBooks = bookDAO.getAllBooks();
        System.out.println("Loaded " + allBooks.size() + " books from database");
        displayBooks(allBooks);
    }

    // Display a list of books in grid
    public void displayBooks(List<Book> books) {
        System.out.println("Displaying " + books.size() + " books in grid");
        
        gridPanel.removeAll();
        gridPanel.setLayout(new BorderLayout());

        if (books.isEmpty()) {
            JLabel noBooksLabel = new JLabel("No books found", SwingConstants.CENTER);
            noBooksLabel.setFont(new Font("Serif", Font.BOLD, 26));
            noBooksLabel.setForeground(Color.GRAY);

            // Center perfectly
            JPanel centerPanel = new JPanel(new GridBagLayout());
            centerPanel.setBackground(new Color(245, 240, 234));
            centerPanel.add(noBooksLabel);

            gridPanel.add(centerPanel, BorderLayout.CENTER);
        } 
        else {
            JPanel gridContainer = new JPanel(new GridLayout(0, 4, 20, 30));
            gridContainer.setBackground(new Color(245, 240, 234));
            gridContainer.setBorder(new EmptyBorder(10, 10, 10, 10));

            for (Book book : books) {
                gridContainer.add(createBookCard(book));
            }

            gridPanel.add(gridContainer, BorderLayout.NORTH);
        }

        gridPanel.revalidate();
        gridPanel.repaint();
        revalidate();
        repaint();
    }


    // Return all books
    public List<Book> getAllBooks() {
        return allBooks;
    }

    // Filter books by category and return the filtered list
    public void filterByCategory(String category) {
        System.out.println("Filtering by category: " + category);
        
        if (category == null || category.trim().isEmpty() || 
            "All".equalsIgnoreCase(category) || "Shop All Books".equalsIgnoreCase(category)) {
            displayBooks(allBooks);
            return;
        }
        
        List<Book> filtered = bookDAO.getBooksByCategory(category);
        System.out.println("Found " + filtered.size() + " books in category: " + category);
        displayBooks(filtered);
    }

    // Filter books by search query
    public void filterBooks(String query) {
        if (query == null || query.trim().isEmpty()) {
            displayBooks(allBooks);
            return;
        }
        
        List<Book> filtered = bookDAO.searchBooks(query);
        System.out.println("Found " + filtered.size() + " books matching: " + query);
        displayBooks(filtered);
    }

    private JPanel createBookCard(Book book) {
        RoundedPanel card = new RoundedPanel(20, Color.WHITE);
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.setBorder(new EmptyBorder(15, 15, 15, 15));
        card.setPreferredSize(new Dimension(220, 400));
        card.setMaximumSize(new Dimension(220, 400));
        card.setMinimumSize(new Dimension(220, 400));
        
        // ---------- IMAGE ----------
        JLabel imgLabel = new JLabel();
        imgLabel.setPreferredSize(new Dimension(150, 220));
        imgLabel.setAlignmentX(Component.CENTER_ALIGNMENT); // center
        
        try {
            ImageIcon icon;
            if (book.getImagePath() != null && !book.getImagePath().isEmpty()) {
                if (book.getImagePath().startsWith("/")) {
                    icon = new ImageIcon(getClass().getResource(book.getImagePath()));
                } else {
                    icon = new ImageIcon(book.getImagePath());
                }
                
                if (icon != null && icon.getImage() != null) {
                    Image scaled = icon.getImage().getScaledInstance(150, 220, Image.SCALE_SMOOTH);
                    imgLabel.setIcon(new ImageIcon(scaled));
                } else {
                    throw new Exception("Icon is null");
                }
            } else {
                throw new Exception("Image path is empty");
            }
        } catch (Exception e) {
            imgLabel.setText("No Image");
            imgLabel.setFont(new Font("Serif", Font.PLAIN, 12));
            imgLabel.setHorizontalAlignment(SwingConstants.CENTER);
            imgLabel.setVerticalAlignment(SwingConstants.CENTER);
            imgLabel.setPreferredSize(new Dimension(150, 220));
            imgLabel.setOpaque(true);
            imgLabel.setBackground(new Color(240, 240, 240));
            imgLabel.setBorder(BorderFactory.createLineBorder(new Color(200, 200, 200)));
        }

        // ---------- TITLE ----------
        JLabel t = new JLabel(book.getTitle());
        t.setFont(new Font("Serif", Font.BOLD, 16));
        t.setAlignmentX(Component.CENTER_ALIGNMENT);
        t.setMaximumSize(new Dimension(180, 40));
        t.setHorizontalAlignment(SwingConstants.CENTER);

        // ---------- AUTHOR ----------
        JLabel a = new JLabel(book.getAuthor());
        a.setFont(new Font("Serif", Font.PLAIN, 14));
        a.setForeground(Color.GRAY);
        a.setAlignmentX(Component.CENTER_ALIGNMENT);
        a.setMaximumSize(new Dimension(180, 20));
        a.setHorizontalAlignment(SwingConstants.CENTER);

        // ---------- PRICE ----------
        JLabel p = new JLabel(book.getPrice() + " DA");
        p.setFont(new Font("Serif", Font.BOLD, 16));
        p.setForeground(new Color(120, 80, 40));
        p.setAlignmentX(Component.CENTER_ALIGNMENT);

        // ---------- STOCK ----------
        JLabel stockLabel = new JLabel("Stock: " + book.getStockQuantity());
        stockLabel.setFont(new Font("Serif", Font.PLAIN, 14));
        stockLabel.setForeground(new Color(165, 42, 42)); // Brown color
        stockLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        // ---------- ADD TO CART BUTTON ----------
        RoundedButton addBtn = new RoundedButton("Add to Cart");
        addBtn.addActionListener(e -> {
            if (mainFrame != null) {
                mainFrame.addToCart(book);
                // NO VALIDATION MESSAGE - Removed as requested
            }
        });
        addBtn.setBackground(new Color(140, 110, 60));
        addBtn.setForeground(Color.WHITE);
        addBtn.setFocusPainted(false);
        addBtn.setAlignmentX(Component.CENTER_ALIGNMENT);
        addBtn.setBorderPainted(false);
        addBtn.setContentAreaFilled(false);
        addBtn.setPreferredSize(new Dimension(120, 35));
        addBtn.setMaximumSize(new Dimension(120, 35));
        
        // Disable button if out of stock
        if (book.getStockQuantity() <= 0) {
            addBtn.setText("Out of Stock");
            addBtn.setEnabled(false);
            addBtn.setBackground(Color.GRAY);
        }

        // ---------- CENTER CONTENT ----------
        card.add(imgLabel);
        card.add(Box.createRigidArea(new Dimension(0, 10)));
        card.add(t);
        card.add(Box.createRigidArea(new Dimension(0, 5)));
        card.add(a);
        card.add(Box.createRigidArea(new Dimension(0, 10)));
        card.add(p);
        card.add(Box.createRigidArea(new Dimension(0, 5)));
        card.add(stockLabel);
        card.add(Box.createRigidArea(new Dimension(0, 15)));
        card.add(addBtn);

        // ---------- CLICK BOOK TO SHOW DETAILS ----------
        card.setCursor(new Cursor(Cursor.HAND_CURSOR));
        card.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseClicked(java.awt.event.MouseEvent e) {
                if (mainFrame != null) {
                    mainFrame.showProductDetails(book);
                }
            }
            
            @Override
            public void mouseEntered(java.awt.event.MouseEvent e) {
                card.setBackground(new Color(250, 250, 250));
            }
            
            @Override
            public void mouseExited(java.awt.event.MouseEvent e) {
                card.setBackground(Color.WHITE);
            }
        });

        return card;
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