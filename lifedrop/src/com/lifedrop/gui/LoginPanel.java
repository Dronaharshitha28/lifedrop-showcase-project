package com.lifedrop.gui;

import java.awt.*;
import java.awt.geom.Ellipse2D;
import javax.swing.*;

public class LoginPanel extends JPanel {
    private final JTextField userField;
    private final JPasswordField passField;
    private final LoginSuccessListener listener;
    private double animPulse = 0.0;
    private final Timer bgTimer;

    public interface LoginSuccessListener {
        void onLoginSuccess(String username);
    }

    public LoginPanel(LoginSuccessListener listener) {
        this.listener = listener;
        setBackground(Theme.BG_DARK);
        setLayout(new GridBagLayout());

        // Background pulse animation timer
        bgTimer = new Timer(30, e -> {
            animPulse += 0.03;
            repaint();
        });
        bgTimer.start();

        // Login Glassmorphism Card
        JPanel card = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g;
                Theme.enableAntiAliasing(g2);
                g2.setColor(new Color(22, 28, 38, 240));
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 20, 20);
                g2.setColor(Theme.CYAN_ACCENT);
                g2.setStroke(new BasicStroke(1.5f));
                g2.drawRoundRect(0, 0, getWidth() - 1, getHeight() - 1, 20, 20);
            }
        };
        card.setOpaque(false);
        card.setPreferredSize(new Dimension(420, 480));
        card.setLayout(new GridBagLayout());
        card.setBorder(BorderFactory.createEmptyBorder(25, 30, 25, 30));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0; gbc.gridy = 0;
        gbc.insets = new Insets(8, 8, 8, 8);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Logo & Heading
        JLabel logo = new JLabel("💧 LIFEDROP", SwingConstants.CENTER);
        logo.setFont(new Font("Segoe UI", Font.BOLD, 28));
        logo.setForeground(Theme.CYAN_ACCENT);
        card.add(logo, gbc);

        gbc.gridy = 1;
        JLabel sub = new JLabel("AI 3D Autonomous Medical & Food Portal", SwingConstants.CENTER);
        sub.setFont(Theme.FONT_SUBTITLE);
        sub.setForeground(Theme.TEXT_MUTED);
        card.add(sub, gbc);

        gbc.gridy = 2;
        card.add(Box.createRigidArea(new Dimension(0, 15)), gbc);

        // Username Field
        gbc.gridy = 3;
        JLabel userLabel = new JLabel("Username / Hospital ID:");
        userLabel.setFont(Theme.FONT_SUBTITLE);
        userLabel.setForeground(Theme.TEXT_MAIN);
        card.add(userLabel, gbc);

        gbc.gridy = 4;
        userField = new JTextField("admin");
        userField.setFont(Theme.FONT_BODY);
        userField.setPreferredSize(new Dimension(320, 40));
        userField.setBackground(Theme.BG_DARK);
        userField.setForeground(Color.WHITE);
        userField.setCaretColor(Theme.CYAN_ACCENT);
        userField.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(Theme.BORDER, 1),
            BorderFactory.createEmptyBorder(6, 12, 6, 12)
        ));
        card.add(userField, gbc);

        // Password Field
        gbc.gridy = 5;
        JLabel passLabel = new JLabel("Password:");
        passLabel.setFont(Theme.FONT_SUBTITLE);
        passLabel.setForeground(Theme.TEXT_MAIN);
        card.add(passLabel, gbc);

        gbc.gridy = 6;
        passField = new JPasswordField("password123");
        passField.setFont(Theme.FONT_BODY);
        passField.setPreferredSize(new Dimension(320, 40));
        passField.setBackground(Theme.BG_DARK);
        passField.setForeground(Color.WHITE);
        passField.setCaretColor(Theme.CYAN_ACCENT);
        passField.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(Theme.BORDER, 1),
            BorderFactory.createEmptyBorder(6, 12, 6, 12)
        ));
        card.add(passField, gbc);

        gbc.gridy = 7;
        card.add(Box.createRigidArea(new Dimension(0, 10)), gbc);

        // Login Button
        gbc.gridy = 8;
        JButton loginBtn = new JButton("LOGIN TO LIFEDROP PORTAL 🚀");
        loginBtn.setFont(new Font("Segoe UI", Font.BOLD, 14));
        loginBtn.setBackground(Theme.CYAN_ACCENT);
        loginBtn.setForeground(Color.BLACK);
        loginBtn.setPreferredSize(new Dimension(320, 45));
        loginBtn.setFocusPainted(false);
        loginBtn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));

        loginBtn.addActionListener(e -> performLogin());
        passField.addActionListener(e -> performLogin());

        card.add(loginBtn, gbc);

        gbc.gridy = 9;
        JLabel tipLabel = new JLabel("Demo Credentials: admin / password123", SwingConstants.CENTER);
        tipLabel.setFont(Theme.FONT_SMALL);
        tipLabel.setForeground(Theme.TEXT_MUTED);
        card.add(tipLabel, gbc);

        add(card);
    }

    private void performLogin() {
        String u = userField.getText().trim();
        if (u.isEmpty()) u = "Medical Officer";
        if (listener != null) listener.onLoginSuccess(u);
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g;
        Theme.enableAntiAliasing(g2);

        int w = getWidth();
        int h = getHeight();

        // Background Cyberpunk Gradient
        GradientPaint bgGrad = new GradientPaint(0, 0, new Color(8, 12, 20), w, h, new Color(18, 26, 40));
        g2.setPaint(bgGrad);
        g2.fillRect(0, 0, w, h);

        // Animated Orbs in Background
        double scale = 1.0 + Math.sin(animPulse) * 0.1;
        int orb1Size = (int)(300 * scale);
        g2.setColor(new Color(0, 240, 255, 20));
        g2.fill(new Ellipse2D.Double(-50, -50, orb1Size, orb1Size));

        int orb2Size = (int)(350 * scale);
        g2.setColor(new Color(255, 42, 95, 20));
        g2.fill(new Ellipse2D.Double(w - orb2Size + 50, h - orb2Size + 50, orb2Size, orb2Size));
    }
}
