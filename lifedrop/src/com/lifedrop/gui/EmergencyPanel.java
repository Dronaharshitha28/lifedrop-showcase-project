package com.lifedrop.gui;

import com.lifedrop.model.Order;
import com.lifedrop.model.OrderStore;
import java.awt.*;
import javax.swing.*;

public class EmergencyPanel extends JPanel {
    private final TunnelCanvasPanel tunnelCanvas;
    private final OrderMachinePanel machinePanel;
    private boolean sosActive = false;

    public EmergencyPanel(TunnelCanvasPanel tunnelCanvas, OrderMachinePanel machinePanel) {
        this.tunnelCanvas = tunnelCanvas;
        this.machinePanel = machinePanel;
        setBackground(Theme.BG_DARK);
        setLayout(new BorderLayout(15, 15));
        setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        // Header Title
        JPanel header = new JPanel(new BorderLayout());
        header.setOpaque(false);
        JLabel title = new JLabel("🚨 EMERGENCY SOS RESPONSE & AMBULANCE DISPATCH");
        title.setFont(Theme.FONT_TITLE);
        title.setForeground(Theme.RED_EMERGENCY);

        JLabel subtitle = new JLabel("Instant 1-Click Priority Dispatch via Dedicated Ambulance Corridor (Zero Traffic Line)");
        subtitle.setFont(Theme.FONT_BODY);
        subtitle.setForeground(Theme.TEXT_MUTED);

        header.add(title, BorderLayout.NORTH);
        header.add(subtitle, BorderLayout.SOUTH);
        add(header, BorderLayout.NORTH);

        // Center Content Split: Big SOS Call Button on Left, Quick Medical Emergency Options on Right
        JPanel centerGrid = new JPanel(new GridLayout(1, 2, 20, 20));
        centerGrid.setOpaque(false);

        // Left Panel: Big Pulsing Emergency SOS Call Button
        JPanel sosBox = new JPanel(new GridBagLayout());
        sosBox.setBackground(Theme.BG_PANEL_ALT);
        sosBox.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(Theme.RED_EMERGENCY, 2),
            BorderFactory.createEmptyBorder(20, 20, 20, 20)
        ));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0; gbc.gridy = 0; gbc.insets = new Insets(10, 10, 10, 10);

        JLabel sosIcon = new JLabel("🚨");
        sosIcon.setFont(new Font("Segoe UI", Font.PLAIN, 48));
        sosBox.add(sosIcon, gbc);

        gbc.gridy = 1;
        JButton sosButton = new JButton("TRIGGER EMERGENCY SOS CALL");
        sosButton.setFont(new Font("Segoe UI", Font.BOLD, 18));
        sosButton.setBackground(Theme.RED_EMERGENCY);
        sosButton.setForeground(Color.WHITE);
        sosButton.setFocusPainted(false);
        sosButton.setPreferredSize(new Dimension(320, 65));
        sosButton.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));

        sosButton.addActionListener(e -> triggerEmergencySOS());

        sosBox.add(sosButton, gbc);

        gbc.gridy = 2;
        JLabel sosStatus = new JLabel("Status: Standby 24/7 Priority Emergency Channel");
        sosStatus.setFont(Theme.FONT_SUBTITLE);
        sosStatus.setForeground(Theme.GREEN_SUCCESS);
        sosBox.add(sosStatus, gbc);

        centerGrid.add(sosBox);

        // Right Panel: Specific Emergency Presets
        JPanel presetsBox = new JPanel(new GridLayout(3, 1, 10, 10));
        presetsBox.setOpaque(false);

        presetsBox.add(createEmergencyPresetCard("🚑 Dispatch Critical Ambulance", "Dispatches high-speed Ambulance in Red Lane (EMG 10B)", "Immediate", () -> {
            dispatchEmergencyUnit("Critical Trauma Ambulance", Order.DeliveryMode.EMERGENCY_AMBULANCE, "EMG-10B");
        }));

        presetsBox.add(createEmergencyPresetCard("🫁 Rapid Oxygen & Resuscitator Pod", "High-pressure emergency oxygen tank via overhead cable", "2 Mins", () -> {
            dispatchEmergencyUnit("Rapid Oxygen Resuscitator", Order.DeliveryMode.OVERHEAD_ROPE_POD, "ROPE-OXY-01");
        }));

        presetsBox.add(createEmergencyPresetCard("💉 Antidote & Cardiac First-Aid Express", "EpiPen, Defibrillator & Anti-venom emergency kit", "3 Mins", () -> {
            dispatchEmergencyUnit("Cardiac First-Aid Kit", Order.DeliveryMode.OVERHEAD_ROPE_POD, "ROPE-AID-09");
        }));

        centerGrid.add(presetsBox);

        add(centerGrid, BorderLayout.CENTER);

        // Bottom Info Bar
        JPanel footer = new JPanel(new FlowLayout(FlowLayout.LEFT, 20, 5));
        footer.setOpaque(false);
        JLabel hotlines = new JLabel("☎️ Emergency Hotlines:  Medical SOS: 911  |  Tunnel Dispatch Control: 1-800-LIFEDROP  |  Trauma Center: Direct");
        hotlines.setFont(Theme.FONT_SUBTITLE);
        hotlines.setForeground(Theme.TEXT_MUTED);
        footer.add(hotlines);
        add(footer, BorderLayout.SOUTH);
    }

    private void triggerEmergencySOS() {
        sosActive = true;
        tunnelCanvas.triggerSpeedBoost();
        tunnelCanvas.triggerDispatchNotification("CRITICAL SOS AMBULANCE CALL", "EMERGENCY LANE");
        machinePanel.setLastProcessedItem("🚨 EMERGENCY SOS SIGNAL ACTIVATED -> Priority Dispatch Executing");

        String orderId = OrderStore.getInstance().createOrderId();
        Order sosOrder = new Order(orderId, "CRITICAL MEDICAL EMERGENCY SOS", "Trauma & Cardiac Care", 0.00,
            Order.OrderType.EMERGENCY_SOS, Order.DeliveryMode.EMERGENCY_AMBULANCE,
            OrderStore.getInstance().getCurrentAddress(), "AMBULANCE-EMG10B", 2);

        OrderStore.getInstance().addOrder(sosOrder);

        JOptionPane.showMessageDialog(this,
            "🚨 EMERGENCY SOS ACTIVATED!\n\n• High-Priority Ambulance dispatched in Red Lane\n• Tunnel traffic cleared & signals overridden\n• Emergency Medical Responders alerted\n\nETA: 2 Minutes! Stay on line.",
            "EMERGENCY BROADCAST ALERT", JOptionPane.WARNING_MESSAGE);
    }

    private void dispatchEmergencyUnit(String name, Order.DeliveryMode mode, String unitId) {
        tunnelCanvas.triggerSpeedBoost();
        tunnelCanvas.triggerDispatchNotification(name, mode.name());
        machinePanel.setLastProcessedItem("🚨 " + name + " -> Priority Tunnel Transit");

        String orderId = OrderStore.getInstance().createOrderId();
        Order emgOrder = new Order(orderId, name, "Emergency Care Unit", 0.00,
            Order.OrderType.EMERGENCY_SOS, mode,
            OrderStore.getInstance().getCurrentAddress(), unitId, 3);

        OrderStore.getInstance().addOrder(emgOrder);

        JOptionPane.showMessageDialog(this,
            "🚑 Emergency Unit Dispatched!\n\nUnit: " + name + "\nID: " + unitId + "\nMode: " + mode + "\nETA: ~3 Minutes!",
            "LifeDrop Emergency Response", JOptionPane.INFORMATION_MESSAGE);
    }

    private JPanel createEmergencyPresetCard(String title, String sub, String eta, Runnable action) {
        JPanel card = new JPanel(new BorderLayout(8, 8));
        card.setBackground(Theme.BG_PANEL_ALT);
        card.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(Theme.RED_EMERGENCY, 1),
            BorderFactory.createEmptyBorder(10, 12, 10, 12)
        ));

        JLabel titleLabel = new JLabel(title);
        titleLabel.setFont(Theme.FONT_HEADER);
        titleLabel.setForeground(Color.WHITE);

        JLabel subLabel = new JLabel(sub + " (ETA: " + eta + ")");
        subLabel.setFont(Theme.FONT_BODY);
        subLabel.setForeground(Theme.TEXT_MUTED);

        JPanel info = new JPanel(new GridLayout(2, 1, 2, 2));
        info.setOpaque(false);
        info.add(titleLabel);
        info.add(subLabel);

        JButton btn = new JButton("DISPATCH NOW 🚨");
        btn.setFont(Theme.FONT_BOLD);
        btn.setBackground(Theme.RED_EMERGENCY);
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btn.addActionListener(e -> action.run());

        card.add(info, BorderLayout.CENTER);
        card.add(btn, BorderLayout.EAST);

        return card;
    }
}
