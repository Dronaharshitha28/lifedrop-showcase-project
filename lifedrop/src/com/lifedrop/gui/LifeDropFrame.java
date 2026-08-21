package com.lifedrop.gui;

import java.awt.*;
import javax.swing.*;

public class LifeDropFrame extends JFrame {
    private final CardLayout rootCardLayout = new CardLayout();
    private final JPanel rootPanel = new JPanel(rootCardLayout);

    private LoginPanel loginPanel;
    private JPanel dashboardPanel;
    private HeaderPanel headerPanel;
    private SidebarPanel sidebarPanel;
    private OrderMachinePanel orderMachinePanel;
    private TunnelCanvasPanel tunnelCanvasPanel;

    private final CardLayout contentCardLayout = new CardLayout();
    private final JPanel contentViewPanel = new JPanel(contentCardLayout);

    private MedicinePanel medicinePanel;
    private FoodPanel foodPanel;
    private EmergencyPanel emergencyPanel;
    private OrdersPanel ordersPanel;
    private LocationPanel locationPanel;

    public LifeDropFrame() {
        setTitle("LifeDrop - AI 3D Delivery Tunnel Showcase Prototype");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1280, 850);
        setMinimumSize(new Dimension(1024, 720));
        setLocationRelativeTo(null);

        // Initialize Login screen
        loginPanel = new LoginPanel(username -> {
            buildDashboard(username);
            rootCardLayout.show(rootPanel, "DASHBOARD");
        });

        rootPanel.add(loginPanel, "LOGIN");

        add(rootPanel);
        rootCardLayout.show(rootPanel, "LOGIN");
    }

    private void buildDashboard(String username) {
        dashboardPanel = new JPanel(new BorderLayout());
        dashboardPanel.setBackground(Theme.BG_DARK);

        // 1. Top Header with "Welcome to LifeDrop"
        headerPanel = new HeaderPanel(username, () -> rootCardLayout.show(rootPanel, "LOGIN"));
        dashboardPanel.add(headerPanel, BorderLayout.NORTH);

        // 2. Center Container (Splits upper Order Machine Panel + Left Sidebar + Main Content Views)
        JPanel mainCenterPanel = new JPanel(new BorderLayout());
        mainCenterPanel.setOpaque(false);

        // Upper Machine & Operator Station (Upper top area above main views)
        orderMachinePanel = new OrderMachinePanel();
        mainCenterPanel.add(orderMachinePanel, BorderLayout.NORTH);

        // 3D Tunnel Canvas Panel (Image 2 exact match bottom visualizer)
        tunnelCanvasPanel = new TunnelCanvasPanel();
        tunnelCanvasPanel.setPreferredSize(new Dimension(1280, 320));

        // 3. Content Views
        medicinePanel = new MedicinePanel(tunnelCanvasPanel, orderMachinePanel);
        foodPanel = new FoodPanel(tunnelCanvasPanel, orderMachinePanel);
        emergencyPanel = new EmergencyPanel(tunnelCanvasPanel, orderMachinePanel);
        ordersPanel = new OrdersPanel();
        locationPanel = new LocationPanel();

        contentViewPanel.setOpaque(false);
        contentViewPanel.add(medicinePanel, "MEDICINE");
        contentViewPanel.add(foodPanel, "FOOD");
        contentViewPanel.add(emergencyPanel, "EMERGENCY");
        contentViewPanel.add(ordersPanel, "ORDERS");
        contentViewPanel.add(locationPanel, "LOCATION");

        // 4. Left Sidebar Menu (Matching sketch options)
        sidebarPanel = new SidebarPanel(tabName -> {
            contentCardLayout.show(contentViewPanel, tabName);
        });

        mainCenterPanel.add(sidebarPanel, BorderLayout.WEST);
        mainCenterPanel.add(contentViewPanel, BorderLayout.CENTER);

        // Split center content and 3D Tunnel Visualizer vertically
        JSplitPane verticalSplit = new JSplitPane(JSplitPane.VERTICAL_SPLIT, mainCenterPanel, tunnelCanvasPanel);
        verticalSplit.setOpaque(false);
        verticalSplit.setBorder(null);
        verticalSplit.setDividerSize(6);
        verticalSplit.setResizeWeight(0.55);

        dashboardPanel.add(verticalSplit, BorderLayout.CENTER);

        rootPanel.add(dashboardPanel, "DASHBOARD");
        dashboardPanel.revalidate();
        dashboardPanel.repaint();
    }
}
