package com.lifedrop.gui;

import java.awt.*;
import javax.swing.*;

public class OrderMachinePanel extends JPanel {
    private double conveyorOffset = 0.0;
    private final Timer machineTimer;
    private String lastProcessedItem = "Paracetamol & Dolo 650 -> Dispatched to Overhead Rope Pod";

    public OrderMachinePanel() {
        setPreferredSize(new Dimension(800, 110));
        setBackground(Theme.BG_PANEL);
        setBorder(BorderFactory.createMatteBorder(0, 0, 2, 0, Theme.BORDER));

        machineTimer = new Timer(30, e -> {
            conveyorOffset = (conveyorOffset + 2.0) % 40.0;
            repaint();
        });
        machineTimer.start();
    }

    public void setLastProcessedItem(String item) {
        this.lastProcessedItem = item;
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g;
        Theme.enableAntiAliasing(g2);

        int w = getWidth();
        int h = getHeight();

        // Dark industrial background gradient
        GradientPaint bg = new GradientPaint(0, 0, new Color(18, 23, 32), 0, h, new Color(26, 33, 46));
        g2.setPaint(bg);
        g2.fillRect(0, 0, w, h);

        // Header Title Tag
        g2.setColor(Theme.CYAN_ACCENT);
        g2.setFont(Theme.FONT_BOLD);
        g2.drawString("⚙️ CENTRAL ORDER FULFILLMENT MACHINE & OPERATOR HUB", 15, 20);

        g2.setColor(Theme.TEXT_MUTED);
        g2.setFont(Theme.FONT_SMALL);
        g2.drawString("Active Machine: " + lastProcessedItem, 15, 36);

        // Machine Structure Frame (Metal Overhead Gantry)
        g2.setColor(new Color(45, 55, 75));
        g2.fillRect(15, 45, w - 30, 8);
        g2.fillRect(15, 45, 8, 55);
        g2.fillRect(w - 23, 45, 8, 55);

        // Conveyor Belt Line
        int beltY = 75;
        g2.setColor(new Color(30, 36, 48));
        g2.fillRect(25, beltY, w - 50, 16);

        // Moving Conveyor Segments
        g2.setColor(Theme.CYAN_ACCENT);
        for (double x = 25 + conveyorOffset; x < w - 50; x += 40) {
            g2.drawLine((int)x, beltY, (int)x + 10, beltY + 16);
        }

        // Robotic Order Arm & Scanner
        g2.setColor(Theme.ORANGE_FOOD);
        g2.setStroke(new BasicStroke(3.0f));
        g2.drawLine(w / 3, 45, w / 3, beltY - 5);
        g2.fillRect(w / 3 - 10, beltY - 12, 20, 10);
        // Laser scanner glow
        g2.setColor(new Color(0, 240, 255, 120));
        g2.fillPolygon(new int[]{w/3 - 15, w/3 + 15, w/3 + 30, w/3 - 30}, new int[]{beltY, beltY, beltY + 20, beltY + 20}, 4);

        // Human Operator 1 (Left Handler taking orders)
        drawHumanOperator(g2, 120, beltY, "Op. Sarah", Color.CYAN);

        // Packages moving on conveyor
        drawPackageOnConveyor(g2, (int)(200 + conveyorOffset * 3) % (w - 300) + 150, beltY - 12, "MED", Theme.RED_EMERGENCY);
        drawPackageOnConveyor(g2, (int)(450 + conveyorOffset * 3) % (w - 300) + 150, beltY - 12, "FOOD", Theme.ORANGE_FOOD);

        // Human Operator 2 (Right Handler loading to Overhead Rope Pod)
        drawHumanOperator(g2, w - 160, beltY, "Op. Marcus", Theme.GREEN_SUCCESS);

        // Overhead Rope Hook Connection
        g2.setColor(Theme.RED_EMERGENCY);
        g2.setStroke(new BasicStroke(2.0f));
        g2.drawLine(w - 140, 45, w - 140, beltY - 15);
        g2.drawOval(w - 144, beltY - 20, 8, 8);
    }

    private void drawHumanOperator(Graphics2D g2, int x, int y, String name, Color vestColor) {
        // Head
        g2.setColor(new Color(240, 200, 160));
        g2.fillOval(x - 6, y - 28, 12, 12);
        // Safety Helmet
        g2.setColor(Color.YELLOW);
        g2.fillArc(x - 7, y - 31, 14, 10, 0, 180);

        // Body with High-Vis Safety Vest
        g2.setColor(vestColor);
        g2.fillRect(x - 8, y - 16, 16, 16);

        // High-vis reflective stripes
        g2.setColor(Color.WHITE);
        g2.fillRect(x - 8, y - 12, 16, 3);

        // Arms reaching to conveyor
        g2.setColor(new Color(240, 200, 160));
        g2.setStroke(new BasicStroke(2.5f));
        g2.drawLine(x - 8, y - 10, x - 18, y + 2);
        g2.drawLine(x + 8, y - 10, x + 18, y + 2);

        // Name tag
        g2.setFont(Theme.FONT_SMALL);
        g2.setColor(Theme.TEXT_MUTED);
        g2.drawString(name, x - 18, y - 34);
    }

    private void drawPackageOnConveyor(Graphics2D g2, int x, int y, String label, Color color) {
        g2.setColor(color);
        g2.fillRoundRect(x, y, 24, 16, 4, 4);
        g2.setColor(Color.WHITE);
        g2.setFont(Theme.FONT_SMALL);
        g2.drawString(label, x + 2, y + 12);
    }
}
