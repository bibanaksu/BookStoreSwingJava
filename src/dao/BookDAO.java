package dao;

import database.DatabaseConnection;
import model.Book;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class BookDAO {
    
    // Method to get all books from database
    public List<Book> getAllBooks() {
        List<Book> books = new ArrayList<>();
        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        
        try {
            conn = DatabaseConnection.getConnection();
            if (conn == null) return books;
            
            String sql = "SELECT b.*, c.name as category_name FROM books b " +
                        "LEFT JOIN categories c ON b.category_id = c.category_id " +
                        "ORDER BY b.book_id";
            pstmt = conn.prepareStatement(sql);
            rs = pstmt.executeQuery();
            
            while (rs.next()) {
                Book book = new Book(
                    rs.getInt("book_id"),
                    rs.getString("title"),
                    rs.getString("author"),
                    rs.getDouble("price"),
                    rs.getString("image_path"),
                    rs.getInt("category_id"),
                    rs.getInt("stock_quantity"),
                    rs.getString("description")
                );
                book.setCategory(rs.getString("category_name"));
                books.add(book);
            }
            
        } catch (SQLException e) {
            System.err.println("Error getting all books: " + e.getMessage());
            e.printStackTrace();
        } finally {
            // Close resources
            try { if (rs != null) rs.close(); } catch (SQLException e) { e.printStackTrace(); }
            try { if (pstmt != null) pstmt.close(); } catch (SQLException e) { e.printStackTrace(); }
            try { if (conn != null) DatabaseConnection.closeConnection(conn); } catch (Exception e) { e.printStackTrace(); }
        }
        return books;
    }
    
    // Method to get books by category ID
    public List<Book> getBooksByCategoryId(int categoryId) {
        List<Book> books = new ArrayList<>();
        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;

        try {
            conn = DatabaseConnection.getConnection();
            if (conn == null) return books;

            String sql;
            if (categoryId <= 0) { // Shop All Books
                sql = "SELECT b.*, c.name as category_name FROM books b " +
                      "LEFT JOIN categories c ON b.category_id = c.category_id " +
                      "ORDER BY b.book_id";
                pstmt = conn.prepareStatement(sql);
            } else {
                sql = "SELECT b.*, c.name as category_name FROM books b " +
                      "LEFT JOIN categories c ON b.category_id = c.category_id " +
                      "WHERE b.category_id = ? " +
                      "ORDER BY b.book_id";
                pstmt = conn.prepareStatement(sql);
                pstmt.setInt(1, categoryId);
            }

            rs = pstmt.executeQuery();
            while (rs.next()) {
                Book book = new Book(
                    rs.getInt("book_id"),
                    rs.getString("title"),
                    rs.getString("author"),
                    rs.getDouble("price"),
                    rs.getString("image_path"),
                    rs.getInt("category_id"),
                    rs.getInt("stock_quantity"),
                    rs.getString("description")
                );
                book.setCategory(rs.getString("category_name"));
                books.add(book);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            try { if (rs != null) rs.close(); } catch (SQLException e) { e.printStackTrace(); }
            try { if (pstmt != null) pstmt.close(); } catch (SQLException e) { e.printStackTrace(); }
            try { if (conn != null) DatabaseConnection.closeConnection(conn); } catch (Exception e) { e.printStackTrace(); }
        }

        return books;
    }
    
    // Method to get books by category name
    public List<Book> getBooksByCategory(String categoryName) {
        List<Book> books = new ArrayList<>();
        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        
        try {
            conn = DatabaseConnection.getConnection();
            if (conn == null) return books;
            
            String sql = "SELECT b.*, c.name as category_name FROM books b " +
                        "LEFT JOIN categories c ON b.category_id = c.category_id " +
                        "WHERE c.name = ? " +
                        "ORDER BY b.book_id";
            pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, categoryName);
            rs = pstmt.executeQuery();
            
            while (rs.next()) {
                Book book = new Book(
                    rs.getInt("book_id"),
                    rs.getString("title"),
                    rs.getString("author"),
                    rs.getDouble("price"),
                    rs.getString("image_path"),
                    rs.getInt("category_id"),
                    rs.getInt("stock_quantity"),
                    rs.getString("description")
                );
                book.setCategory(rs.getString("category_name"));
                books.add(book);
            }
            
        } catch (SQLException e) {
            System.err.println("Error getting books by category: " + e.getMessage());
            e.printStackTrace();
        } finally {
            try { if (rs != null) rs.close(); } catch (SQLException e) { e.printStackTrace(); }
            try { if (pstmt != null) pstmt.close(); } catch (SQLException e) { e.printStackTrace(); }
            try { if (conn != null) DatabaseConnection.closeConnection(conn); } catch (Exception e) { e.printStackTrace(); }
        }
        return books;
    }
    
    // Method to get a single book by ID
    public Book getBookById(int bookId) {
        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        Book book = null;
        
        try {
            conn = DatabaseConnection.getConnection();
            if (conn == null) return null;
            
            String sql = "SELECT b.*, c.name as category_name FROM books b " +
                        "LEFT JOIN categories c ON b.category_id = c.category_id " +
                        "WHERE b.book_id = ?";
            pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, bookId);
            rs = pstmt.executeQuery();
            
            if (rs.next()) {
                book = new Book(
                    rs.getInt("book_id"),
                    rs.getString("title"),
                    rs.getString("author"),
                    rs.getDouble("price"),
                    rs.getString("image_path"),
                    rs.getInt("category_id"),
                    rs.getInt("stock_quantity"),
                    rs.getString("description")
                );
                book.setCategory(rs.getString("category_name"));
            }
            
        } catch (SQLException e) {
            System.err.println("Error getting book by ID: " + e.getMessage());
            e.printStackTrace();
        } finally {
            try { if (rs != null) rs.close(); } catch (SQLException e) { e.printStackTrace(); }
            try { if (pstmt != null) pstmt.close(); } catch (SQLException e) { e.printStackTrace(); }
            try { if (conn != null) DatabaseConnection.closeConnection(conn); } catch (Exception e) { e.printStackTrace(); }
        }
        return book;
    }
    
    // Method to search books by title or author
    public List<Book> searchBooks(String keyword) {
        List<Book> books = new ArrayList<>();
        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        
        try {
            conn = DatabaseConnection.getConnection();
            if (conn == null) return books;
            
            String sql = "SELECT b.*, c.name as category_name FROM books b " +
                        "LEFT JOIN categories c ON b.category_id = c.category_id " +
                        "WHERE b.title LIKE ? OR b.author LIKE ? " +
                        "ORDER BY b.book_id";
            pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, "%" + keyword + "%");
            pstmt.setString(2, "%" + keyword + "%");
            rs = pstmt.executeQuery();
            
            while (rs.next()) {
                Book book = new Book(
                    rs.getInt("book_id"),
                    rs.getString("title"),
                    rs.getString("author"),
                    rs.getDouble("price"),
                    rs.getString("image_path"),
                    rs.getInt("category_id"),
                    rs.getInt("stock_quantity"),
                    rs.getString("description")
                );
                book.setCategory(rs.getString("category_name"));
                books.add(book);
            }
            
        } catch (SQLException e) {
            System.err.println("Error searching books: " + e.getMessage());
            e.printStackTrace();
        } finally {
            try { if (rs != null) rs.close(); } catch (SQLException e) { e.printStackTrace(); }
            try { if (pstmt != null) pstmt.close(); } catch (SQLException e) { e.printStackTrace(); }
            try { if (conn != null) DatabaseConnection.closeConnection(conn); } catch (Exception e) { e.printStackTrace(); }
        }
        return books;
    }
    
    // Method to update book stock (when someone buys)
    public boolean updateStock(int bookId, int quantityChange) {
        Connection conn = null;
        PreparedStatement pstmt = null;
        
        try {
            conn = DatabaseConnection.getConnection();
            if (conn == null) return false;
            
            String sql = "UPDATE books SET stock_quantity = stock_quantity - ? WHERE book_id = ?";
            pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, quantityChange);
            pstmt.setInt(2, bookId);
            int rowsAffected = pstmt.executeUpdate();
            return rowsAffected > 0;
            
        } catch (SQLException e) {
            System.err.println("Error updating stock: " + e.getMessage());
            e.printStackTrace();
            return false;
        } finally {
            try { if (pstmt != null) pstmt.close(); } catch (SQLException e) { e.printStackTrace(); }
            try { if (conn != null) DatabaseConnection.closeConnection(conn); } catch (Exception e) { e.printStackTrace(); }
        }
    }
    
    // Method to add a new book (for admin)
    public boolean addBook(Book book) {
        Connection conn = null;
        PreparedStatement pstmt = null;
        
        try {
            conn = DatabaseConnection.getConnection();
            if (conn == null) return false;
            
            String sql = "INSERT INTO books (title, author, price, category_id, image_path, stock_quantity, description) " +
                        "VALUES (?, ?, ?, ?, ?, ?, ?)";
            pstmt = conn.prepareStatement(sql);
            
            pstmt.setString(1, book.getTitle());
            pstmt.setString(2, book.getAuthor());
            pstmt.setDouble(3, book.getPrice());
            pstmt.setInt(4, book.getCategoryId());
            pstmt.setString(5, book.getImagePath());
            pstmt.setInt(6, book.getStockQuantity());
            pstmt.setString(7, book.getDescription());
            
            int rowsAffected = pstmt.executeUpdate();
            return rowsAffected > 0;
            
        } catch (SQLException e) {
            System.err.println("Error adding book: " + e.getMessage());
            e.printStackTrace();
            return false;
        } finally {
            try { if (pstmt != null) pstmt.close(); } catch (SQLException e) { e.printStackTrace(); }
            try { if (conn != null) DatabaseConnection.closeConnection(conn); } catch (Exception e) { e.printStackTrace(); }
        }
    }
    
    // Method to check stock availability
    public boolean checkStock(int bookId, int requestedQuantity) {
        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        
        try {
            conn = DatabaseConnection.getConnection();
            if (conn == null) return false;
            
            String sql = "SELECT stock_quantity FROM books WHERE book_id = ?";
            pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, bookId);
            rs = pstmt.executeQuery();
            
            if (rs.next()) {
                int stock = rs.getInt("stock_quantity");
                return stock >= requestedQuantity;
            }
            
        } catch (SQLException e) {
            System.err.println("Error checking stock: " + e.getMessage());
            e.printStackTrace();
        } finally {
            try { if (rs != null) rs.close(); } catch (SQLException e) { e.printStackTrace(); }
            try { if (pstmt != null) pstmt.close(); } catch (SQLException e) { e.printStackTrace(); }
            try { if (conn != null) DatabaseConnection.closeConnection(conn); } catch (Exception e) { e.printStackTrace(); }
        }
        return false;
    }
    
    // Method to get all categories from database
    public List<String> getAllCategories() {
        List<String> categories = new ArrayList<>();
        Connection conn = null;
        Statement stmt = null;
        ResultSet rs = null;
        
        try {
            conn = DatabaseConnection.getConnection();
            if (conn == null) return categories;
            
            String sql = "SELECT name FROM categories ORDER BY category_id";
            stmt = conn.createStatement();
            rs = stmt.executeQuery(sql);
            
            while (rs.next()) {
                categories.add(rs.getString("name"));
            }
            
        } catch (SQLException e) {
            System.err.println("Error getting categories: " + e.getMessage());
            e.printStackTrace();
        } finally {
            try { if (rs != null) rs.close(); } catch (SQLException e) { e.printStackTrace(); }
            try { if (stmt != null) stmt.close(); } catch (SQLException e) { e.printStackTrace(); }
            try { if (conn != null) DatabaseConnection.closeConnection(conn); } catch (Exception e) { e.printStackTrace(); }
        }
        return categories;
    }
    
    // Debug method to print database info
    public void printDatabaseInfo() {
        try (Connection conn = DatabaseConnection.getConnection()) {
            if (conn == null) {
                System.out.println("Database connection failed!");
                return;
            }
            
            System.out.println("=== DATABASE DEBUG INFO ===");
            
            // Check categories
            System.out.println("\nCategories in database:");
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT * FROM categories ORDER BY category_id");
            while (rs.next()) {
                System.out.println("ID: " + rs.getInt("category_id") + 
                                 ", Name: " + rs.getString("name"));
            }
            rs.close();
            
            // Check books
            System.out.println("\nBooks in database:");
            rs = stmt.executeQuery("SELECT COUNT(*) as count FROM books");
            if (rs.next()) {
                System.out.println("Total books: " + rs.getInt("count"));
            }
            rs.close();
            
            // Check books with categories
            System.out.println("\nBooks with categories:");
            rs = stmt.executeQuery("SELECT b.book_id, b.title, c.name as category FROM books b " +
                                  "LEFT JOIN categories c ON b.category_id = c.category_id " +
                                  "LIMIT 10");
            while (rs.next()) {
                System.out.println("Book ID: " + rs.getInt("book_id") + 
                                 ", Title: " + rs.getString("title") + 
                                 ", Category: " + rs.getString("category"));
            }
            rs.close();
            stmt.close();
            
            System.out.println("=== END DEBUG INFO ===");
            
        } catch (SQLException e) {
            System.err.println("Error in debug info: " + e.getMessage());
            e.printStackTrace();
        }
    }
}