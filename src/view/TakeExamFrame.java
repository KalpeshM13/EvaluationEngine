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
    private model.Test test;
    private List<Question> questions;
    private List<ButtonGroup> buttonGroups;
    private Timer examTimer;
    private int timeRemainingSeconds;
    private JLabel lblTimer;

    public TakeExamFrame(User student, model.Test test, List<Question> questions) {
        this.student = student;
        this.test = test;
        this.questions = questions;
        this.buttonGroups = new ArrayList<>();
        this.timeRemainingSeconds = test.getDurationMinutes() * 60;

        setTitle("Evaluation Engine - Exam Setup");
        setSize(800, 600);
        setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        setLocationRelativeTo(null);
        getContentPane().setBackground(ThemeManager.CANVAS_GRAY);

        initUI();
        startTimer();
    }

    private void startTimer() {
        examTimer = new Timer(1000, e -> {
            timeRemainingSeconds--;
            updateTimerDisplay();
            if (timeRemainingSeconds <= 0) {
                examTimer.stop();
                handleSubmit(true); // Auto-submit
            }
        });
        examTimer.start();
    }

    private void updateTimerDisplay() {
        int minutes = timeRemainingSeconds / 60;
        int seconds = timeRemainingSeconds % 60;
        lblTimer.setText(String.format("Time Remaining: %02d:%02d", minutes, seconds));
        if (timeRemainingSeconds <= 60) {
            lblTimer.setForeground(Color.RED);
        }
    }

    private void initUI() {
        setLayout(new BorderLayout());

        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setBackground(ThemeManager.PURE_WHITE);
        headerPanel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(0, 0, 1, 0, ThemeManager.NEUTRAL_GRAY),
                new EmptyBorder(15, 30, 15, 30)));

        JLabel lblTitle = new JLabel("Exam in Progress - " + test.getTitle());
        lblTitle.setFont(ThemeManager.FONT_H1);
        lblTitle.setForeground(ThemeManager.INK_BLACK);
        headerPanel.add(lblTitle, BorderLayout.WEST);

        lblTimer = new JLabel();
        lblTimer.setFont(new Font("Segoe UI", Font.BOLD, 18));
        lblTimer.setForeground(ThemeManager.SLATE_GRAY);
        updateTimerDisplay();
        headerPanel.add(lblTimer, BorderLayout.EAST);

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
                    new EmptyBorder(15, 15, 15, 15)));
            qPanel.setMaximumSize(new Dimension(Integer.MAX_VALUE, Integer.MAX_VALUE));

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
        btnSubmit.addActionListener(e -> handleSubmit(false));
        footerPanel.add(btnSubmit);
        add(footerPanel, BorderLayout.SOUTH);
    }

    private JRadioButton createOptionButton(String text, String actionCommand) {
        JRadioButton btn = new JRadioButton(text);
        btn.setFont(ThemeManager.FONT_BODY);
        btn.setBackground(ThemeManager.PURE_WHITE);
        btn.setActionCommand(actionCommand);
        btn.setFocusable(false);
        return btn;
    }

    private void handleSubmit(boolean isAutoSubmit) {
        if (!isAutoSubmit) {
            int response = JOptionPane.showConfirmDialog(this,
                    "Are you sure you want to finalize and submit your exam?",
                    "Confirm Submission",
                    JOptionPane.YES_NO_OPTION);
            if (response != JOptionPane.YES_OPTION) {
                return;
            }
        } else {
            JOptionPane.showMessageDialog(this,
                    "Time is up! Your exam has been automatically submitted.",
                    "Time Up",
                    JOptionPane.WARNING_MESSAGE);
        }
        
        if (examTimer != null) {
            examTimer.stop();
        }

        int score = 0;
        List<String> selectedAnswers = new ArrayList<>();

        for (int i = 0; i < questions.size(); i++) {
            ButtonGroup bg = buttonGroups.get(i);
            ButtonModel selection = bg.getSelection();
            String selectedAns = null;
            if (selection != null) {
                selectedAns = selection.getActionCommand();
                if (selectedAns.equals(questions.get(i).getCorrectOption())) {
                    score++;
                }
            }
            selectedAnswers.add(selectedAns);
        }

        new ResultDAO().saveResult(student.getUserId(), test.getPackageId(), score, questions.size());

        if (!isAutoSubmit) {
            JOptionPane.showMessageDialog(this,
                    "Exam submitted successfully!\nYour Score: " + score + " / " + questions.size(),
                    "Result",
                    JOptionPane.INFORMATION_MESSAGE);
        }

        new ExamAnalysisFrame(student, test, questions, selectedAnswers).setVisible(true);
        dispose();
    }
}
