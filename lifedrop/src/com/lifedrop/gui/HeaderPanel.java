package com.lifedrop.gui;

import com.lifedrop.model.OrderStore;
import java.awt.*;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import javax.swing.*;

public class HeaderPanel extends JPanel {
    private final JLabel timeLabel;
    private final JLabel addressLabel;
    private final Runnable logoutCallback;

    public HeaderPanel(String username, Runnable logoutCallback) {
        this.logoutCallback = logoutCallback;
        setPreferredSize(new Dimension(1000, 65));
        setBackground(Theme.BG_PANEL);
        setBorder(BorderFactory.createMatteBorder(0, 0, 1, 0, Theme.BORDER));
        setLayout(new BorderLayout(15, 0));
        setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));

        // Left Branding & Welcome Banner
        JPanel leftBox = new JPanel(new GridLayout(2, 1, 2, 2));
        leftBox.setOpaque(false);

        JLabel welcomeLabel = new JLabel("Welcome to LifeDrop");
        welcomeLabel.setFont(new Font("Segoe UI", Font.BOLD, 20));
        welcomeLabel.setForeground(Theme.CYAN_ACCENT);

        addressLabel = new JLabel("📍 Active Delivery Location: " + OrderStore.getInstance().getCurrentAddress());
        addressLabel.setFont(Theme.FONT_SMALL);
        addressLabel.setForeground(Theme.TEXT_MUTED);

        leftBox.add(welcomeLabel);
        leftBox.add(addressLabel);
        add(leftBox, BorderLayout.WEST);

        // Center Status Badges
        JPanel centerBadges = new JPanel(new FlowLayout(FlowLayout.CENTER, 12, 8));
        centerBadges.setOpaque(false);

        centerBadges.add(createBadge("⚡ 3D TUNNEL: ACTIVE", Theme.CYAN_ACCENT));
        centerBadges.add(createBadge("🚠 ROPE SYSTEM: ONLINE", Theme.GREEN_SUCCESS));
        centerBadges.add(createBadge("🚑 SOS CORRIDOR: READY", Theme.RED_EMERGENCY));

        add(centerBadges, BorderLayout.CENTER);

        // Right Clock & User Profile / Logout
        JPanel rightBox = new JPanel(new FlowLayout(FlowLayout.RIGHT, 12, 5));
        rightBox.setOpaque(false);

        timeLabel = new JLabel();
        timeLabel.setFont(Theme.FONT_BOLD);
        timeLabel.setForeground(Theme.TEXT_MAIN);
        updateClock();

        Timer clockTimer = new Timer(1000, e -> updateClock());
        clockTimer.start();

        JLabel userTag = new JLabel("👤 " + (username != null && !username.isEmpty() ? username : "User"));
        userTag.setFont(Theme.FONT_SUBTITLE);
        userTag.setForeground(Theme.TEXT_MAIN);

        JButton logoutBtn = new JButton("Logout 🚪");
        logoutBtn.setFont(Theme.FONT_SMALL);
        logoutBtn.setBackground(Theme.BG_PANEL_ALT);
        logoutBtn.setForeground(Theme.TEXT_MUTED);
        logoutBtn.setFocusPainted(false);
        logoutBtn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        logoutBtn.addActionListener(e -> {
            if (logoutCallback != null) logoutCallback.run();
        });

        rightBox.add(timeLabel);
        rightBox.add(userTag);
        rightBox.add(logoutBtn);
        add(rightBox, BorderLayout.EAST);

        // Subscribe to location updates
        OrderStore.getInstance().addChangeListener(() -> {
            addressLabel.setText("📍 Active Delivery Location: " + OrderStore.getInstance().getCurrentAddress());
        });
    }

    private JLabel createBadge(String text, Color color) {
        JLabel badge = new JLabel(" " + text + " ");
        badge.setFont(Theme.FONT_SMALL);
        badge.setForeground(color);
        badge.setOpaque(true);
        badge.setBackground(new Color(color.getRed(), color.getGreen(), color.getBlue(), 25));
        badge.setBorder(BorderFactory.createLineBorder(color, 1));
        return badge;
    }

    private void updateClock() {
        LocalTime now = LocalTime.now();
        timeLabel.setText(now.format(DateTimeFormatter.ofPattern("HH:mm:ss")) + " EST");
    }
}
