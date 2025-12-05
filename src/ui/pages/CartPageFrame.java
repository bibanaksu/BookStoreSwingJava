package ui.pages;

import model.Book;
import ui.components.CartItemPanel;
import ui.main.MainFrame;

import javax.swing.*;
import java.awt.*;
import java.util.Map;

public class CartPageFrame extends JFrame {

    private JPanel itemsPanel;
    private JPanel summaryPanel;
    private JPanel summaryWrapper;
    private JLabel totalLabel;
    private MainFrame mainFrame;

    public CartPageFrame(MainFrame mainFrame) {
        this.mainFrame = mainFrame;

        setTitle("Your Cart Details");
        setSize(1000, 650);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(20, 20));
        getContentPane().setBackground(new Color(0xF5F0EA));

        // Title
        JLabel title = new JLabel("📚 Your Cart Details", SwingConstants.CENTER);
        title.setFont(new Font("Serif", Font.BOLD, 26));
        title.setForeground(new Color(0x4B330B));
        title.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        add(title, BorderLayout.NORTH);

        // Items Panel
        itemsPanel = new JPanel();
        itemsPanel.setLayout(new BoxLayout(itemsPanel, BoxLayout.Y_AXIS));
        itemsPanel.setBackground(new Color(0xF5F0EA));
        JScrollPane scroll = new JScrollPane(itemsPanel);
        scroll.setBorder(null);
        add(scroll, BorderLayout.CENTER);

        // Summary Panel
        summaryPanel = new JPanel();
        summaryPanel.setLayout(new BoxLayout(summaryPanel, BoxLayout.Y_AXIS));
        summaryPanel.setBackground(new Color(0xAC7F5E));
        summaryPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        summaryPanel.setAlignmentY(Component.TOP_ALIGNMENT);

        summaryWrapper = new JPanel();
        summaryWrapper.setLayout(new BoxLayout(summaryWrapper, BoxLayout.Y_AXIS));
        summaryWrapper.setOpaque(false);
        summaryWrapper.add(summaryPanel);
        summaryWrapper.add(Box.createVerticalGlue());
        add(summaryWrapper, BorderLayout.EAST);

        populateCartItemsPublic();

        setMinimumSize(new Dimension(900, 600));
        setVisible(true);
    }

    public void populateCartItemsPublic() {
        itemsPanel.removeAll();
        Map<Book, Integer> cartItems = mainFrame.cartItems;
        for (Book book : cartItems.keySet()) {
            CartItemPanel cip = new CartItemPanel(book, cartItems.get(book), this);
            itemsPanel.add(cip);
            itemsPanel.add(Box.createRigidArea(new Dimension(0, 10)));
        }
        updateSummary();
    }

    public double calculateTotal() {
        double total = 0;
        for (Component comp : itemsPanel.getComponents()) {
            if (comp instanceof CartItemPanel cip) total += cip.getTotalPrice();
        }
        return total;
    }

    public void updateSummary() {
        summaryPanel.removeAll();

        JLabel summaryTitle = new JLabel("📦 Order Summary");
        summaryTitle.setFont(new Font("Serif", Font.BOLD, 20));
        summaryTitle.setForeground(Color.WHITE);
        summaryTitle.setAlignmentX(Component.CENTER_ALIGNMENT);
        summaryPanel.add(summaryTitle);
        summaryPanel.add(Box.createRigidArea(new Dimension(0, 20)));

        double total = 0;
        for (Component comp : itemsPanel.getComponents()) {
            if (comp instanceof CartItemPanel cip) {
                double itemTotal = cip.getTotalPrice();
                total += itemTotal;

                JLabel lbl = new JLabel(cip.getQuantity() + " × " + cip.getBook().getTitle()
                        + " — " + String.format("%.2f", itemTotal) + " DA");
                lbl.setForeground(Color.WHITE);
                lbl.setAlignmentX(Component.CENTER_ALIGNMENT);
                summaryPanel.add(lbl);
                summaryPanel.add(Box.createRigidArea(new Dimension(0, 5)));
            }
        }

        summaryPanel.add(Box.createRigidArea(new Dimension(0, 10)));

        totalLabel = new JLabel("Total: " + String.format("%.2f", total) + " DA");
        totalLabel.setFont(new Font("Serif", Font.BOLD, 18));
        totalLabel.setForeground(Color.WHITE);
        totalLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        summaryPanel.add(totalLabel);
        summaryPanel.add(Box.createRigidArea(new Dimension(0, 20)));

        JButton checkoutBtn = new JButton("Proceed to Checkout");
        checkoutBtn.setBackground(new Color(0xC8A263));
        checkoutBtn.setForeground(Color.WHITE);
        checkoutBtn.setFocusPainted(false);
        checkoutBtn.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        // FIX: Force button color to work on all Look & Feels
        checkoutBtn.setUI(new javax.swing.plaf.basic.BasicButtonUI());
        checkoutBtn.setOpaque(true);
        checkoutBtn.setContentAreaFilled(true);
        checkoutBtn.setBorderPainted(false);
        checkoutBtn.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
        checkoutBtn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        
        checkoutBtn.addActionListener(e -> {
            if (mainFrame.cartItems.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Your cart is empty.");
                return;
            }
            CheckoutDialog dlg = new CheckoutDialog(mainFrame);
            dlg.setVisible(true);
        });

        summaryPanel.add(checkoutBtn);

        int itemsCount = mainFrame.cartItems.size();
        int height = 60 + itemsCount * 35 + 100;
        summaryPanel.setMaximumSize(new Dimension(280, height));
        summaryPanel.setPreferredSize(new Dimension(280, height));

        summaryPanel.revalidate();
        summaryPanel.repaint();
        summaryWrapper.revalidate();
        summaryWrapper.repaint();
    }

    public void removeBook(CartItemPanel item) {
        mainFrame.cartItems.remove(item.getBook());
        itemsPanel.remove(item);
        itemsPanel.revalidate();
        itemsPanel.repaint();
        updateSummary();
        mainFrame.updateCartCount();
    }
}