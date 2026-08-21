package com.lifedrop;

import com.lifedrop.gui.LifeDropFrame;
import javax.swing.SwingUtilities;
import javax.swing.UIManager;

public class Main {
    public static void main(String[] args) {
        // Enable anti-aliasing system property for smooth Swing rendering
        System.setProperty("awt.useSystemAAFontSettings", "on");
        System.setProperty("swing.aatext", "true");

        try {
            // Set System Look & Feel
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception ignored) {}

        SwingUtilities.invokeLater(() -> {
            LifeDropFrame frame = new LifeDropFrame();
            frame.setVisible(true);
        });
    }
}
