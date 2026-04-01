package view;

import dao.ResultDAO;
import model.Question;
import model.User;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class TakeExamFrame extends JFrame {
    private User student;
    private List<Question> questions;
    private List<ButtonGroup> buttonGroups;

    public TakeExamFrame(User student, List<Question> questions) {
        this.student = student;
        this.questions = questions;
        this.buttonGroups = new ArrayList<>();

        setTitle("Evaluation Engine - Exam Setup");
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
            new EmptyBorder(15, 30, 15, 30)
        ));

        JLabel lblTitle = new JLabel("Exam in Progress - Good Luck!");
        lblTitle.setFont(ThemeManager.FONT_H1);
        lblTitle.setForeground(ThemeManager.INK_BLACK);
        headerPanel.add(lblTitle, BorderLayout.WEST);
        add(headerPanel, BorderLayout.NORTH);

        JPanel contentPanel = new JPanel();
        contentPanel.setLayout(new BoxLayout(contentPanel, BoxLayout.Y_AXIS));
        contentPanel.setBackground(ThemeManager.CANVAS_GRAY);
        contentPanel.setBorder(new EmptyBorder(20, 30, 20, 30));

        // Generate Qs dynamically
        for (int i = 0; i < questions.size(); i++) {
            Question q = questions.get(i);
            
            JPanel qPanel = new JPanel(new BorderLayout());
            qPanel.setBackground(ThemeManager.PURE_WHITE);
            qPanel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(ThemeManager.NEUTRAL_GRAY, 1),
                new EmptyBorder(15, 15, 15, 15)
            ));
            qPanel.setMaximumSize(new Dimension(Integer.MAX_VALUE, 150));

            JLabel lblQText = new JLabel("Q" + (i + 1) + ". " + q.getQuestionText());
            lblQText.setFont(new Font("Segoe UI", Font.BOLD, 16));
            lblQText.setForeground(ThemeManager.INK_BLACK);
            qPanel.add(lblQText, BorderLayout.NORTH);

            JPanel optionsPanel = new JPanel();
            optionsPanel.setLayout(new BoxLayout(optionsPanel, BoxLayout.Y_AXIS));
            optionsPanel.setBackground(ThemeManager.PURE_WHITE);
            optionsPanel.setBorder(new EmptyBorder(10, 10, 0, 0));

            ButtonGroup bg = new ButtonGroup();
            buttonGroups.add(bg);

            JRadioButton optA = createOptionButton("A. " + q.getOptA(), "A");
            JRadioButton optB = createOptionButton("B. " + q.getOptB(), "B");
            JRadioButton optC = createOptionButton("C. " + q.getOptC(), "C");
            JRadioButton optD = createOptionButton("D. " + q.getOptD(), "D");

            bg.add(optA);
            bg.add(optB);
            bg.add(optC);
            bg.add(optD);

            optionsPanel.add(optA);
            optionsPanel.add(optB);
            optionsPanel.add(optC);
            optionsPanel.add(optD);

            qPanel.add(optionsPanel, BorderLayout.CENTER);
            
            contentPanel.add(qPanel);
            contentPanel.add(Box.createRigidArea(new Dimension(0, 15)));
        }

        JScrollPane scrollPane = new JScrollPane(contentPanel);
        scrollPane.getVerticalScrollBar().setUnitIncrement(16);
        scrollPane.setBorder(null);
        add(scrollPane, BorderLayout.CENTER);

        JPanel footerPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        footerPanel.setBackground(ThemeManager.PURE_WHITE);
        footerPanel.setBorder(BorderFactory.createMatteBorder(1, 0, 0, 0, ThemeManager.NEUTRAL_GRAY));

        JButton btnSubmit = new JButton("Submit Exam");
        ThemeManager.stylePrimaryButton(btnSubmit);
        btnSubmit.addActionListener(e -> handleSubmit());
        footerPanel.add(btnSubmit);
        add(footerPanel, BorderLayout.SOUTH);
    }

    private JRadioButton createOptionButton(String text, String actionCommand) {
        JRadioButton btn = new JRadioButton(text);
        btn.setFont(ThemeManager.FONT_BODY);
        btn.setBackground(ThemeManager.PURE_WHITE);
        btn.setActionCommand(actionCommand);
        return btn;
    }

    private void handleSubmit() {
        int score = 0;
        
        for (int i = 0; i < questions.size(); i++) {
            ButtonGroup bg = buttonGroups.get(i);
            ButtonModel selection = bg.getSelection();
            if (selection != null) {
                String selectedAns = selection.getActionCommand();
                if (selectedAns.equals(questions.get(i).getCorrectOption())) {
                    score++;
                }
            }
        }

        int response = JOptionPane.showConfirmDialog(this, 
            "Are you sure you want to finalize and submit your exam?", 
            "Confirm Submission", 
            JOptionPane.YES_NO_OPTION);

        if (response == JOptionPane.YES_OPTION) {
            new ResultDAO().saveResult(student.getUserId(), score, questions.size());
            
            JOptionPane.showMessageDialog(this, 
                "Exam submitted successfully!\nYour Score: " + score + " / " + questions.size(), 
                "Result", 
                JOptionPane.INFORMATION_MESSAGE);
            
            new StudentDashboard(student).setVisible(true);
            dispose();
        }
    }
}
