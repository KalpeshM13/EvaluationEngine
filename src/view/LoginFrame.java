package view;

import controller.AuthController;
import model.User;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.ActionEvent;

public class LoginFrame extends JFrame {
    private JTextField txtUsername;
    private JPasswordField txtPassword;
    private JButton btnLogin;
    private JLabel lblMessage;
    
    private AuthController authController;

    public LoginFrame() {
        authController = new AuthController();
        
        setTitle("Evaluation Engine - Login");
        setSize(1024, 768); // PRD fixed resolution
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null); // Center on screen
        getContentPane().setBackground(ThemeManager.CANVAS_GRAY); // Set gray background
        
        initUI();
    }
    
    private void initUI() {
        // Base layout to center the card
        setLayout(new GridBagLayout());
        
        // The Login Card (Pure White)
        JPanel cardPanel = new JPanel(new GridBagLayout());
        cardPanel.setBackground(ThemeManager.PURE_WHITE);
        cardPanel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(ThemeManager.NEUTRAL_GRAY, 1),
            new EmptyBorder(40, 50, 40, 50)
        ));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Title
        JLabel lblTitle = new JLabel("Candidate Login");
        lblTitle.setFont(ThemeManager.FONT_H1);
        lblTitle.setForeground(ThemeManager.INK_BLACK);
        lblTitle.setHorizontalAlignment(SwingConstants.CENTER);
        
        gbc.gridx = 0; gbc.gridy = 0; gbc.gridwidth = 2;
        gbc.anchor = GridBagConstraints.CENTER;
        cardPanel.add(lblTitle, gbc);

        // Username Label & Field
        JLabel lblUsername = new JLabel("Username:");
        lblUsername.setFont(ThemeManager.FONT_BODY);
        lblUsername.setForeground(ThemeManager.SLATE_GRAY);
        gbc.gridx = 0; gbc.gridy = 1; gbc.gridwidth = 2;
        gbc.anchor = GridBagConstraints.WEST;
        cardPanel.add(lblUsername, gbc);

        txtUsername = new JTextField();
        ThemeManager.styleTextField(txtUsername);
        gbc.gridx = 0; gbc.gridy = 2; gbc.gridwidth = 2;
        cardPanel.add(txtUsername, gbc);

        // Password Label & Field
        JLabel lblPassword = new JLabel("Password:");
        lblPassword.setFont(ThemeManager.FONT_BODY);
        lblPassword.setForeground(ThemeManager.SLATE_GRAY);
        gbc.gridx = 0; gbc.gridy = 3; gbc.gridwidth = 2;
        cardPanel.add(lblPassword, gbc);

        txtPassword = new JPasswordField();
        ThemeManager.styleTextField(txtPassword);
        gbc.gridx = 0; gbc.gridy = 4; gbc.gridwidth = 2;
        cardPanel.add(txtPassword, gbc);

        // Login Button
        btnLogin = new JButton("Secure Login");
        ThemeManager.stylePrimaryButton(btnLogin);
        gbc.gridx = 0; gbc.gridy = 5; gbc.gridwidth = 2;
        gbc.insets = new Insets(25, 10, 10, 10); // Extra top margin
        cardPanel.add(btnLogin, gbc);
        
        // Message Label
        lblMessage = new JLabel("");
        lblMessage.setFont(ThemeManager.FONT_BODY);
        lblMessage.setForeground(ThemeManager.CRIMSON_RED);
        lblMessage.setHorizontalAlignment(SwingConstants.CENTER);
        gbc.gridx = 0; gbc.gridy = 6; gbc.gridwidth = 2;
        gbc.insets = new Insets(10, 10, 10, 10);
        cardPanel.add(lblMessage, gbc);
        
        // Add Action Listener for Login
        btnLogin.addActionListener(this::handleLogin);
        // Map Enter key to Login Button
        getRootPane().setDefaultButton(btnLogin);

        // Add the card to the main background
        add(cardPanel);
    }

    private void handleLogin(ActionEvent e) {
        String username = txtUsername.getText();
        String password = new String(txtPassword.getPassword());
        
        if (username.isEmpty() || password.isEmpty()) {
            lblMessage.setForeground(ThemeManager.CRIMSON_RED);
            lblMessage.setText("Please enter username and password.");
            return;
        }

        User authenticatedUser = authController.login(username, password);

        if (authenticatedUser != null) {
            lblMessage.setForeground(new Color(5, 150, 105)); // Emerald Green
            lblMessage.setText("Login Successful! Authenticating...");
            
            // Route based on role
            if ("ADMIN".equalsIgnoreCase(authenticatedUser.getRole())) {
                new AdminDashboard(authenticatedUser).setVisible(true);
                this.dispose();
            } else {
                JOptionPane.showMessageDialog(this, "Welcome Student!\n(Student Dashboard goes here)");
            }
            
        } else {
            lblMessage.setForeground(ThemeManager.CRIMSON_RED);
            lblMessage.setText("Invalid credentials. Try again.");
        }
    }
}
