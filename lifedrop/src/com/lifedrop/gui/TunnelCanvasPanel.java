package com.lifedrop.gui;

import java.awt.*;
import java.awt.geom.*;
import java.util.ArrayList;
import java.util.List;
import javax.swing.*;

public class TunnelCanvasPanel extends JPanel {
    private final Timer animationTimer;
    private double slideOffset = 0.0; // Horizontal slide offset (-1.0 to 1.0)
    private double globalTime = 0.0;
    private JSlider perspectiveSlider;
    private String activeAlertMessage = "SYSTEM STATUS: ALL TUNNEL LANES OPERATIONAL";

    // Vehicle positions (z from 1.0 back to 0.0 front)
    private final List<RopePod> ropePods = new ArrayList<>();
    private final List<FoodVehicle> foodVehicles = new ArrayList<>();
    private final List<AmbulanceVehicle> ambulances = new ArrayList<>();

    public TunnelCanvasPanel() {
        setBackground(Theme.BG_DARK);
        setLayout(new BorderLayout());

        // Controls bar at top of visualizer for sliding view
        JPanel controlBar = new JPanel(new FlowLayout(FlowLayout.RIGHT, 15, 5));
        controlBar.setOpaque(false);

        JLabel slideLabel = new JLabel("Slide Tunnel View:");
        slideLabel.setFont(Theme.FONT_SUBTITLE);
        slideLabel.setForeground(Theme.TEXT_MAIN);

        perspectiveSlider = new JSlider(-100, 100, 0);
        perspectiveSlider.setOpaque(false);
        perspectiveSlider.setPreferredSize(new Dimension(160, 20));
        perspectiveSlider.addChangeListener(e -> {
            slideOffset = perspectiveSlider.getValue() / 100.0;
            repaint();
        });

        JButton speedBoostBtn = new JButton("⚡ Speed Boost Vehicles");
        speedBoostBtn.setBackground(Theme.BG_PANEL_ALT);
        speedBoostBtn.setForeground(Theme.CYAN_ACCENT);
        speedBoostBtn.setFont(Theme.FONT_BOLD);
        speedBoostBtn.setFocusPainted(false);
        speedBoostBtn.setBorder(BorderFactory.createLineBorder(Theme.CYAN_ACCENT, 1));
        speedBoostBtn.addActionListener(e -> triggerSpeedBoost());

        controlBar.add(slideLabel);
        controlBar.add(perspectiveSlider);
        controlBar.add(speedBoostBtn);
        add(controlBar, BorderLayout.NORTH);

        // Initialize vehicles
        initVehicles();

        // Animation timer ~60 FPS
        animationTimer = new Timer(16, e -> {
            globalTime += 0.02;
            updateVehicles();
            repaint();
        });
        animationTimer.start();
    }

    private void initVehicles() {
        ropePods.clear();
        foodVehicles.clear();
        ambulances.clear();

        // Rope pods (Overhead)
        ropePods.add(new RopePod(0.8, 0.003));
        ropePods.add(new RopePod(0.5, 0.0035));
        ropePods.add(new RopePod(0.2, 0.004));

        // Food Delivery Pods (Left lane)
        foodVehicles.add(new FoodVehicle(0.9, 0.0045, "08"));
        foodVehicles.add(new FoodVehicle(0.55, 0.005, "12"));
        foodVehicles.add(new FoodVehicle(0.15, 0.0055, "05"));

        // Emergency Ambulances (Right lane)
        ambulances.add(new AmbulanceVehicle(0.75, 0.007, "EMG 10B"));
        ambulances.add(new AmbulanceVehicle(0.30, 0.008, "EMG 04A"));
    }

    public void triggerSpeedBoost() {
        for (RopePod rp : ropePods) rp.speed *= 1.8;
        for (FoodVehicle fv : foodVehicles) fv.speed *= 1.8;
        for (AmbulanceVehicle am : ambulances) am.speed *= 1.8;
        activeAlertMessage = "⚡ HIGH-SPEED DISPATCH MODE ACTIVATED IN TUNNEL!";
        
        Timer resetTimer = new Timer(3000, e -> {
            initVehicles();
            activeAlertMessage = "SYSTEM STATUS: ALL TUNNEL LANES OPERATIONAL";
        });
        resetTimer.setRepeats(false);
        resetTimer.start();
    }

    public void triggerDispatchNotification(String title, String vehicleType) {
        activeAlertMessage = "🚀 DISPATCHING " + title.toUpperCase() + " VIA " + vehicleType + "!";
    }

    private void updateVehicles() {
        for (RopePod rp : ropePods) {
            rp.z -= rp.speed;
            if (rp.z < 0.05) rp.z = 0.95;
        }
        for (FoodVehicle fv : foodVehicles) {
            fv.z -= fv.speed;
            if (fv.z < 0.05) fv.z = 0.95;
        }
        for (AmbulanceVehicle am : ambulances) {
            am.z -= am.speed;
            if (am.z < 0.05) am.z = 0.95;
        }
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g;
        Theme.enableAntiAliasing(g2);

        int w = getWidth();
        int h = getHeight();

        // 1. Draw Arching 3D Perspective Tunnel Background
        draw3DTunnel(g2, w, h);

        // 2. Draw Overhead Cable Track & Rope Pods
        drawOverheadRopeSystem(g2, w, h);

        // 3. Draw Left Lane (AI Food Delivery) & Vehicles
        drawFoodVehicleLane(g2, w, h);

        // 4. Draw Right Lane (Emergency Ambulance Corridor) & Ambulances
        drawAmbulanceLane(g2, w, h);

        // 5. Overlay Graphics & Feature Badges (Matching Image 2)
        drawTunnelOverlaysAndBadges(g2, w, h);
    }

    private void draw3DTunnel(Graphics2D g2, int w, int h) {
        // Vanishing point shift based on slideOffset
        int vpX = (int) (w * 0.5 + slideOffset * w * 0.25);
        int vpY = (int) (h * 0.38);

        // Tunnel gradient background (deep metallic blue dark depth)
        GradientPaint bgGrad = new GradientPaint(w/2, 0, new Color(5, 10, 18), w/2, h, new Color(15, 20, 30));
        g2.setPaint(bgGrad);
        g2.fillRect(0, 0, w, h);

        // Arching tunnel ceiling rings (perspective loops)
        g2.setStroke(new BasicStroke(1.5f));
        for (int i = 10; i >= 1; i--) {
            double depth = i / 10.0;
            int rx = (int) ((w * 0.48) * (1.0 - depth * 0.8));
            int ry = (int) ((h * 0.55) * (1.0 - depth * 0.8));
            int cx = vpX;
            int cy = (int) (vpY + (h * 0.1) * (1.0 - depth));

            Color arcColor = new Color(40, 60, 90, (int) (200 * (1.0 - depth * 0.5)));
            g2.setColor(arcColor);
            g2.drawArc(cx - rx, cy - ry, rx * 2, ry * 2, 0, 180);

            // Overhead tunnel lamps (glowing lights along arch ceiling)
            int lampX1 = cx - (int)(rx * 0.7);
            int lampX2 = cx + (int)(rx * 0.7);
            int lampY = cy - (int)(ry * 0.8);
            g2.setColor(new Color(255, 240, 200, (int)(255 * (1 - depth * 0.6))));
            g2.fillOval(lampX1 - 3, lampY - 2, 6, 4);
            g2.fillOval(lampX2 - 3, lampY - 2, 6, 4);
        }

        // Concrete tunnel divider wall (separating food lane & ambulance lane)
        int wallBottomX = (int) (w * 0.52 + slideOffset * w * 0.15);
        int wallTopX = vpX;
        Polygon dividerWall = new Polygon();
        dividerWall.addPoint(wallTopX, vpY);
        dividerWall.addPoint(wallBottomX, h);
        dividerWall.addPoint(wallBottomX + 25, h);
        dividerWall.addPoint(wallTopX + 5, vpY);
        g2.setColor(new Color(30, 36, 48));
        g2.fill(dividerWall);
        g2.setColor(new Color(60, 70, 90));
        g2.draw(dividerWall);
    }

    private void drawOverheadRopeSystem(Graphics2D g2, int w, int h) {
        int vpX = (int) (w * 0.5 + slideOffset * w * 0.25);
        int vpY = (int) (h * 0.38);

        // Overhead Cable Tracks (Left side high rail)
        int trackStartX = (int) (w * 0.28 + slideOffset * w * 0.1);
        int trackStartY = (int) (h * 0.12);

        g2.setColor(new Color(180, 200, 220));
        g2.setStroke(new BasicStroke(3.0f));
        g2.drawLine(vpX - 40, vpY - 50, trackStartX, trackStartY);
        g2.setStroke(new BasicStroke(1.5f));
        g2.drawLine(vpX - 35, vpY - 45, trackStartX + 10, trackStartY + 5);

        // Render Rope Pods (Sorted by Z back to front)
        List<RopePod> sortedPods = new ArrayList<>(ropePods);
        sortedPods.sort((p1, p2) -> Double.compare(p2.z, p1.z));

        for (RopePod pod : sortedPods) {
            double scale = 0.2 + (1.0 - pod.z) * 0.8;
            int x = (int) (vpX - 40 + (trackStartX - (vpX - 40)) * (1.0 - pod.z));
            int y = (int) (vpY - 50 + (trackStartY - (vpY - 50)) * (1.0 - pod.z));

            int podW = (int) (48 * scale);
            int podH = (int) (40 * scale);
            int cableLen = (int) (35 * scale);

            // Hanging cable line
            g2.setColor(new Color(150, 160, 180));
            g2.setStroke(new BasicStroke((float)(2.0 * scale)));
            g2.drawLine(x, y, x, y + cableLen);

            // Pod Body (White glowing capsule with Red Cross)
            int podX = x - podW / 2;
            int podY = y + cableLen;

            // Pod shadow/glow
            g2.setColor(new Color(255, 42, 95, (int)(80 * scale)));
            g2.fillRoundRect(podX - 4, podY - 2, podW + 8, podH + 6, 12, 12);

            // Pod main hull
            GradientPaint podGrad = new GradientPaint(podX, podY, new Color(245, 248, 255), podX + podW, podY + podH, new Color(180, 195, 215));
            g2.setPaint(podGrad);
            g2.fillRoundRect(podX, podY, podW, podH, 10, 10);

            // Red Cross Symbol on Pod
            g2.setColor(Theme.RED_EMERGENCY);
            int crossSize = (int) (14 * scale);
            int cx = podX + podW / 2;
            int cy = podY + podH / 2 - 2;
            int arm = Math.max(2, (int) (4 * scale));
            g2.fillRect(cx - arm / 2, cy - crossSize / 2, arm, crossSize);
            g2.fillRect(cx - crossSize / 2, cy - arm / 2, crossSize, arm);

            // "MEDICINE DELIVERY" text on pod
            if (scale > 0.45) {
                g2.setColor(new Color(20, 25, 35));
                g2.setFont(new Font("Segoe UI", Font.BOLD, Math.max(7, (int) (9 * scale))));
                FontMetrics fm = g2.getFontMetrics();
                g2.drawString("MEDICINE", cx - fm.stringWidth("MEDICINE") / 2, podY + podH - (int)(10 * scale));
            }

            // Bottom Red LED Beacon
            g2.setColor(Theme.RED_EMERGENCY);
            g2.fillOval(cx - (int)(4*scale), podY + podH - (int)(3*scale), (int)(8*scale), (int)(4*scale));
        }
    }

    private void drawFoodVehicleLane(Graphics2D g2, int w, int h) {
        int vpX = (int) (w * 0.5 + slideOffset * w * 0.25);
        int vpY = (int) (h * 0.38);

        // Road surface (Left Lane)
        Polygon roadLeft = new Polygon();
        roadLeft.addPoint((int)(w * 0.02), h);
        roadLeft.addPoint((int)(w * 0.50 + slideOffset * w * 0.15), h);
        roadLeft.addPoint(vpX, vpY);
        roadLeft.addPoint((int)(vpX - w * 0.25), vpY);

        g2.setColor(new Color(18, 24, 34));
        g2.fill(roadLeft);

        // Glowing Cyan Speed Markers on Road
        g2.setColor(Theme.CYAN_ACCENT);
        g2.setStroke(new BasicStroke(2.0f));
        for (int i = 1; i <= 8; i++) {
            double factor = i / 8.0;
            int lx1 = (int) (vpX - (w * 0.25) * factor + (slideOffset * w * 0.1) * (1 - factor));
            int ly1 = (int) (vpY + (h - vpY) * factor);
            int lx2 = lx1 + (int)(40 * factor);
            g2.drawLine(lx1, ly1, lx2, ly1);
        }

        // Render Food Vehicles (Orange Autonomous Vans)
        List<FoodVehicle> sortedVehicles = new ArrayList<>(foodVehicles);
        sortedVehicles.sort((v1, v2) -> Double.compare(v2.z, v1.z));

        for (FoodVehicle fv : sortedVehicles) {
            double scale = 0.2 + (1.0 - fv.z) * 0.85;
            int vx = (int) (vpX - (w * 0.15) * (1.0 - fv.z) + (slideOffset * w * 0.2) * fv.z);
            int vy = (int) (vpY + (h * 0.58) * (1.0 - fv.z));

            int vW = (int) (80 * scale);
            int vH = (int) (65 * scale);

            int posX = vx - vW / 2;
            int posY = vy - vH / 2;

            // Cyan road motion glow
            g2.setColor(new Color(0, 240, 255, (int)(70 * scale)));
            g2.fillOval(posX - 5, posY + vH - 5, vW + 10, (int)(15 * scale));

            // Orange Futuristic Van Chassis
            GradientPaint vanGrad = new GradientPaint(posX, posY, new Color(255, 120, 20), posX + vW, posY + vH, new Color(200, 70, 0));
            g2.setPaint(vanGrad);
            g2.fillRoundRect(posX, posY, vW, vH, 14, 14);

            // Rear Screen / Window ("FOOD DELIVERY")
            int scrW = (int) (60 * scale);
            int scrH = (int) (32 * scale);
            int scrX = posX + (vW - scrW) / 2;
            int scrY = posY + (int)(10 * scale);

            g2.setColor(new Color(10, 15, 22));
            g2.fillRoundRect(scrX, scrY, scrW, scrH, 6, 6);
            g2.setColor(Theme.CYAN_ACCENT);
            g2.drawRoundRect(scrX, scrY, scrW, scrH, 6, 6);

            if (scale > 0.4) {
                g2.setFont(new Font("Segoe UI", Font.BOLD, Math.max(8, (int) (10 * scale))));
                g2.setColor(Color.WHITE);
                FontMetrics fm = g2.getFontMetrics();
                g2.drawString("FOOD", scrX + (scrW - fm.stringWidth("FOOD")) / 2, scrY + (int)(14 * scale));
                g2.drawString("DELIVERY", scrX + (scrW - fm.stringWidth("DELIVERY")) / 2, scrY + (int)(26 * scale));
            }

            // Lower Bumper & License / Vehicle ID
            g2.setColor(new Color(25, 30, 40));
            g2.fillRect(posX + (int)(10*scale), posY + vH - (int)(16*scale), vW - (int)(20*scale), (int)(12*scale));
            g2.setColor(Theme.CYAN_ACCENT);
            g2.setFont(new Font("Segoe UI", Font.BOLD, Math.max(8, (int) (11 * scale))));
            g2.drawString(fv.id, posX + vW/2 - 6, posY + vH - (int)(6*scale));

            // Rear Red Tail Lights
            g2.setColor(Color.RED);
            g2.fillRect(posX + (int)(6*scale), posY + vH - (int)(14*scale), (int)(10*scale), (int)(5*scale));
            g2.fillRect(posX + vW - (int)(16*scale), posY + vH - (int)(14*scale), (int)(10*scale), (int)(5*scale));
        }
    }

    private void drawAmbulanceLane(Graphics2D g2, int w, int h) {
        int vpX = (int) (w * 0.5 + slideOffset * w * 0.25);
        int vpY = (int) (h * 0.38);

        // Road surface (Right Emergency Lane)
        Polygon roadRight = new Polygon();
        roadRight.addPoint((int)(w * 0.54 + slideOffset * w * 0.15), h);
        roadRight.addPoint((int)(w * 0.98), h);
        roadRight.addPoint((int)(vpX + w * 0.22), vpY);
        roadRight.addPoint(vpX, vpY);

        g2.setColor(new Color(24, 16, 22));
        g2.fill(roadRight);

        // Glowing Red Emergency Lane Border Lines
        g2.setColor(Theme.RED_EMERGENCY);
        g2.setStroke(new BasicStroke(3.0f));
        g2.drawLine((int)(w * 0.54 + slideOffset * w * 0.15), h, vpX, vpY);

        // Large Side Wall Signboard: "EMERGENCY AMBULANCE LANE"
        int signX = (int) (w * 0.72 + slideOffset * w * 0.1);
        int signY = (int) (h * 0.22);
        int signW = (int) (w * 0.24);
        int signH = (int) (h * 0.24);

        g2.setColor(new Color(20, 10, 15, 230));
        g2.fillRoundRect(signX, signY, signW, signH, 12, 12);
        g2.setColor(Theme.RED_EMERGENCY);
        g2.setStroke(new BasicStroke(2.0f));
        g2.drawRoundRect(signX, signY, signW, signH, 12, 12);

        // Sign Text
        g2.setColor(Theme.RED_EMERGENCY);
        g2.setFont(new Font("Segoe UI", Font.BOLD, Math.max(11, signW / 18)));
        g2.drawString("EMERGENCY", signX + 15, signY + 25);
        g2.setColor(Color.WHITE);
        g2.drawString("AMBULANCE LANE", signX + 15, signY + 45);

        g2.setFont(new Font("Segoe UI", Font.PLAIN, Math.max(9, signW / 24)));
        g2.setColor(Theme.TEXT_MUTED);
        g2.drawString("• Separate Side Road", signX + 15, signY + 70);
        g2.drawString("• For Ambulance Only", signX + 15, signY + 88);
        g2.drawString("• Fastest Emergency Access", signX + 15, signY + 106);

        // Render Ambulances
        List<AmbulanceVehicle> sortedAmbulances = new ArrayList<>(ambulances);
        sortedAmbulances.sort((a1, a2) -> Double.compare(a2.z, a1.z));

        for (AmbulanceVehicle am : sortedAmbulances) {
            double scale = 0.25 + (1.0 - am.z) * 0.85;
            int ax = (int) (vpX + (w * 0.20) * (1.0 - am.z) + (slideOffset * w * 0.1) * am.z);
            int ay = (int) (vpY + (h * 0.58) * (1.0 - am.z));

            int aW = (int) (90 * scale);
            int aH = (int) (80 * scale);

            int posX = ax - aW / 2;
            int posY = ay - aH / 2;

            // Red Emergency Ground Glow
            g2.setColor(new Color(255, 42, 95, (int)(100 * scale)));
            g2.fillOval(posX - 10, posY + aH - 8, aW + 20, (int)(20 * scale));

            // Modern High-Tech White Ambulance Body
            GradientPaint ambGrad = new GradientPaint(posX, posY, new Color(250, 252, 255), posX + aW, posY + aH, new Color(200, 210, 225));
            g2.setPaint(ambGrad);
            g2.fillRoundRect(posX, posY, aW, aH, 12, 12);

            // Red Cross & AMBULANCE Title
            g2.setColor(Theme.RED_EMERGENCY);
            int crossSize = (int) (22 * scale);
            int cx = posX + aW / 2;
            int cy = posY + (int) (32 * scale);
            int arm = Math.max(3, (int) (6 * scale));
            g2.fillRect(cx - arm / 2, cy - crossSize / 2, arm, crossSize);
            g2.fillRect(cx - crossSize / 2, cy - arm / 2, crossSize, arm);

            if (scale > 0.4) {
                g2.setFont(new Font("Segoe UI", Font.BOLD, Math.max(9, (int) (12 * scale))));
                g2.drawString("AMBULANCE", cx - (int)(32*scale), posY + aH - (int)(22*scale));
            }

            // License Plate
            g2.setColor(new Color(30, 35, 45));
            g2.fillRect(cx - (int)(20*scale), posY + aH - (int)(14*scale), (int)(40*scale), (int)(10*scale));
            g2.setColor(Color.YELLOW);
            g2.setFont(new Font("Segoe UI", Font.BOLD, Math.max(7, (int) (9 * scale))));
            g2.drawString(am.license, cx - (int)(16*scale), posY + aH - (int)(6*scale));

            // Alternating Red & Blue Siren Lights on Roof
            boolean flashToggle = ((int)(globalTime * 10) % 2 == 0);
            g2.setColor(flashToggle ? Theme.RED_EMERGENCY : new Color(0, 140, 255));
            g2.fillOval(posX + (int)(10*scale), posY + 2, (int)(12*scale), (int)(8*scale));
            g2.setColor(!flashToggle ? Theme.RED_EMERGENCY : new Color(0, 140, 255));
            g2.fillOval(posX + aW - (int)(22*scale), posY + 2, (int)(12*scale), (int)(8*scale));
        }
    }

    private void drawTunnelOverlaysAndBadges(Graphics2D g2, int w, int h) {
        // System Alert Banner at Top
        g2.setColor(new Color(15, 22, 32, 220));
        g2.fillRect(20, 35, w - 40, 28);
        g2.setColor(Theme.CYAN_ACCENT);
        g2.setFont(Theme.FONT_SUBTITLE);
        g2.drawString(activeAlertMessage, 30, 54);

        // Feature Showcase Bar (Bottom - Matching Image 2)
        int barH = 45;
        int barY = h - barH;
        g2.setColor(new Color(10, 14, 20, 245));
        g2.fillRect(0, barY, w, barH);
        g2.setColor(Theme.BORDER);
        g2.drawLine(0, barY, w, barY);

        int colW = w / 5;
        g2.setFont(Theme.FONT_SMALL);

        // 1. AI Tech
        drawBadgeItem(g2, 0 * colW, barY, colW, barH, "⚡ AI TECHNOLOGY", "Smart & Efficient Delivery", Theme.CYAN_ACCENT);
        // 2. Rope Delivery System
        drawBadgeItem(g2, 1 * colW, barY, colW, barH, "🚠 ROPE DELIVERY", "Medicine Delivered in Minutes", Theme.RED_EMERGENCY);
        // 3. Separate Ambulance Lane
        drawBadgeItem(g2, 2 * colW, barY, colW, barH, "🚑 AMBULANCE LANE", "No Delays, Emergency Only", Theme.RED_EMERGENCY);
        // 4. 24/7 Availability
        drawBadgeItem(g2, 3 * colW, barY, colW, barH, "⏱️ 24/7 AVAILABILITY", "Always Ready to Dispatch", Theme.GREEN_SUCCESS);
        // 5. Save Time Save Lives
        drawBadgeItem(g2, 4 * colW, barY, colW, barH, "❤️ SAVE LIVES", "Every Second Matters", Theme.YELLOW_WARN);
    }

    private void drawBadgeItem(Graphics2D g2, int x, int y, int w, int h, String title, String sub, Color color) {
        g2.setColor(color);
        g2.setFont(Theme.FONT_BOLD);
        g2.drawString(title, x + 10, y + 18);
        g2.setColor(Theme.TEXT_MUTED);
        g2.setFont(Theme.FONT_SMALL);
        g2.drawString(sub, x + 10, y + 34);

        g2.setColor(Theme.BORDER);
        g2.drawLine(x + w - 1, y + 5, x + w - 1, y + h - 5);
    }

    // Vehicle state helper classes
    private static class RopePod {
        double z; double speed;
        RopePod(double z, double speed) { this.z = z; this.speed = speed; }
    }
    private static class FoodVehicle {
        double z; double speed; String id;
        FoodVehicle(double z, double speed, String id) { this.z = z; this.speed = speed; this.id = id; }
    }
    private static class AmbulanceVehicle {
        double z; double speed; String license;
        AmbulanceVehicle(double z, double speed, String license) { this.z = z; this.speed = speed; this.license = license; }
    }
}
