package ui.components;

import javax.swing.*;
import java.awt.*;

public class RoundedButton extends JButton {

    private int radius = 25; // << Change this to make it more or less rounded

    public RoundedButton(String text) {
        super(text);

        setOpaque(false);               // VERY IMPORTANT
        setContentAreaFilled(false);    // we paint manually
        setFocusPainted(false);
        setBorderPainted(false);        // remove the ugly rectangle border

        setForeground(Color.WHITE);
        setBackground(new Color(140, 110, 60)); // your gold/brown color
        setFont(new Font("Serif", Font.BOLD, 14));

        setPreferredSize(new Dimension(110, 35)); // make it visible & rounded
    }

    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2 = (Graphics2D) g.create();

        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        // background
        g2.setColor(getBackground());
        g2.fillRoundRect(0, 0, getWidth(), getHeight(), radius, radius);

        // draw text
        g2.setColor(getForeground());
        FontMetrics fm = g2.getFontMetrics();
        int x = (getWidth() - fm.stringWidth(getText())) / 2;
        int y = (getHeight() + fm.getAscent()) / 2 - 2;
        g2.drawString(getText(), x, y);

        g2.dispose();
    }

    @Override
    protected void paintBorder(Graphics g) {
        // no border
    }
}
