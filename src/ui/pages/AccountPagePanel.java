package ui.pages;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class AccountPagePanel extends JPanel {
    private JTextField firstNameField;
    private JTextField lastNameField;
    private JTextField emailField;
    private JTextField phoneField;
    private JButton editButton;

    public AccountPagePanel() {
        setLayout(new GridBagLayout());
        setBackground(Color.decode("#F5F0EA"));

        JPanel container = new JPanel();
        container.setLayout(new BoxLayout(container, BoxLayout.Y_AXIS));
        container.setBackground(Color.decode("#AC7F5E"));
        container.setBorder(new EmptyBorder(50, 80, 50, 80));
        container.setMaximumSize(new Dimension(700, 550));
        container.setAlignmentX(CENTER_ALIGNMENT);

        JLabel pageTitle = new JLabel("My Account");
        pageTitle.setFont(new Font("Serif", Font.BOLD, 32));
        pageTitle.setForeground(Color.decode("#4B330B"));
        pageTitle.setAlignmentX(CENTER_ALIGNMENT);
        container.add(pageTitle);
        container.add(Box.createRigidArea(new Dimension(0, 30)));

        JLabel formTitle = new JLabel("Personal Information");
        formTitle.setForeground(Color.WHITE);
        formTitle.setFont(new Font("Serif", Font.BOLD, 26));
        formTitle.setAlignmentX(CENTER_ALIGNMENT);
        container.add(formTitle);
        container.add(Box.createRigidArea(new Dimension(0, 25)));

        firstNameField = createField("First Name", "John");
        lastNameField = createField("Last Name", "Doe");
        emailField = createField("Email", "john@example.com");
        phoneField = createField("Phone Number", "+213 123 456 789");

        container.add(firstNameField);
        container.add(Box.createRigidArea(new Dimension(0, 20)));
        container.add(lastNameField);
        container.add(Box.createRigidArea(new Dimension(0, 20)));
        container.add(emailField);
        container.add(Box.createRigidArea(new Dimension(0, 20)));
        container.add(phoneField);
        container.add(Box.createRigidArea(new Dimension(0, 35)));

        editButton = new JButton("Edit Info");
        editButton.setFont(new Font("Serif", Font.BOLD, 18));
        editButton.setBackground(Color.decode("#C8A263"));
        editButton.setForeground(Color.WHITE);
        editButton.setFocusPainted(false);
        editButton.setAlignmentX(CENTER_ALIGNMENT);
        
        // FIX: Force button color to work on all Look & Feels
        editButton.setUI(new javax.swing.plaf.basic.BasicButtonUI());
        editButton.setOpaque(true);
        editButton.setContentAreaFilled(true);
        editButton.setBorderPainted(false);
        editButton.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
        editButton.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));

        editButton.addActionListener(e -> toggleEditMode());
        container.add(editButton);

        add(container);
    }

    private JTextField createField(String label, String text) {
        JTextField field = new JTextField(text);
        field.setMaximumSize(new Dimension(Integer.MAX_VALUE, 45));
        field.setBorder(BorderFactory.createTitledBorder(label));
        field.setEditable(false);
        field.setFont(new Font("Serif", Font.PLAIN, 16));
        return field;
    }

    private void toggleEditMode() {
        boolean editable = !firstNameField.isEditable();
        firstNameField.setEditable(editable);
        lastNameField.setEditable(editable);
        emailField.setEditable(editable);
        phoneField.setEditable(editable);
        editButton.setText(editable ? "Save Info" : "Edit Info");
        
        if (!editable) {
            JOptionPane.showMessageDialog(this, "Information saved successfully!");
        }
    }
}