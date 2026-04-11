package view;

import dao.TestDAO;
import dao.ResultDAO;
import dao.UserDAO;
import model.ExamResult;
import model.Test;
import model.User;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.util.List;

public class AdminDashboard extends JFrame {
    
    private User adminUser;
    private JTabbedPane tabbedPane;

    private TestDAO testDAO;
    private UserDAO userDAO;
    private ResultDAO resultDAO;

    // Table models
    private DefaultTableModel testsModel;
    private JTable testsTable;
    
    private DefaultTableModel usersModel;
    private JTable usersTable;

    private DefaultTableModel resultsModel;
    private JTable resultsTable;

    public AdminDashboard(User adminUser) {
        this.adminUser = adminUser;
        this.testDAO = new TestDAO();
        this.userDAO = new UserDAO();
        this.resultDAO = new ResultDAO();

        setTitle("Evaluation Engine - Admin Dashboard");
        setSize(900, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        getContentPane().setBackground(ThemeManager.CANVAS_GRAY);

        initUI();
        
        loadTests();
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
        
        tabbedPane.addTab("Manage Tests", createTestsPanel());
        tabbedPane.addTab("Manage Users", createUsersPanel());
        tabbedPane.addTab("Exam Results", createResultsPanel());

        add(tabbedPane, BorderLayout.CENTER);
    }

    private JPanel createTestsPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(ThemeManager.CANVAS_GRAY);
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JPanel toolbar = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 10));
        toolbar.setBackground(ThemeManager.CANVAS_GRAY);
        
        JButton btnAdd = new JButton("Add Test");
        ThemeManager.stylePrimaryButton(btnAdd);
        JButton btnEdit = new JButton("Edit Test");
        ThemeManager.styleSecondaryButton(btnEdit);
        JButton btnDelete = new JButton("Delete Test");
        ThemeManager.styleSecondaryButton(btnDelete);
        JButton btnManageQs = new JButton("Manage Questions");
        ThemeManager.stylePrimaryButton(btnManageQs);
        btnManageQs.setBackground(new Color(40, 167, 69));// green for distinction
        btnManageQs.setPreferredSize(new Dimension(180, 40));
        btnManageQs.setFont(ThemeManager.FONT_BODY.deriveFont(Font.BOLD, 14f));
        
        btnAdd.addActionListener(e -> {
            TestFormDialog dialog = new TestFormDialog(this, null);
            dialog.setVisible(true);
            if (dialog.isSaved()) loadTests();
        });

        btnEdit.addActionListener(e -> {
            int selectedRow = testsTable.getSelectedRow();
            if (selectedRow >= 0) {
                int id = (int) testsModel.getValueAt(selectedRow, 0);
                String title = (String) testsModel.getValueAt(selectedRow, 1);
                int duration = (int) testsModel.getValueAt(selectedRow, 2);

                Test pkg = new Test(id, title, duration);
                TestFormDialog dialog = new TestFormDialog(this, pkg);
                dialog.setVisible(true);
                if (dialog.isSaved()) loadTests();
            } else {
                JOptionPane.showMessageDialog(this, "Please select a test to edit.");
            }
        });

        btnDelete.addActionListener(e -> {
            int selectedRow = testsTable.getSelectedRow();
            if (selectedRow >= 0) {
                int id = (int) testsModel.getValueAt(selectedRow, 0);
                int confirm = JOptionPane.showConfirmDialog(this, "Are you sure you want to delete this test and all its questions?", "Confirm Delete", JOptionPane.YES_NO_OPTION);
                if (confirm == JOptionPane.YES_OPTION) {
                    testDAO.deleteTest(id);
                    loadTests();
                }
            } else {
                JOptionPane.showMessageDialog(this, "Please select a test to delete.");
            }
        });

        btnManageQs.addActionListener(e -> {
            int selectedRow = testsTable.getSelectedRow();
            if (selectedRow >= 0) {
                int id = (int) testsModel.getValueAt(selectedRow, 0);
                String title = (String) testsModel.getValueAt(selectedRow, 1);
                int duration = (int) testsModel.getValueAt(selectedRow, 2);

                Test pkg = new Test(id, title, duration);
                TestQuestionsDialog dialog = new TestQuestionsDialog(this, pkg);
                dialog.setVisible(true);
            } else {
                JOptionPane.showMessageDialog(this, "Please select a test to manage its questions.");
            }
        });

        toolbar.add(btnAdd);
        toolbar.add(btnEdit);
        toolbar.add(btnDelete);
        toolbar.add(btnManageQs);
        panel.add(toolbar, BorderLayout.NORTH);

        String[] columnNames = {"Test ID", "Title", "Duration (Mins)"};
        testsModel = new DefaultTableModel(columnNames, 0) {
            @Override
            public boolean isCellEditable(int row, int column) { return false; }
        };
        testsTable = new JTable(testsModel);
        ThemeManager.styleTable(testsTable);
        
        testsTable.getColumnModel().getColumn(0).setPreferredWidth(80);
        testsTable.getColumnModel().getColumn(0).setMaxWidth(120);

        JScrollPane scrollPane = new JScrollPane(testsTable);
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

        String[] columnNames = {"Result ID", "Student ID", "Student Name", "Test ID", "Test Name", "Score", "Total Qs", "Date"};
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

    private void loadTests() {
        testsModel.setRowCount(0);
        List<Test> list = testDAO.getAllTests();
        for (Test p : list) {
            testsModel.addRow(new Object[]{
                p.getPackageId(), p.getTitle(), p.getDurationMinutes()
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
                r.getResultId(), r.getUserId(), r.getStudentName(), r.getPackageId(), r.getPackageName(), r.getScore(), r.getTotalQuestions(), r.getExamDate()
            });
        }
    }

    private void handleLogout(ActionEvent e) {
        this.dispose();
        new LoginFrame().setVisible(true);
    }
}
