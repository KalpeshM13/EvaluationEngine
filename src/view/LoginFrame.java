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
    private JButton btnSignUp;
    private JLabel lblMessage;

    private AuthController authController;

    public LoginFrame() {
        authController = new AuthController();

        setTitle("Evaluation Engine - Login");
        setSize(1024, 768);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        getContentPane().setBackground(ThemeManager.CANVAS_GRAY);

        initUI();
    }

    private void initUI() {
        setLayout(new GridBagLayout());

        JPanel cardPanel = new JPanel(new GridBagLayout());
        cardPanel.setBackground(ThemeManager.PURE_WHITE);
        cardPanel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(ThemeManager.NEUTRAL_GRAY, 1),
                new EmptyBorder(40, 50, 40, 50)));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Title
        JLabel lblTitle = new JLabel("Candidate Login");
        lblTitle.setFont(ThemeManager.FONT_H1);
        lblTitle.setForeground(ThemeManager.INK_BLACK);
        lblTitle.setHorizontalAlignment(SwingConstants.CENTER);

        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        gbc.anchor = GridBagConstraints.CENTER;
        cardPanel.add(lblTitle, gbc);

        // Username Label & Field
        JLabel lblUsername = new JLabel("Username:");
        lblUsername.setFont(ThemeManager.FONT_BODY);
        lblUsername.setForeground(ThemeManager.SLATE_GRAY);
        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.gridwidth = 2;
        gbc.anchor = GridBagConstraints.WEST;
        cardPanel.add(lblUsername, gbc);

        txtUsername = new JTextField();
        ThemeManager.styleTextField(txtUsername);
        gbc.gridx = 0;
        gbc.gridy = 2;
        gbc.gridwidth = 2;
        cardPanel.add(txtUsername, gbc);

        // Password Label & Field
        JLabel lblPassword = new JLabel("Password:");
        lblPassword.setFont(ThemeManager.FONT_BODY);
        lblPassword.setForeground(ThemeManager.SLATE_GRAY);
        gbc.gridx = 0;
        gbc.gridy = 3;
        gbc.gridwidth = 2;
        cardPanel.add(lblPassword, gbc);

        txtPassword = new JPasswordField();
        ThemeManager.styleTextField(txtPassword);
        
        JPanel passwordPanel = new JPanel(new BorderLayout(5, 0));
        passwordPanel.setBackground(ThemeManager.PURE_WHITE);
        passwordPanel.add(txtPassword, BorderLayout.CENTER);
        
        char defaultEchoChar = txtPassword.getEchoChar();
        JButton btnShowPassword = new JButton("Show");
        ThemeManager.styleSecondaryButton(btnShowPassword);
        btnShowPassword.setPreferredSize(new Dimension(80, 0));
        btnShowPassword.addActionListener(e -> {
            if ("Show".equals(btnShowPassword.getText())) {
                txtPassword.setEchoChar((char) 0);
                btnShowPassword.setText("Hide");
            } else {
                txtPassword.setEchoChar(defaultEchoChar);
                btnShowPassword.setText("Show");
            }
        });
        passwordPanel.add(btnShowPassword, BorderLayout.EAST);

        gbc.gridx = 0;
        gbc.gridy = 4;
        gbc.gridwidth = 2;
        cardPanel.add(passwordPanel, gbc);

        // Buttons Panel
        JPanel btnPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 0));
        btnPanel.setBackground(ThemeManager.PURE_WHITE);

        btnLogin = new JButton("Secure Login");
        ThemeManager.stylePrimaryButton(btnLogin);
        btnPanel.add(btnLogin);

        btnSignUp = new JButton("Sign Up");
        ThemeManager.styleSecondaryButton(btnSignUp);
        btnPanel.add(btnSignUp);

        gbc.gridx = 0;
        gbc.gridy = 5;
        gbc.gridwidth = 2;
        gbc.insets = new Insets(25, 10, 10, 10);
        cardPanel.add(btnPanel, gbc);

        // Message Label
        lblMessage = new JLabel("");
        lblMessage.setFont(ThemeManager.FONT_BODY);
        lblMessage.setForeground(ThemeManager.CRIMSON_RED);
        lblMessage.setHorizontalAlignment(SwingConstants.CENTER);
        gbc.gridx = 0;
        gbc.gridy = 6;
        gbc.gridwidth = 2;
        gbc.insets = new Insets(10, 10, 10, 10);
        cardPanel.add(lblMessage, gbc);

        btnLogin.addActionListener(this::handleLogin);
        btnSignUp.addActionListener(this::handleSignUp);
        getRootPane().setDefaultButton(btnLogin);

        add(cardPanel);
    }

    private void handleSignUp(ActionEvent e) {
        String username = txtUsername.getText();
        String password = new String(txtPassword.getPassword());

        if (username.isEmpty() || password.isEmpty()) {
            lblMessage.setForeground(ThemeManager.CRIMSON_RED);
            lblMessage.setText("Please enter username and password to sign up.");
            return;
        }

        String result = authController.registerUser(username, password);
        if ("Success".equals(result)) {
            lblMessage.setForeground(new Color(5, 150, 105));
            lblMessage.setText("Sign up successful! You can now log in.");
            txtPassword.setText("");
        } else {
            lblMessage.setForeground(ThemeManager.CRIMSON_RED);
            lblMessage.setText(result);
        }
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
            lblMessage.setForeground(new Color(5, 150, 105));
            lblMessage.setText("Login Successful! Authenticating...");

            if ("ADMIN".equalsIgnoreCase(authenticatedUser.getRole())) {
                new AdminDashboard(authenticatedUser).setVisible(true);
                this.dispose();
            } else {
                new StudentDashboard(authenticatedUser).setVisible(true);
                this.dispose();
            }

        } else {
            lblMessage.setForeground(ThemeManager.CRIMSON_RED);
            lblMessage.setText("Invalid credentials. Try again.");
        }
    }
}
