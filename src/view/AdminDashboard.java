package view;

import dao.QuestionDAO;
import dao.ResultDAO;
import dao.UserDAO;
import model.ExamResult;
import model.Question;
import model.User;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.util.List;

public class AdminDashboard extends JFrame {
    
    private User adminUser;
    private JTabbedPane tabbedPane;

    private QuestionDAO questionDAO;
    private UserDAO userDAO;
    private ResultDAO resultDAO;

    // Table models
    private DefaultTableModel questionsModel;
    private JTable questionsTable;
    
    private DefaultTableModel usersModel;
    private JTable usersTable;

    private DefaultTableModel resultsModel;
    private JTable resultsTable;

    public AdminDashboard(User adminUser) {
        this.adminUser = adminUser;
        this.questionDAO = new QuestionDAO();
        this.userDAO = new UserDAO();
        this.resultDAO = new ResultDAO();

        setTitle("Evaluation Engine - Admin Dashboard");
        setSize(900, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        getContentPane().setBackground(ThemeManager.CANVAS_GRAY);

        initUI();
        
        loadQuestions();
        loadUsers();
        loadResults();
    }

    private void initUI() {
        setLayout(new BorderLayout());

        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setBackground(ThemeManager.CANVAS_GRAY);
        headerPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        JLabel lblWelcome = new JLabel("Welcome, " + adminUser.getUsername() + " (Admin)");
        lblWelcome.setFont(ThemeManager.FONT_H1);
        lblWelcome.setForeground(ThemeManager.INK_BLACK);
        headerPanel.add(lblWelcome, BorderLayout.WEST);

        JButton btnLogout = new JButton("Logout");
        ThemeManager.styleSecondaryButton(btnLogout);
        btnLogout.addActionListener(this::handleLogout);
        headerPanel.add(btnLogout, BorderLayout.EAST);

        add(headerPanel, BorderLayout.NORTH);

        tabbedPane = new JTabbedPane();
        tabbedPane.setFont(ThemeManager.FONT_BODY);
        tabbedPane.setBackground(ThemeManager.PURE_WHITE);
        tabbedPane.setFocusable(false);
        
        tabbedPane.addTab("Manage Questions", createQuestionsPanel());
        tabbedPane.addTab("Manage Users", createUsersPanel());
        tabbedPane.addTab("Exam Results", createResultsPanel());

        add(tabbedPane, BorderLayout.CENTER);
    }

    private JPanel createQuestionsPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(ThemeManager.CANVAS_GRAY);
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JPanel toolbar = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 10));
        toolbar.setBackground(ThemeManager.CANVAS_GRAY);
        
        JButton btnAdd = new JButton("Add Question");
        ThemeManager.stylePrimaryButton(btnAdd);
        JButton btnEdit = new JButton("Edit Selected");
        ThemeManager.styleSecondaryButton(btnEdit);
        JButton btnDelete = new JButton("Delete Selected");
        ThemeManager.styleSecondaryButton(btnDelete);
        
        btnAdd.addActionListener(e -> {
            QuestionFormDialog dialog = new QuestionFormDialog(this, null);
            dialog.setVisible(true);
            if (dialog.isSaved()) loadQuestions();
        });

        btnEdit.addActionListener(e -> {
            int selectedRow = questionsTable.getSelectedRow();
            if (selectedRow >= 0) {
                int qId = (int) questionsModel.getValueAt(selectedRow, 7);
                String text = (String) questionsModel.getValueAt(selectedRow, 1);
                String a = (String) questionsModel.getValueAt(selectedRow, 2);
                String b = (String) questionsModel.getValueAt(selectedRow, 3);
                String c = (String) questionsModel.getValueAt(selectedRow, 4);
                String d = (String) questionsModel.getValueAt(selectedRow, 5);
                String correct = (String) questionsModel.getValueAt(selectedRow, 6);

                Question q = new Question(qId, text, a, b, c, d, correct);
                QuestionFormDialog dialog = new QuestionFormDialog(this, q);
                dialog.setVisible(true);
                if (dialog.isSaved()) loadQuestions();
            } else {
                JOptionPane.showMessageDialog(this, "Please select a question to edit.");
            }
        });

        btnDelete.addActionListener(e -> {
            int selectedRow = questionsTable.getSelectedRow();
            if (selectedRow >= 0) {
                int qId = (int) questionsModel.getValueAt(selectedRow, 7);
                int confirm = JOptionPane.showConfirmDialog(this, "Are you sure you want to delete this question?", "Confirm Delete", JOptionPane.YES_NO_OPTION);
                if (confirm == JOptionPane.YES_OPTION) {
                    questionDAO.deleteQuestion(qId);
                    loadQuestions();
                }
            } else {
                JOptionPane.showMessageDialog(this, "Please select a question to delete.");
            }
        });

        toolbar.add(btnAdd);
        toolbar.add(btnEdit);
        toolbar.add(btnDelete);
        panel.add(toolbar, BorderLayout.NORTH);

        String[] columnNames = {"Sr. No.", "Question", "Option A", "Option B", "Option C", "Option D", "Correct", "q_id"};
        questionsModel = new DefaultTableModel(columnNames, 0) {
            @Override
            public boolean isCellEditable(int row, int column) { return false; }
        };
        questionsTable = new JTable(questionsModel);
        ThemeManager.styleTable(questionsTable);
        
        questionsTable.getColumnModel().getColumn(0).setPreferredWidth(50);
        questionsTable.getColumnModel().getColumn(1).setPreferredWidth(300);
        // Hide the real q_id column
        questionsTable.getColumnModel().getColumn(7).setMinWidth(0);
        questionsTable.getColumnModel().getColumn(7).setMaxWidth(0);
        questionsTable.getColumnModel().getColumn(7).setWidth(0);

        JScrollPane scrollPane = new JScrollPane(questionsTable);
        scrollPane.setBorder(BorderFactory.createLineBorder(ThemeManager.NEUTRAL_GRAY, 1));
        panel.add(scrollPane, BorderLayout.CENTER);
        
        return panel;
    }

    private JPanel createUsersPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(ThemeManager.CANVAS_GRAY);
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        JPanel toolbar = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 10));
        toolbar.setBackground(ThemeManager.CANVAS_GRAY);
        
        JButton btnDelete = new JButton("Delete Student");
        ThemeManager.styleSecondaryButton(btnDelete);
        btnDelete.addActionListener(e -> {
            int selectedRow = usersTable.getSelectedRow();
            if (selectedRow >= 0) {
                int userId = Integer.parseInt(usersModel.getValueAt(selectedRow, 0).toString());
                String role = (String) usersModel.getValueAt(selectedRow, 2);
                if ("ADMIN".equalsIgnoreCase(role)) {
                    JOptionPane.showMessageDialog(this, "You cannot delete an Admin user here.", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                int confirm = JOptionPane.showConfirmDialog(this, "Are you sure you want to delete this student?", "Confirm Delete", JOptionPane.YES_NO_OPTION);
                if (confirm == JOptionPane.YES_OPTION) {
                    userDAO.deleteUser(userId);
                    loadUsers();
                }
            } else {
                JOptionPane.showMessageDialog(this, "Please select a student to delete.");
            }
        });
        toolbar.add(btnDelete);
        panel.add(toolbar, BorderLayout.NORTH);

        String[] columnNames = {"User ID", "Username", "Role"};
        usersModel = new DefaultTableModel(columnNames, 0) {
            @Override
            public boolean isCellEditable(int row, int column) { return false; }
        };
        usersTable = new JTable(usersModel);
        ThemeManager.styleTable(usersTable);

        usersTable.getColumnModel().getColumn(0).setPreferredWidth(80);
        usersTable.getColumnModel().getColumn(0).setMaxWidth(120);
        usersTable.getColumnModel().getColumn(2).setPreferredWidth(100);
        usersTable.getColumnModel().getColumn(2).setMaxWidth(150);

        JScrollPane scrollPane = new JScrollPane(usersTable);
        scrollPane.setBorder(BorderFactory.createLineBorder(ThemeManager.NEUTRAL_GRAY, 1));
        panel.add(scrollPane, BorderLayout.CENTER);
        
        return panel;
    }

    private JPanel createResultsPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(ThemeManager.CANVAS_GRAY);
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JPanel toolbar = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 10));
        toolbar.setBackground(ThemeManager.CANVAS_GRAY);
        
        JButton btnRefresh = new JButton("Refresh");
        ThemeManager.stylePrimaryButton(btnRefresh);
        btnRefresh.addActionListener(e -> loadResults());
        toolbar.add(btnRefresh);
        panel.add(toolbar, BorderLayout.NORTH);

        String[] columnNames = {"Result ID", "Student ID", "Student Name", "Score", "Total Questions", "Date"};
        resultsModel = new DefaultTableModel(columnNames, 0) {
            @Override
            public boolean isCellEditable(int row, int column) { return false; }
        };
        resultsTable = new JTable(resultsModel);
        ThemeManager.styleTable(resultsTable);

        JScrollPane scrollPane = new JScrollPane(resultsTable);
        scrollPane.setBorder(BorderFactory.createLineBorder(ThemeManager.NEUTRAL_GRAY, 1));
        panel.add(scrollPane, BorderLayout.CENTER);
        
        return panel;
    }

    private void loadQuestions() {
        questionsModel.setRowCount(0);
        List<Question> list = questionDAO.getAllQuestions();
        int srNo = 1;
        for (Question q : list) {
            questionsModel.addRow(new Object[]{
                srNo++, q.getQuestionText(), q.getOptA(), q.getOptB(), q.getOptC(), q.getOptD(), q.getCorrectOption(), q.getqId()
            });
        }
    }

    private void loadUsers() {
        usersModel.setRowCount(0);
        List<User> list = userDAO.getAllUsers();
        for (User u : list) {
            usersModel.addRow(new Object[]{
                String.valueOf(u.getUserId()), u.getUsername(), u.getRole()
            });
        }
    }

    private void loadResults() {
        resultsModel.setRowCount(0);
        List<ExamResult> list = resultDAO.getAllResults();
        for (ExamResult r : list) {
            resultsModel.addRow(new Object[]{
                r.getResultId(), r.getUserId(), r.getStudentName(), r.getScore(), r.getTotalQuestions(), r.getExamDate()
            });
        }
    }

    private void handleLogout(ActionEvent e) {
        this.dispose();
        new LoginFrame().setVisible(true);
    }
}
