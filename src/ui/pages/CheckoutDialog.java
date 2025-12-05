package ui.pages;

import ui.main.MainFrame;
import model.Book;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.util.Map;

public class CheckoutDialog extends JDialog {

    public CheckoutDialog(MainFrame mainFrame) {
        super(mainFrame, "Checkout", true);

        setSize(900, 650);
        setLocationRelativeTo(mainFrame);
        setResizable(true);

        Color bg = Color.decode("#F5F0EA");
        Color brown = Color.decode("#4B330B");
        Color boxColor = Color.decode("#AC7F5E");
        Color buttonColor = Color.decode("#C8A263");

        JPanel mainPanel = new JPanel(new BorderLayout(20, 20));
        mainPanel.setBackground(bg);
        mainPanel.setBorder(new EmptyBorder(20, 20, 20, 20));

        // TITLE
        JLabel title = new JLabel("Checkout");
        title.setFont(new Font("Serif", Font.BOLD, 30));
        title.setForeground(brown);
        title.setHorizontalAlignment(SwingConstants.CENTER);
        mainPanel.add(title, BorderLayout.NORTH);

        // CENTER PANEL SCROLLABLE
        JPanel centerPanel = new JPanel();
        centerPanel.setLayout(new BoxLayout(centerPanel, BoxLayout.Y_AXIS));
        centerPanel.setOpaque(true);
        centerPanel.setBackground(Color.decode("#F2E5D6"));

        JScrollPane scrollPane = new JScrollPane(centerPanel);
        scrollPane.setBorder(null);
        scrollPane.getVerticalScrollBar().setUnitIncrement(16);
        scrollPane.getViewport().setBackground(Color.decode("#F2E5D6"));
        mainPanel.add(scrollPane, BorderLayout.CENTER);

        // CUSTOMER INFO
        JPanel infoBox = createBox(boxColor);
        JLabel infoLabel = createTitle("Customer Information");
        infoBox.add(infoLabel);

        JTextField fullName = createField("Full Name");
        JTextField email = createField("Email");
        JTextField phone = createField("Phone");
        JTextField address = createField("Address");
        JTextField city = createField("City");
        JTextField zip = createField("ZIP");

        infoBox.add(fullName);
        infoBox.add(email);
        infoBox.add(phone);
        infoBox.add(address);
        infoBox.add(city);
        infoBox.add(zip);

        centerPanel.add(infoBox);
        centerPanel.add(Box.createRigidArea(new Dimension(0, 20)));

        // PAYMENT METHOD
        JPanel paymentBox = createBox(boxColor);
        JLabel payTitle = createTitle("Payment Method");
        paymentBox.add(payTitle);

        JRadioButton cod = new JRadioButton("Cash on Delivery");
        cod.setOpaque(false);
        cod.setForeground(Color.WHITE);

        JRadioButton card = new JRadioButton("Credit / Debit Card");
        card.setOpaque(false);
        card.setForeground(Color.WHITE);

        ButtonGroup group = new ButtonGroup();
        group.add(cod);
        group.add(card);
        cod.setSelected(true);

        JTextField cardName = createField("Cardholder Name");
        JTextField cardNumber = createField("Card Number");
        JTextField expiry = createField("Expiry Date");
        JTextField cvv = createField("CVV");

        setCardFieldsEnabled(false, cardName, cardNumber, expiry, cvv);

        cod.addActionListener(e -> setCardFieldsEnabled(false, cardName, cardNumber, expiry, cvv));
        card.addActionListener(e -> setCardFieldsEnabled(true, cardName, cardNumber, expiry, cvv));

        paymentBox.add(cod);
        paymentBox.add(card);
        paymentBox.add(cardName);
        paymentBox.add(cardNumber);
        paymentBox.add(expiry);
        paymentBox.add(cvv);

        centerPanel.add(paymentBox);

        // PLACE ORDER BUTTON
        JButton confirm = new JButton("Place Order");
        confirm.setBackground(buttonColor);
        confirm.setForeground(Color.WHITE);
        confirm.setFont(new Font("Serif", Font.BOLD, 18));
        confirm.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        // FIX: Force button color to work on all Look & Feels
        confirm.setUI(new javax.swing.plaf.basic.BasicButtonUI());
        confirm.setOpaque(true);
        confirm.setContentAreaFilled(true);
        confirm.setBorderPainted(false);
        confirm.setBorder(BorderFactory.createEmptyBorder(12, 30, 12, 30));
        confirm.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));

        confirm.addActionListener(e -> {
            // Validation
            if (fullName.getText().trim().isEmpty() || email.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(this,
                        "Please fill all required fields!",
                        "Error",
                        JOptionPane.ERROR_MESSAGE);
                return;
            }

            // Show order success
            String userName = fullName.getText().trim();
            JOptionPane.showMessageDialog(this,
                    "✅ Thank you, " + userName + "!\nYour order has been placed successfully.",
                    "Order Confirmed",
                    JOptionPane.INFORMATION_MESSAGE);

            // Optional Feedback Dialog
            JTextArea feedbackArea = new JTextArea(8, 30);
            feedbackArea.setLineWrap(true);
            feedbackArea.setWrapStyleWord(true);
            JScrollPane feedbackScroll = new JScrollPane(feedbackArea);
            feedbackScroll.setBorder(BorderFactory.createTitledBorder("Optional Feedback"));

            int option = JOptionPane.showConfirmDialog(this, feedbackScroll,
                    "Leave Feedback (optional)", JOptionPane.OK_CANCEL_OPTION,
                    JOptionPane.PLAIN_MESSAGE);

            if (option == JOptionPane.OK_OPTION) {
                String feedback = feedbackArea.getText().trim();
                if (!feedback.isEmpty()) {
                    System.out.println("User Feedback: " + feedback);
                }
            }

            // Clear cart and close checkout
            mainFrame.cartItems.clear();
            mainFrame.updateCartCount();
            dispose();
        });

        mainPanel.add(confirm, BorderLayout.SOUTH);

        add(mainPanel);
        setVisible(true);
    }

    private JPanel createBox(Color color) {
        JPanel box = new JPanel();
        box.setLayout(new BoxLayout(box, BoxLayout.Y_AXIS));
        box.setBackground(color);
        box.setBorder(new EmptyBorder(20, 20, 20, 20));
        return box;
    }

    private JLabel createTitle(String text) {
        JLabel l = new JLabel(text);
        l.setForeground(Color.WHITE);
        l.setFont(new Font("Serif", Font.BOLD, 20));
        return l;
    }

    private JTextField createField(String label) {
        JTextField f = new JTextField();
        f.setMaximumSize(new Dimension(Integer.MAX_VALUE, 40));
        f.setBorder(BorderFactory.createTitledBorder(label));
        return f;
    }

    private void setCardFieldsEnabled(boolean enable, JTextField... fields) {
        for (JTextField f : fields) f.setEnabled(enable);
    }
}