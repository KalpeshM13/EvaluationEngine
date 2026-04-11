package view;

import model.Question;
import model.User;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.util.List;

public class ExamAnalysisFrame extends JFrame {
    private User student;
    private model.Test test;
    private List<Question> questions;
    private List<String> selectedAnswers;

    public ExamAnalysisFrame(User student, model.Test test, List<Question> questions, List<String> selectedAnswers) {
        this.student = student;
        this.test = test;
        this.questions = questions;
        this.selectedAnswers = selectedAnswers;

        setTitle("Evaluation Engine - Exam Analysis");
        setSize(800, 600);
        setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        setLocationRelativeTo(null);
        getContentPane().setBackground(ThemeManager.CANVAS_GRAY);

        initUI();
    }

    private void initUI() {
        setLayout(new BorderLayout());

        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setBackground(ThemeManager.PURE_WHITE);
        headerPanel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(0, 0, 1, 0, ThemeManager.NEUTRAL_GRAY),
                new EmptyBorder(15, 30, 15, 30)));

        String titleStr = (test != null) ? "Exam Analysis - " + test.getTitle() : "Exam Analysis";
        JLabel lblTitle = new JLabel(titleStr);
        lblTitle.setFont(ThemeManager.FONT_H1);
        lblTitle.setForeground(ThemeManager.INK_BLACK);
        headerPanel.add(lblTitle, BorderLayout.WEST);
        add(headerPanel, BorderLayout.NORTH);

        JPanel contentPanel = new JPanel();
        contentPanel.setLayout(new BoxLayout(contentPanel, BoxLayout.Y_AXIS));
        contentPanel.setBackground(ThemeManager.CANVAS_GRAY);
        contentPanel.setBorder(new EmptyBorder(20, 30, 20, 30));

        int score = 0;

        for (int i = 0; i < questions.size(); i++) {
            Question q = questions.get(i);
            String selectedAns = selectedAnswers.get(i);
            boolean isCorrect = selectedAns != null && selectedAns.equals(q.getCorrectOption());
            if (isCorrect) score++;

            JPanel qPanel = new JPanel(new BorderLayout(0, 10));
            qPanel.setBackground(ThemeManager.PURE_WHITE);
            qPanel.setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createLineBorder(isCorrect ? new Color(40, 167, 69) : new Color(220, 53, 69), 2),
                    new EmptyBorder(15, 15, 15, 15)));
            qPanel.setMaximumSize(new Dimension(Integer.MAX_VALUE, Integer.MAX_VALUE));

            JLabel lblQText = new JLabel("Q" + (i + 1) + ". " + q.getQuestionText());
            lblQText.setFont(new Font("Segoe UI", Font.BOLD, 16));
            lblQText.setForeground(ThemeManager.INK_BLACK);
            qPanel.add(lblQText, BorderLayout.NORTH);

            JPanel detailsPanel = new JPanel();
            detailsPanel.setLayout(new BoxLayout(detailsPanel, BoxLayout.Y_AXIS));
            detailsPanel.setBackground(ThemeManager.PURE_WHITE);

            JLabel lblSelected = new JLabel("Your Answer: " + getOptionText(q, selectedAns));
            lblSelected.setFont(ThemeManager.FONT_BODY);
            lblSelected.setForeground(isCorrect ? new Color(40, 167, 69) : new Color(220, 53, 69));

            detailsPanel.add(lblSelected);

            if (!isCorrect) {
                detailsPanel.add(Box.createRigidArea(new Dimension(0, 5)));
                JLabel lblCorrect = new JLabel("Right Answer: " + getOptionText(q, q.getCorrectOption()));
                lblCorrect.setFont(ThemeManager.FONT_BODY);
                lblCorrect.setForeground(new Color(40, 167, 69));
                detailsPanel.add(lblCorrect);
            }

            qPanel.add(detailsPanel, BorderLayout.CENTER);

            contentPanel.add(qPanel);
            contentPanel.add(Box.createRigidArea(new Dimension(0, 15)));
        }

        JLabel lblScore = new JLabel("Total Score: " + score + " / " + questions.size());
        lblScore.setFont(ThemeManager.FONT_H1);
        lblScore.setForeground(ThemeManager.INK_BLACK);
        headerPanel.add(lblScore, BorderLayout.EAST);

        JScrollPane scrollPane = new JScrollPane(contentPanel);
        scrollPane.getVerticalScrollBar().setUnitIncrement(16);
        scrollPane.setBorder(null);
        add(scrollPane, BorderLayout.CENTER);

        JPanel footerPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        footerPanel.setBackground(ThemeManager.PURE_WHITE);
        footerPanel.setBorder(BorderFactory.createMatteBorder(1, 0, 0, 0, ThemeManager.NEUTRAL_GRAY));

        JButton btnReturn = new JButton("Dashboard");
        ThemeManager.stylePrimaryButton(btnReturn);
        btnReturn.addActionListener(e -> {
            new StudentDashboard(student).setVisible(true);
            dispose();
        });
        footerPanel.add(btnReturn);
        add(footerPanel, BorderLayout.SOUTH);
    }

    private String getOptionText(Question q, String optionCommand) {
        if (optionCommand == null) return "Not Answered";
        switch (optionCommand) {
            case "A": return "A. " + q.getOptA();
            case "B": return "B. " + q.getOptB();
            case "C": return "C. " + q.getOptC();
            case "D": return "D. " + q.getOptD();
            default: return "Unknown";
        }
    }
}
