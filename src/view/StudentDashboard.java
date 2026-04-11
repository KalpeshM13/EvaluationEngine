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
        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBackground(ThemeManager.CANVAS_GRAY);
        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JLabel lblInstruction = new JLabel("Select a Test to start:");
        lblInstruction.setFont(ThemeManager.FONT_H1);
        lblInstruction.setForeground(ThemeManager.SLATE_GRAY);
        lblInstruction.setBorder(BorderFactory.createEmptyBorder(0, 0, 10, 0));
        mainPanel.add(lblInstruction, BorderLayout.NORTH);
        
        java.util.List<model.Test> packages = new dao.TestDAO().getAllTests();
        String[] columnNames = {"Test ID", "Title", "Duration (Mins)"};
        javax.swing.table.DefaultTableModel model = new javax.swing.table.DefaultTableModel(columnNames, 0) {
            @Override
            public boolean isCellEditable(int row, int column) { return false; }
        };
        
        for (model.Test p : packages) {
            model.addRow(new Object[]{p.getPackageId(), p.getTitle(), p.getDurationMinutes()});
        }

        JTable table = new JTable(model);
        ThemeManager.styleTable(table);
        table.getColumnModel().getColumn(0).setPreferredWidth(80);
        table.getColumnModel().getColumn(0).setMaxWidth(120);

        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBorder(BorderFactory.createLineBorder(ThemeManager.NEUTRAL_GRAY, 1));
        mainPanel.add(scrollPane, BorderLayout.CENTER);

        JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        bottomPanel.setBackground(ThemeManager.CANVAS_GRAY);
        
        JButton btnStart = new JButton("Start Exam");
        ThemeManager.stylePrimaryButton(btnStart);
        btnStart.setPreferredSize(new Dimension(200, 50));
        btnStart.addActionListener(e -> {
            int selectedRow = table.getSelectedRow();
            if (selectedRow >= 0) {
                int testId = (int) model.getValueAt(selectedRow, 0);
                String title = (String) model.getValueAt(selectedRow, 1);
                int duration = (int) model.getValueAt(selectedRow, 2);
                
                model.Test selectedTest = new model.Test(testId, title, duration);

                java.util.List<model.Question> questions = new dao.QuestionDAO().getQuestionsForTest(testId);
                if (questions.isEmpty()) {
                    JOptionPane.showMessageDialog(this, "This test has no questions. Please contact an admin.");
                } else {
                    new TakeExamFrame(student, selectedTest, questions).setVisible(true);
                    dispose();
                }
            } else {
                JOptionPane.showMessageDialog(this, "Please select an exam package to start.");
            }
        });
        
        bottomPanel.add(btnStart);
        mainPanel.add(bottomPanel, BorderLayout.SOUTH);
        
        add(mainPanel, BorderLayout.CENTER);
    }
}
