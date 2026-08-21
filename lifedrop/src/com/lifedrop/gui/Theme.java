package com.lifedrop.gui;

import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics2D;
import java.awt.RenderingHints;

public class Theme {
    // Futuristic Color Palette
    public static final Color BG_DARK = new Color(13, 17, 23);           // Deep Cyber Space
    public static final Color BG_PANEL = new Color(22, 27, 34);          // Surface Card Dark
    public static final Color BG_PANEL_ALT = new Color(30, 38, 48);      // Elevated Card Dark
    public static final Color BORDER = new Color(48, 54, 61);             // Border stroke

    // Neon Accent Colors
    public static final Color CYAN_ACCENT = new Color(0, 240, 255);       // Food vehicle glowing cyan
    public static final Color CYAN_HOVER = new Color(100, 245, 255);
    public static final Color RED_EMERGENCY = new Color(255, 42, 95);     // Ambulance & Emergency red
    public static final Color RED_HOVER = new Color(255, 80, 120);
    public static final Color ORANGE_FOOD = new Color(255, 107, 0);       // Autonomous vehicle orange
    public static final Color GREEN_SUCCESS = new Color(0, 230, 118);     // Status online green
    public static final Color YELLOW_WARN = new Color(255, 214, 0);       // Alert gold

    // Text Colors
    public static final Color TEXT_MAIN = new Color(240, 246, 252);
    public static final Color TEXT_MUTED = new Color(139, 148, 158);

    // Fonts
    public static final Font FONT_TITLE = new Font("Segoe UI", Font.BOLD, 22);
    public static final Font FONT_HEADER = new Font("Segoe UI", Font.BOLD, 16);
    public static final Font FONT_SUBTITLE = new Font("Segoe UI", Font.BOLD, 13);
    public static final Font FONT_BODY = new Font("Segoe UI", Font.PLAIN, 12);
    public static final Font FONT_BOLD = new Font("Segoe UI", Font.BOLD, 12);
    public static final Font FONT_SMALL = new Font("Segoe UI", Font.PLAIN, 10);

    public static void enableAntiAliasing(Graphics2D g2) {
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
        g2.setRenderingHint(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_QUALITY);
    }
}
