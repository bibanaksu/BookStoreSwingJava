package ui.components;

import model.Book;
import ui.pages.CartPageFrame;

import javax.swing.*;
import java.awt.*;

public class CartItemPanel extends JPanel {

    private JLabel quantityLabel, priceLabel;
    private int quantity;
    private double unitPrice;
    private Book book;
    private CartPageFrame parentFrame;

    public CartItemPanel(Book book, int initialQuantity, CartPageFrame parentFrame) {
        this.book = book;
        this.quantity = initialQuantity;
        this.unitPrice = book.getPrice();
        this.parentFrame = parentFrame;

        setLayout(new BorderLayout(15, 10));
        setBackground(new Color(245, 238, 230));
        setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(200, 180, 150), 1),
            BorderFactory.createEmptyBorder(15, 15, 15, 15)
        ));
        setMaximumSize(new Dimension(Integer.MAX_VALUE, 130));

        // ---------- LEFT PANEL (IMAGE + INFO IN ONE BOX) ----------
        JPanel leftPanel = new JPanel(new BorderLayout(15, 0));
        leftPanel.setOpaque(false);

        // Image
        JLabel imgLabel = new JLabel();
        imgLabel.setPreferredSize(new Dimension(80, 100));
        try {
            ImageIcon icon = new ImageIcon(getClass().getResource(book.getImagePath()));
            Image scaled = icon.getImage().getScaledInstance(80, 100, Image.SCALE_SMOOTH);
            imgLabel.setIcon(new ImageIcon(scaled));
        } catch (Exception e) {
            imgLabel.setText("No Image");
            imgLabel.setHorizontalAlignment(SwingConstants.CENTER);
            imgLabel.setBorder(BorderFactory.createLineBorder(Color.GRAY));
        }

        // Info Panel
        JPanel infoPanel = new JPanel();
        infoPanel.setLayout(new BoxLayout(infoPanel, BoxLayout.Y_AXIS));
        infoPanel.setOpaque(false);

        JLabel titleLabel = new JLabel(book.getTitle());
        titleLabel.setFont(new Font("Serif", Font.BOLD, 15));
        titleLabel.setForeground(new Color(75, 51, 11));
        titleLabel.setAlignmentX(LEFT_ALIGNMENT);

        JLabel authorLabel = new JLabel("by " + book.getAuthor());
        authorLabel.setFont(new Font("Serif", Font.PLAIN, 13));
        authorLabel.setForeground(new Color(100, 100, 100));
        authorLabel.setAlignmentX(LEFT_ALIGNMENT);

        priceLabel = new JLabel(String.format("%.2f DA", unitPrice * quantity));
        priceLabel.setFont(new Font("Serif", Font.BOLD, 14));
        priceLabel.setForeground(new Color(0xC8A263));
        priceLabel.setAlignmentX(LEFT_ALIGNMENT);

        infoPanel.add(titleLabel);
        infoPanel.add(Box.createRigidArea(new Dimension(0, 5)));
        infoPanel.add(authorLabel);
        infoPanel.add(Box.createRigidArea(new Dimension(0, 8)));
        infoPanel.add(priceLabel);

        leftPanel.add(imgLabel, BorderLayout.WEST);
        leftPanel.add(infoPanel, BorderLayout.CENTER);

        // ---------- RIGHT PANEL (QUANTITY CONTROLS) ----------
        JPanel rightPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 0));
        rightPanel.setOpaque(false);

        JButton minusBtn = createStyledButton("-");
        JButton plusBtn = createStyledButton("+");
        JButton deleteBtn = createDeleteButton();

        quantityLabel = new JLabel(String.valueOf(quantity));
        quantityLabel.setFont(new Font("Serif", Font.BOLD, 16));
        quantityLabel.setBorder(BorderFactory.createEmptyBorder(0, 10, 0, 10));

        minusBtn.addActionListener(e -> {
            if (quantity > 1) {
                quantity--;
                quantityLabel.setText(String.valueOf(quantity));
                priceLabel.setText(String.format("%.2f DA", unitPrice * quantity));
                parentFrame.updateSummary();
            }
        });

        plusBtn.addActionListener(e -> {
            quantity++;
            quantityLabel.setText(String.valueOf(quantity));
            priceLabel.setText(String.format("%.2f DA", unitPrice * quantity));
            parentFrame.updateSummary();
        });

        deleteBtn.addActionListener(e -> {
            parentFrame.removeBook(this);
        });

        rightPanel.add(minusBtn);
        rightPanel.add(quantityLabel);
        rightPanel.add(plusBtn);
        rightPanel.add(Box.createRigidArea(new Dimension(15, 0)));
        rightPanel.add(deleteBtn);

        add(leftPanel, BorderLayout.CENTER);
        add(rightPanel, BorderLayout.EAST);
    }

    private JButton createStyledButton(String text) {
        JButton btn = new JButton(text);
        Color cartBtnColor = new Color(0xC8A263);
        
        btn.setPreferredSize(new Dimension(35, 35));
        btn.setBackground(cartBtnColor);
        btn.setForeground(Color.WHITE);
        btn.setFont(new Font("Arial", Font.BOLD, 16));
        btn.setFocusPainted(false);
        btn.setOpaque(true);
        btn.setContentAreaFilled(true);
        btn.setBorderPainted(false);
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));

        // Force color to work on all Look & Feels
        btn.setUI(new javax.swing.plaf.basic.BasicButtonUI());
        btn.setBorder(BorderFactory.createEmptyBorder(5, 10, 5, 10));

        return btn;
    }

    private JButton createDeleteButton() {
        JButton btn = new JButton();
        
        try {
            ImageIcon trashIcon = new ImageIcon(getClass().getResource("/images/trash.png"));
            Image scaledTrash = trashIcon.getImage().getScaledInstance(20, 20, Image.SCALE_SMOOTH);
            btn.setIcon(new ImageIcon(scaledTrash));
        } catch (Exception e) {
            btn.setText("Delete");
        }
        
        btn.setPreferredSize(new Dimension(40, 40));
        btn.setBackground(new Color(220, 53, 69));
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.setOpaque(true);
        btn.setContentAreaFilled(true);
        btn.setBorderPainted(false);
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btn.setToolTipText("Remove from cart");

        // Force color to work on all Look & Feels
        btn.setUI(new javax.swing.plaf.basic.BasicButtonUI());
        btn.setBorder(BorderFactory.createEmptyBorder(8, 8, 8, 8));

        return btn;
    }

    public int getQuantity() { 
        return quantity; 
    }
    
    public double getTotalPrice() { 
        return quantity * unitPrice; 
    }
    
    public Book getBook() { 
        return book; 
    }
}