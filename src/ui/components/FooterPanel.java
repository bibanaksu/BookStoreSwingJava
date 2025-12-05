package ui.components;

import config.Appconfig;
import javax.swing.*;
import java.awt.*;

public class FooterPanel extends JPanel {
	private static final long serialVersionUID = 1L;
    public FooterPanel() {
        initializePanel();
        setupComponents();
    }
    
    private void initializePanel() {
        setPreferredSize(new Dimension(Appconfig.WINDOW_WIDTH, 60));
        setBackground(Appconfig.PRIMARY_COLOR);
        setBorder(BorderFactory.createEmptyBorder(15, 20, 15, 20));
    }
    
    private void setupComponents() {
        setLayout(new BorderLayout());
        
        // Copyright text
        JLabel copyrightLabel = new JLabel(
            "© 2025 Libris - Your Literary Sanctuary. All rights reserved."
        );
        copyrightLabel.setFont(Appconfig.SMALL_FONT);
        copyrightLabel.setForeground(Color.WHITE);
        copyrightLabel.setHorizontalAlignment(SwingConstants.CENTER);
        
        add(copyrightLabel, BorderLayout.CENTER);
    }
}