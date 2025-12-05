package model;

import java.util.*;

public class Cart {
    private Map<Book, Integer> items;

    public Cart() {
        items = new LinkedHashMap<>(); // Keep insertion order
    }

    public void addBook(Book book) {
        items.put(book, items.getOrDefault(book, 0) + 1);
    }

    public void removeBook(Book book) {
        items.remove(book);
    }

    public void increaseQuantity(Book book) {
        if(items.containsKey(book)) {
            items.put(book, items.get(book) + 1);
        }
    }

    public void decreaseQuantity(Book book) {
        if(items.containsKey(book)) {
            int qty = items.get(book);
            if(qty > 1) {
                items.put(book, qty - 1);
            } else {
                items.remove(book);
            }
        }
    }

    public int getQuantity(Book book) {
        return items.getOrDefault(book, 0);
    }

    public double getTotalPrice(Book book) {
        return book.getPrice() * getQuantity(book);
    }

    public double getCartTotal() {
        return items.entrySet().stream()
                    .mapToDouble(e -> e.getKey().getPrice() * e.getValue())
                    .sum();
    }

    public Map<Book, Integer> getItems() {
        return items;
    }
   

}
