package config;

import java.awt.Color;
import java.awt.Font;

public class Appconfig {
    //  Color Palette
    public static final Color BACKGROUND_COLOR = new Color(245, 240, 234);   // Soft ivory (#F5F0EA)
    public static final Color PRIMARY_COLOR = new Color(112, 92, 83);        // Accent / Navbar (#705C53)
    public static final Color SECONDARY_COLOR = new Color(166, 124, 82);     // Buttons & Highlights (#A67C52)
    public static final Color TEXT_COLOR = new Color(46, 46, 46);            // Text / Titles (#2E2E2E)
    public static final Color BORDER_COLOR = new Color(234, 215, 195);       // Cards / Section Backgrounds (#EAD7C3)
    public static final Color CARD_BACKGROUND = new Color(234, 215, 195);    // For panels / cards (#EAD7C3)

    // Fonts
    public static final Font TITLE_FONT = new Font("Segoe UI", Font.BOLD, 24);
    public static final Font HEADER_FONT = new Font("Segoe UI", Font.BOLD, 18);
    public static final Font NORMAL_FONT = new Font("Segoe UI", Font.PLAIN, 14);
    public static final Font SMALL_FONT = new Font("Segoe UI", Font.PLAIN, 12);

    // Sizes
    public static final int WINDOW_WIDTH = 1200;
    public static final int WINDOW_HEIGHT = 800;
    public static final int HEADER_HEIGHT = 80;
    public static final int NAVIGATION_HEIGHT = 50;
}
