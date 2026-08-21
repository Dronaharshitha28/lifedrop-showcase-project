package com.lifedrop.gui;

import java.awt.*;
import java.awt.event.ActionListener;
import java.util.HashMap;
import java.util.Map;
import javax.swing.*;

public class SidebarPanel extends JPanel {
    private final Map<String, JButton> menuButtons = new HashMap<>();
    private String activeTab = "MEDICINE";
    private final TabChangeListener listener;

    public interface TabChangeListener {
        void onTabChanged(String tabName);
    }

    public SidebarPanel(TabChangeListener listener) {
        this.listener = listener;
        setPreferredSize(new Dimension(200, 600));
        setBackground(Theme.BG_PANEL);
        setBorder(BorderFactory.createMatteBorder(0, 0, 0, 1, Theme.BORDER));
        setLayout(new BorderLayout());

        // Header logo / title
        JPanel titlePanel = new JPanel(new GridLayout(2, 1, 0, 4));
        titlePanel.setOpaque(false);
        titlePanel.setBorder(BorderFactory.createEmptyBorder(20, 15, 20, 15));

        JLabel logoLabel = new JLabel("LIFEDROP");
        logoLabel.setFont(new Font("Segoe UI", Font.BOLD, 20));
        logoLabel.setForeground(Theme.CYAN_ACCENT);

        JLabel subLabel = new JLabel("AI 3D DELIVERIES");
        subLabel.setFont(Theme.FONT_SMALL);
        subLabel.setForeground(Theme.TEXT_MUTED);

        titlePanel.add(logoLabel);
        titlePanel.add(subLabel);
        add(titlePanel, BorderLayout.NORTH);

        // Navigation Buttons Container
        JPanel navPanel = new JPanel();
        navPanel.setOpaque(false);
        navPanel.setLayout(new BoxLayout(navPanel, BoxLayout.Y_AXIS));
        navPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // Create the 5 requested sidebar menu items
        addNavButton(navPanel, "EMERGENCY", "🚨 EMERGENCY (SOS)", Theme.RED_EMERGENCY);
        addNavButton(navPanel, "FOOD", "🍕 Food Selection", Theme.ORANGE_FOOD);
        addNavButton(navPanel, "MEDICINE", "💊 Medicine Selection", Theme.CYAN_ACCENT);
        addNavButton(navPanel, "ORDERS", "📦 Placed Orders", Theme.GREEN_SUCCESS);
        addNavButton(navPanel, "LOCATION", "📍 Delivery Location", Theme.YELLOW_WARN);

        add(navPanel, BorderLayout.CENTER);

        // Select initial tab
        setActiveTab("MEDICINE");
    }

    private void addNavButton(JPanel container, String key, String text, Color accentColor) {
        JButton btn = new JButton(text);
        btn.setFont(Theme.FONT_SUBTITLE);
        btn.setForeground(Theme.TEXT_MAIN);
        btn.setBackground(Theme.BG_PANEL_ALT);
        btn.setFocusPainted(false);
        btn.setHorizontalAlignment(SwingConstants.LEFT);
        btn.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createMatteBorder(0, 4, 0, 0, Theme.BG_PANEL_ALT),
            BorderFactory.createEmptyBorder(12, 14, 12, 14)
        ));
        btn.setMaximumSize(new Dimension(180, 45));
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));

        btn.addActionListener(e -> {
            setActiveTab(key);
            if (listener != null) listener.onTabChanged(key);
        });

        menuButtons.put(key, btn);
        container.add(btn);
        container.add(Box.createRigidArea(new Dimension(0, 10)));
    }

    public void setActiveTab(String key) {
        this.activeTab = key;
        menuButtons.forEach((k, btn) -> {
            if (k.equals(key)) {
                btn.setBackground(new Color(36, 45, 60));
                btn.setForeground(Color.WHITE);
                btn.setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createMatteBorder(0, 4, 0, 0, Theme.CYAN_ACCENT),
                    BorderFactory.createEmptyBorder(12, 14, 12, 14)
                ));
            } else {
                btn.setBackground(Theme.BG_PANEL_ALT);
                btn.setForeground(Theme.TEXT_MUTED);
                btn.setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createMatteBorder(0, 4, 0, 0, Theme.BG_PANEL_ALT),
                    BorderFactory.createEmptyBorder(12, 14, 12, 14)
                ));
            }
        });
    }
}
