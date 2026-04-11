package view;

import javax.swing.*;
import javax.swing.border.Border;
import java.awt.*;

public class ThemeManager {
    
    // Core Colors
    public static final Color CANVAS_GRAY = new Color(249, 250, 251);
    public static final Color PURE_WHITE = new Color(255, 255, 255);
    public static final Color CORPORATE_BLUE = new Color(26, 86, 219);
    public static final Color NEUTRAL_GRAY = new Color(229, 231, 235);
    public static final Color INK_BLACK = new Color(17, 24, 39);
    public static final Color SLATE_GRAY = new Color(107, 114, 128);
    public static final Color CRIMSON_RED = new Color(220, 38, 38);
    
    // Primary Font Family
    public static final Font FONT_H1 = new Font("Segoe UI", Font.BOLD, 24);
    public static final Font FONT_BODY = new Font("Segoe UI", Font.PLAIN, 14);

    public static void applyLightMode() {
        UIManager.put("Panel.background", CANVAS_GRAY);
        UIManager.put("OptionPane.background", CANVAS_GRAY);
        UIManager.put("Button.background", CORPORATE_BLUE);
        UIManager.put("Button.foreground", PURE_WHITE);
        UIManager.put("Button.font", new Font("Segoe UI", Font.BOLD, 14));
        UIManager.put("Label.font", FONT_BODY);
        UIManager.put("Label.foreground", INK_BLACK);
        UIManager.put("TextField.background", PURE_WHITE);
        UIManager.put("TextField.foreground", INK_BLACK);
        UIManager.put("TextField.font", FONT_BODY);
        UIManager.put("PasswordField.background", PURE_WHITE);
        UIManager.put("PasswordField.foreground", INK_BLACK);
        UIManager.put("PasswordField.font", FONT_BODY);
    }

    public static void stylePrimaryButton(JButton button) {
        button.setBackground(CORPORATE_BLUE);
        button.setForeground(PURE_WHITE);
        button.setFont(new Font("Segoe UI", Font.BOLD, 14));
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setFocusable(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        button.setPreferredSize(new Dimension(150, 40));
    }

    public static void styleTextField(JTextField textField) {
        Border line = BorderFactory.createLineBorder(new Color(209, 213, 219), 1);
        Border empty = BorderFactory.createEmptyBorder(5, 10, 5, 10);
        textField.setBorder(BorderFactory.createCompoundBorder(line, empty));
        textField.setPreferredSize(new Dimension(250, 35));
    }

    public static void styleSecondaryButton(JButton button) {
        button.setBackground(NEUTRAL_GRAY);
        button.setForeground(INK_BLACK);
        button.setFont(new Font("Segoe UI", Font.BOLD, 14));
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setFocusable(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        button.setPreferredSize(new Dimension(150, 40));
    }

    public static void styleTable(JTable table) {
        table.setBackground(PURE_WHITE);
        table.setForeground(INK_BLACK);
        table.setGridColor(NEUTRAL_GRAY);
        table.setFont(FONT_BODY);
        table.setSelectionBackground(new Color(219, 234, 254)); // #DBEAFE
        table.setSelectionForeground(INK_BLACK);
        table.setRowHeight(30);
        table.setShowVerticalLines(false);
        table.setIntercellSpacing(new Dimension(0, 1));
        
        table.getTableHeader().setBackground(new Color(243, 244, 246)); // #F3F4F6
        table.getTableHeader().setForeground(new Color(55, 65, 81)); // #374151
        table.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 12));
    }
}

