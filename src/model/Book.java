package model;

public class Book {
    private int id;
    private String title;
    private String author;
    private double price;
    private String imagePath;
    private int categoryId;   // Link to categories table
    private int stockQuantity;
    private String description;
    private String category;  // Optional: category name

    public Book(int id, String title, String author, double price, String imagePath,
                int categoryId, int stockQuantity, String description) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.price = price;
        this.imagePath = imagePath;
        this.categoryId = categoryId;
        this.stockQuantity = stockQuantity;
        this.description = description;
    }

    // Getters and setters
    public int getId() { return id; }
    public String getTitle() { return title; }
    public String getAuthor() { return author; }
    public double getPrice() { return price; }
    public String getImagePath() { return imagePath; }
    public int getCategoryId() { return categoryId; }
    public int getStockQuantity() { return stockQuantity; }
    public String getDescription() { return description; }
    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }
}
