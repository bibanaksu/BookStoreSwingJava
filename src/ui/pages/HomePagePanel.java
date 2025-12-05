package ui.pages;

import ui.main.MainFrame;
import model.Book;
import dao.BookDAO;
import ui.components.RoundedButton;
import ui.components.RoundedPanel;

import javax.imageio.ImageIO;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.net.URL;
import java.util.List;

public class HomePagePanel extends JPanel {
    private static final long serialVersionUID = 1L;
    private MainFrame mainFrame; // reference to MainFrame
    private BookDAO bookDAO;

    public HomePagePanel(MainFrame frame) {
        this.mainFrame = frame;
        this.bookDAO = new BookDAO();

        setLayout(new BorderLayout());
        setBackground(new Color(245, 240, 234));

        JPanel content = new JPanel();
        content.setLayout(new BoxLayout(content, BoxLayout.Y_AXIS));
        content.setOpaque(false);

        // -------------------- HERO SECTION --------------------
        JPanel hero = new JPanel();
        hero.setLayout(new BoxLayout(hero, BoxLayout.X_AXIS));
        hero.setOpaque(false);
        hero.setBorder(new EmptyBorder(20, 20, 20, 20));

        JLabel welcome = new JLabel("<html><div style='width:500px; font-family:Serif; font-size:16pt;'>"
                + "Welcome to Libris!<br><br>"
                + "It’s a pleasure to have you here. Whether you’re searching for timeless classics, modern bestsellers, "
                + "or something completely new, I’m here to guide you.<br><br>"
                + "Enjoy your visit and happy reading!"
                + "</div></html>");
        welcome.setBorder(new EmptyBorder(20, 20, 20, 20));
        hero.add(welcome);

        hero.add(Box.createRigidArea(new Dimension(20,0)));

        JLabel heroImg = new JLabel();
        heroImg.setPreferredSize(new Dimension(502, 752));
        loadHeroImage(heroImg, "/images/heror.jpg");
        hero.add(heroImg);

        content.add(hero);

        // -------------------- TITLE: Recommended Books --------------------
        JLabel recommendedTitle = new JLabel("Recommended Books");
        recommendedTitle.setFont(new Font("Serif", Font.BOLD, 28));
        recommendedTitle.setBorder(new EmptyBorder(40, 20, 20, 20));
        recommendedTitle.setAlignmentX(Component.CENTER_ALIGNMENT);
        content.add(recommendedTitle);

        // -------------------- BOOKS GRID (fetch from DB) --------------------
        JPanel booksGrid = new JPanel(new GridLayout(1, 4, 20, 20));
        booksGrid.setBorder(new EmptyBorder(20, 20, 20, 20));
        booksGrid.setOpaque(false);

        // Get books from database
        List<Book> books = bookDAO.getAllBooks();
        // Display first 4 recommended books (or less if DB has fewer)
        for (int i = 0; i < Math.min(4, books.size()); i++) {
            booksGrid.add(createBookCard(books.get(i)));
        }

        content.add(booksGrid);

        // -------------------- SCROLL PANE --------------------
        JScrollPane scrollPane = new JScrollPane(content);
        scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);
        scrollPane.setBorder(null);

        add(scrollPane, BorderLayout.CENTER);
    }

    private void loadHeroImage(JLabel target, String resourcePath) {
        URL u = getClass().getResource(resourcePath);
        if (u != null) {
            try {
                BufferedImage src = ImageIO.read(u);
                Image scaled = src.getScaledInstance(
                        target.getPreferredSize().width,
                        target.getPreferredSize().height,
                        Image.SCALE_SMOOTH
                );
                target.setIcon(new ImageIcon(scaled));
            } catch (IOException e) {}
        }
    }

    private JPanel createBookCard(Book book) {
        RoundedPanel card = new RoundedPanel(20, Color.WHITE);
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.setBorder(new EmptyBorder(10, 10, 10, 10));
        card.setOpaque(false);

        // ---------- IMAGE ----------
        JLabel imgLabel = new JLabel();
        imgLabel.setPreferredSize(new Dimension(150, 220));
        imgLabel.setAlignmentX(Component.CENTER_ALIGNMENT); // center
        try {
            ImageIcon icon = new ImageIcon(getClass().getResource(book.getImagePath()));
            Image scaled = icon.getImage().getScaledInstance(150, 220, Image.SCALE_SMOOTH);
            imgLabel.setIcon(new ImageIcon(scaled));
        } catch (Exception e) {
            imgLabel.setText("No Image");
            imgLabel.setHorizontalAlignment(SwingConstants.CENTER);
        }

        // ---------- TITLE ----------
        JLabel t = new JLabel(book.getTitle());
        t.setFont(new Font("Serif", Font.BOLD, 16));
        t.setAlignmentX(Component.CENTER_ALIGNMENT);

        // ---------- AUTHOR ----------
        JLabel a = new JLabel(book.getAuthor());
        a.setFont(new Font("Serif", Font.PLAIN, 14));
        a.setForeground(Color.GRAY);
        a.setAlignmentX(Component.CENTER_ALIGNMENT);

        // ---------- PRICE ----------
        JLabel p = new JLabel( book.getPrice()+"DA " );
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
        addBtn.addActionListener(e -> mainFrame.addToCart(book));
        addBtn.setBackground(new Color(140, 110, 60));
        addBtn.setForeground(Color.WHITE);
        addBtn.setFocusPainted(false);
        addBtn.setAlignmentX(Component.CENTER_ALIGNMENT);
        addBtn.setBorderPainted(false);
        addBtn.setContentAreaFilled(false);

        // ---------- CENTER CONTENT ----------
        card.add(imgLabel);
        card.add(Box.createRigidArea(new Dimension(0, 10)));
        card.add(t);
        card.add(a);
        card.add(Box.createRigidArea(new Dimension(0, 5)));
        card.add(p);
        card.add(stockLabel);
        card.add(Box.createRigidArea(new Dimension(0, 10)));
        card.add(addBtn);

        // ---------- CLICK BOOK TO SHOW DETAILS ----------
        card.setCursor(new Cursor(Cursor.HAND_CURSOR));
        card.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseClicked(java.awt.event.MouseEvent e) {
                mainFrame.showProductDetails(book);
            }
        });

        return card;
    }

}
