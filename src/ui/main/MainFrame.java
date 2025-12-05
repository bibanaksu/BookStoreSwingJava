package ui.main;

import ui.components.FooterPanel;
import ui.components.HeaderPanel;
import ui.components.NavigationPanel;
import ui.pages.BookPagePanel;
import ui.pages.HomePagePanel;
import ui.pages.CartPageFrame;
import ui.pages.AccountPagePanel;
import ui.pages.ProductDetailPanel;
import model.Book;
import dao.BookDAO;

import javax.swing.*;
import java.awt.*;
import java.util.HashMap;
import java.util.Map;

public class MainFrame extends JFrame {

    private JPanel centerContainer;
    private HomePagePanel homePage;
    private BookPagePanel bookPage;
    private AccountPagePanel accountPage;
    private JPanel mainPanel;
    private CardLayout cardLayout;

    public HeaderPanel header;
    public NavigationPanel navBar;

    // Cart data
    public Map<Book, Integer> cartItems = new HashMap<>();

    private BookDAO bookDAO;

    public MainFrame() {
        super("Libris - Bookstore");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1280, 820);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        // ---------- INITIALIZE DAO ----------
        bookDAO = new BookDAO();

        // ---------- INITIALIZE PAGES ----------
        homePage = new HomePagePanel(this);
        bookPage = new BookPagePanel(this);
        accountPage = new AccountPagePanel();

        // ---------- SET UP CARD LAYOUT ----------
        cardLayout = new CardLayout();
        mainPanel = new JPanel(cardLayout);
        
        mainPanel.add(homePage, "HOME_PAGE");
        mainPanel.add(bookPage, "BOOKS_PAGE");
        mainPanel.add(accountPage, "ACCOUNT_PAGE");

        // ---------- HEADER + NAVIGATION ----------
        header = new HeaderPanel(this);
        navBar = new NavigationPanel(this);
        
        JPanel topWrapper = new JPanel();
        topWrapper.setLayout(new BoxLayout(topWrapper, BoxLayout.Y_AXIS));
        topWrapper.add(header);
        topWrapper.add(navBar);
        add(topWrapper, BorderLayout.NORTH);

        // ---------- CENTER ----------
        centerContainer = new JPanel(new BorderLayout());
        centerContainer.add(mainPanel, BorderLayout.CENTER);
        add(centerContainer, BorderLayout.CENTER);

        // ---------- FOOTER ----------
        FooterPanel footer = new FooterPanel();
        add(footer, BorderLayout.SOUTH);

        // ---------- HEADER ACTION LISTENERS ----------
        header.homeBtn.addActionListener(e -> showHomePage());

        header.cartBtn.addActionListener(e -> {
            if (cartItems.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Your cart is empty!");
            } else {
                CartPageFrame cartFrame = new CartPageFrame(this);
                cartFrame.setVisible(true);
            }
        });

        // ---------- LOAD INITIAL BOOKS ----------
        bookPage.loadAllBooks();

        // ---------- INITIAL STATE ----------
        // Show home page first
        cardLayout.show(mainPanel, "HOME_PAGE");
        // Navigation panel constructor already clears selection
        
        setVisible(true);
    }

    // ---------------- PAGE SWITCHING ----------------
    public void showHomePage() {
        cardLayout.show(mainPanel, "HOME_PAGE");
        
        // Clear navigation selection
        if (navBar != null) {
            navBar.clearSelection();
        }
        
        // Reset search field
        if (header != null) {
            header.resetSearchField();
        }
    }

    public void showBooksPage() {
        cardLayout.show(mainPanel, "BOOKS_PAGE");
    }

    public void showAccountPage() {
        cardLayout.show(mainPanel, "ACCOUNT_PAGE");
        if (navBar != null) {
            navBar.clearSelection();
        }
        if (header != null) {
            header.resetSearchField();
        }
    }

    public void showProductDetails(Book book) {
        ProductDetailPanel detailPanel = new ProductDetailPanel(this, book);
        mainPanel.add(detailPanel, "PRODUCT_DETAIL");
        cardLayout.show(mainPanel, "PRODUCT_DETAIL");
        if (navBar != null) {
            navBar.clearSelection();
        }
        if (header != null) {
            header.resetSearchField();
        }
    }

    public void goBackToBooksPage() {
        showBooksPage();
        if (navBar != null && navBar.shopAllBooksBtn != null) {
            navBar.setSelectedButton(navBar.shopAllBooksBtn);
        }
    }

    // ---------------- GETTERS ----------------
    public BookDAO getBookDAO() {
        return bookDAO;
    }

    public BookPagePanel getBookPage() {
        return bookPage;
    }

    // ---------------- BOOK DISPLAY METHODS ----------------
    public void displayAllBooks() {
        bookPage.displayBooks(bookDAO.getAllBooks());
        showBooksPage();
        if (navBar != null && navBar.shopAllBooksBtn != null) {
            navBar.setSelectedButton(navBar.shopAllBooksBtn);
        }
    }

    public void displayBooksByCategory(int categoryId) {
        bookPage.displayBooks(bookDAO.getBooksByCategoryId(categoryId));
        showBooksPage();
    }

    public void displayBooksByCategoryName(String categoryName) {
        bookPage.displayBooks(bookDAO.getBooksByCategory(categoryName));
        showBooksPage();
    }

    // ---------------- CART MANAGEMENT ----------------
    public void addToCart(Book book) {
        int currentQuantity = cartItems.getOrDefault(book, 0);
        if (bookDAO.checkStock(book.getId(), currentQuantity + 1)) {
            cartItems.put(book, currentQuantity + 1);
            updateCartCount();
        } else {
            JOptionPane.showMessageDialog(this, 
                "Not enough stock available for '" + book.getTitle() + "'", 
                "Stock Error", 
                JOptionPane.WARNING_MESSAGE);
        }
    }

    public void removeFromCart(Book book) {
        cartItems.remove(book);
        updateCartCount();
    }

    public void updateCartItemQuantity(Book book, int quantity) {
        if (quantity <= 0) {
            removeFromCart(book);
        } else {
            if (bookDAO.checkStock(book.getId(), quantity)) {
                cartItems.put(book, quantity);
                updateCartCount();
            } else {
                JOptionPane.showMessageDialog(this, 
                    "Not enough stock available for '" + book.getTitle() + "'", 
                    "Stock Error", 
                    JOptionPane.WARNING_MESSAGE);
            }
        }
    }

    public void updateCartCount() {
        int total = cartItems.values().stream().mapToInt(Integer::intValue).sum();
        if (header != null) {
            header.updateCartCount(total);
        }
    }

    public java.util.List<Book> getCartBooks() {
        return new java.util.ArrayList<>(cartItems.keySet());
    }

    public Map<Book, Integer> getCartItems() {
        return new HashMap<>(cartItems);
    }

    public double getCartTotal() {
        double total = 0.0;
        for (Map.Entry<Book, Integer> entry : cartItems.entrySet()) {
            total += entry.getKey().getPrice() * entry.getValue();
        }
        return total;
    }

    public void clearCart() {
        cartItems.clear();
        updateCartCount();
    }

    // ---------------- SEARCH ----------------
    public void searchBooks(String query) {
        if (query == null || query.trim().isEmpty()) {
            displayAllBooks();
        } else {
            bookPage.filterBooks(query);
            showBooksPage();
            if (navBar != null) {
                navBar.clearSelection();
            }
        }
    }

    // ---------------- MAIN METHOD ----------------
    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            e.printStackTrace();
        }
        
        SwingUtilities.invokeLater(() -> {
            new MainFrame();
        });
    }
}