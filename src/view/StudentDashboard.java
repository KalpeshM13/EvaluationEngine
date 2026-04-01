package view;

import model.User;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class StudentDashboard extends JFrame {
    private User student;

    public StudentDashboard(User student) {
        this.student = student;
        setTitle("Evaluation Engine - Student Dashboard");
        setSize(1024, 768);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        getContentPane().setBackground(ThemeManager.CANVAS_GRAY);

        initUI();
    }

    private void initUI() {
        setLayout(new BorderLayout());

        // Header
        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setBackground(ThemeManager.PURE_WHITE);
        headerPanel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createMatteBorder(0, 0, 1, 0, ThemeManager.NEUTRAL_GRAY),
            new EmptyBorder(15, 30, 15, 30)
        ));

        JLabel lblTitle = new JLabel("Student Dashboard");
        lblTitle.setFont(ThemeManager.FONT_H1);
        lblTitle.setForeground(ThemeManager.INK_BLACK);
        headerPanel.add(lblTitle, BorderLayout.WEST);

        JPanel rightHeader = new JPanel(new FlowLayout(FlowLayout.RIGHT, 20, 0));
        rightHeader.setBackground(ThemeManager.PURE_WHITE);
        
        JLabel lblUser = new JLabel("Welcome, " + student.getUsername() + "!");
        lblUser.setFont(ThemeManager.FONT_BODY);
        lblUser.setForeground(ThemeManager.SLATE_GRAY);
        rightHeader.add(lblUser);

        JButton btnLogout = new JButton("Logout");
        ThemeManager.styleSecondaryButton(btnLogout);
        btnLogout.addActionListener(e -> {
            new LoginFrame().setVisible(true);
            dispose();
        });
        rightHeader.add(btnLogout);
        headerPanel.add(rightHeader, BorderLayout.EAST);

        add(headerPanel, BorderLayout.NORTH);

        // Main Content
        JPanel mainPanel = new JPanel(new GridBagLayout());
        mainPanel.setBackground(ThemeManager.CANVAS_GRAY);

        JLabel lblComingSoon = new JLabel("To take your exam, press the button below.");
        lblComingSoon.setFont(ThemeManager.FONT_H1);
        lblComingSoon.setForeground(ThemeManager.SLATE_GRAY);
        
        JButton btnStart = new JButton("Start Exam");
        ThemeManager.stylePrimaryButton(btnStart);
        btnStart.setPreferredSize(new Dimension(200, 50));
        btnStart.addActionListener(e -> {
            java.util.List<model.Question> questions = new dao.QuestionDAO().getAllQuestions();
            if (questions.isEmpty()) {
                JOptionPane.showMessageDialog(this, "No exam available at this moment. Please check back later.");
            } else {
                new TakeExamFrame(student, questions).setVisible(true);
                dispose();
            }
        });
        
        mainPanel.add(lblComingSoon);
        
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridy = 1;
        gbc.insets = new Insets(20, 0, 0, 0);
        mainPanel.add(btnStart, gbc);
        
        add(mainPanel, BorderLayout.CENTER);
    }
}
