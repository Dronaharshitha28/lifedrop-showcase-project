package com.lifedrop.gui;

import com.lifedrop.model.OrderStore;
import java.awt.*;
import javax.swing.*;

public class LocationPanel extends JPanel {
    private final JTextField addressField;
    private final JLabel currentLocDisplay;

    public LocationPanel() {
        setBackground(Theme.BG_DARK);
        setLayout(new BorderLayout(15, 15));
        setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        // Header
        JPanel header = new JPanel(new BorderLayout());
        header.setOpaque(false);
        JLabel title = new JLabel("📍 DELIVERY LOCATION & GPS HUB MAP");
        title.setFont(Theme.FONT_TITLE);
        title.setForeground(Theme.YELLOW_WARN);

        JLabel subtitle = new JLabel("Manage delivery destination pin for high-speed overhead rope pods and emergency ambulances.");
        subtitle.setFont(Theme.FONT_BODY);
        subtitle.setForeground(Theme.TEXT_MUTED);

        header.add(title, BorderLayout.NORTH);
        header.add(subtitle, BorderLayout.SOUTH);
        add(header, BorderLayout.NORTH);

        // Center Content Split: Left Location Form, Right Simulated Map Box
        JPanel centerGrid = new JPanel(new GridLayout(1, 2, 20, 20));
        centerGrid.setOpaque(false);

        // Left Form
        JPanel formBox = new JPanel();
        formBox.setLayout(new BoxLayout(formBox, BoxLayout.Y_AXIS));
        formBox.setBackground(Theme.BG_PANEL_ALT);
        formBox.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(Theme.BORDER, 1),
            BorderFactory.createEmptyBorder(20, 20, 20, 20)
        ));

        JLabel currentTitle = new JLabel("Current Delivery Destination:");
        currentTitle.setFont(Theme.FONT_BOLD);
        currentTitle.setForeground(Theme.TEXT_MUTED);

        currentLocDisplay = new JLabel(OrderStore.getInstance().getCurrentAddress());
        currentLocDisplay.setFont(Theme.FONT_HEADER);
        currentLocDisplay.setForeground(Theme.CYAN_ACCENT);

        formBox.add(currentTitle);
        formBox.add(Box.createRigidArea(new Dimension(0, 6)));
        formBox.add(currentLocDisplay);
        formBox.add(Box.createRigidArea(new Dimension(0, 20)));

        JLabel inputTitle = new JLabel("Update Address / Drop-Off Station:");
        inputTitle.setFont(Theme.FONT_SUBTITLE);
        inputTitle.setForeground(Theme.TEXT_MAIN);

        addressField = new JTextField(OrderStore.getInstance().getCurrentAddress());
        addressField.setFont(Theme.FONT_BODY);
        addressField.setBackground(Theme.BG_DARK);
        addressField.setForeground(Color.WHITE);
        addressField.setCaretColor(Color.WHITE);
        addressField.setMaximumSize(new Dimension(500, 38));
        addressField.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(Theme.CYAN_ACCENT, 1),
            BorderFactory.createEmptyBorder(6, 10, 6, 10)
        ));

        formBox.add(inputTitle);
        formBox.add(Box.createRigidArea(new Dimension(0, 8)));
        formBox.add(addressField);
        formBox.add(Box.createRigidArea(new Dimension(0, 15)));

        JButton updateBtn = new JButton("UPDATE DELIVERY LOCATION 📍");
        updateBtn.setFont(Theme.FONT_BOLD);
        updateBtn.setBackground(Theme.YELLOW_WARN);
        updateBtn.setForeground(Color.BLACK);
        updateBtn.setFocusPainted(false);
        updateBtn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));

        updateBtn.addActionListener(e -> {
            String newAddr = addressField.getText().trim();
            if (!newAddr.isEmpty()) {
                OrderStore.getInstance().setCurrentAddress(newAddr);
                currentLocDisplay.setText(newAddr);
                JOptionPane.showMessageDialog(this, "📍 Location Updated to:\n" + newAddr, "LifeDrop Location Hub", JOptionPane.INFORMATION_MESSAGE);
            }
        });

        formBox.add(updateBtn);
        formBox.add(Box.createRigidArea(new Dimension(0, 25)));

        // Preset Quick Buttons
        JLabel presetTitle = new JLabel("Quick Location Presets:");
        presetTitle.setFont(Theme.FONT_BOLD);
        presetTitle.setForeground(Theme.TEXT_MUTED);
        formBox.add(presetTitle);
        formBox.add(Box.createRigidArea(new Dimension(0, 8)));

        addPresetButton(formBox, "🏠 Home: Sector 7, Block B, Medical Hub Tower #4");
        addPresetButton(formBox, "🏢 Work: Tech Park Plaza, 12th Floor Drone Landing Bay");
        addPresetButton(formBox, "🏥 Hospital: City General Emergency Trauma Bay #1");

        centerGrid.add(formBox);

        // Right Simulated Map Visualizer Panel
        JPanel mapBox = new MapCanvasPanel();
        mapBox.setBackground(Theme.BG_PANEL_ALT);
        mapBox.setBorder(BorderFactory.createLineBorder(Theme.CYAN_ACCENT, 1));
        centerGrid.add(mapBox);

        add(centerGrid, BorderLayout.CENTER);
    }

    private void addPresetButton(JPanel container, String presetText) {
        JButton btn = new JButton(presetText);
        btn.setFont(Theme.FONT_BODY);
        btn.setForeground(Theme.TEXT_MAIN);
        btn.setBackground(Theme.BG_PANEL);
        btn.setFocusPainted(false);
        btn.setHorizontalAlignment(SwingConstants.LEFT);
        btn.setMaximumSize(new Dimension(500, 32));
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btn.addActionListener(e -> {
            addressField.setText(presetText);
            OrderStore.getInstance().setCurrentAddress(presetText);
            currentLocDisplay.setText(presetText);
        });
        container.add(btn);
        container.add(Box.createRigidArea(new Dimension(0, 6)));
    }

    // Canvas drawing simulation for GPS Map Grid
    private static class MapCanvasPanel extends JPanel {
        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            Graphics2D g2 = (Graphics2D) g;
            Theme.enableAntiAliasing(g2);

            int w = getWidth();
            int h = getHeight();

            // Dark Map Background
            g2.setColor(new Color(15, 20, 28));
            g2.fillRect(0, 0, w, h);

            // Grid lines
            g2.setColor(new Color(30, 40, 55));
            g2.setStroke(new BasicStroke(1.0f));
            for (int x = 0; x < w; x += 30) g2.drawLine(x, 0, x, h);
            for (int y = 0; y < h; y += 30) g2.drawLine(0, y, w, y);

            // Tunnel arterial route lines
            g2.setColor(Theme.CYAN_ACCENT);
            g2.setStroke(new BasicStroke(3.0f));
            g2.drawLine(40, h/2, w - 40, h/2);

            g2.setColor(Theme.RED_EMERGENCY);
            g2.setStroke(new BasicStroke(3.0f));
            g2.drawLine(w/2, 40, w/2, h - 40);

            // Central Tunnel Station Node
            g2.setColor(Theme.CYAN_ACCENT);
            g2.fillOval(w/2 - 12, h/2 - 12, 24, 24);
            g2.setColor(Color.WHITE);
            g2.fillOval(w/2 - 6, h/2 - 6, 12, 12);

            // Delivery Pin (User Location)
            int pinX = w / 2 + 70;
            int pinY = h / 2 - 50;

            g2.setColor(Theme.YELLOW_WARN);
            g2.fillOval(pinX - 10, pinY - 10, 20, 20);
            g2.setColor(Color.BLACK);
            g2.fillOval(pinX - 4, pinY - 4, 8, 8);

            // Glowing route line to location pin
            g2.setColor(Theme.YELLOW_WARN);
            g2.setStroke(new BasicStroke(2.0f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND, 0, new float[]{6, 6}, 0));
            g2.drawLine(w/2, h/2, pinX, pinY);

            // Map Labels
            g2.setFont(Theme.FONT_BOLD);
            g2.setColor(Theme.CYAN_ACCENT);
            g2.drawString("🚇 LIFEDROP MAIN AI TUNNEL HUB", 30, h/2 - 15);

            g2.setColor(Theme.YELLOW_WARN);
            g2.drawString("📍 YOUR DROP-OFF STATION (PIN #04)", pinX - 120, pinY - 18);
        }
    }
}
