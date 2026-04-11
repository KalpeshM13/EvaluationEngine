package view;

import dao.QuestionDAO;
import model.Question;
import model.Test;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class TestQuestionsDialog extends JDialog {
    private Test test;
    private QuestionDAO questionDAO;
    private DefaultTableModel questionsModel;
    private JTable questionsTable;

    public TestQuestionsDialog(JFrame parent, Test test) {
        super(parent, "Manage Questions: " + test.getTitle(), true);
        this.test = test;
        this.questionDAO = new QuestionDAO();

        setSize(800, 500);
        setLocationRelativeTo(parent);
        getContentPane().setBackground(ThemeManager.CANVAS_GRAY);

        initUI();
        loadQuestions();
    }

    private void initUI() {
        setLayout(new BorderLayout());

        JPanel toolbar = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 10));
        toolbar.setBackground(ThemeManager.CANVAS_GRAY);

        JButton btnAdd = new JButton("Add Question");
        ThemeManager.stylePrimaryButton(btnAdd);
        JButton btnEdit = new JButton("Edit Selected");
        ThemeManager.styleSecondaryButton(btnEdit);
        JButton btnDelete = new JButton("Delete Selected");
        ThemeManager.styleSecondaryButton(btnDelete);

        btnAdd.addActionListener(e -> {
            QuestionFormDialog dialog = new QuestionFormDialog((JFrame) getOwner(), null, test.getPackageId());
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

                Question q = new Question(qId, test.getPackageId(), text, a, b, c, d, correct);
                QuestionFormDialog dialog = new QuestionFormDialog((JFrame) getOwner(), q, test.getPackageId());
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
        add(toolbar, BorderLayout.NORTH);

        String[] columnNames = {"Sr. No.", "Question", "Option A", "Option B", "Option C", "Option D", "Correct", "q_id"};
        questionsModel = new DefaultTableModel(columnNames, 0) {
            @Override
            public boolean isCellEditable(int row, int column) { return false; }
        };
        questionsTable = new JTable(questionsModel);
        ThemeManager.styleTable(questionsTable);

        questionsTable.getColumnModel().getColumn(0).setPreferredWidth(50);
        questionsTable.getColumnModel().getColumn(1).setPreferredWidth(300);
        questionsTable.getColumnModel().getColumn(7).setMinWidth(0);
        questionsTable.getColumnModel().getColumn(7).setMaxWidth(0);
        questionsTable.getColumnModel().getColumn(7).setWidth(0);

        JScrollPane scrollPane = new JScrollPane(questionsTable);
        scrollPane.setBorder(BorderFactory.createLineBorder(ThemeManager.NEUTRAL_GRAY, 1));
        add(scrollPane, BorderLayout.CENTER);
    }

    private void loadQuestions() {
        questionsModel.setRowCount(0);
        List<Question> list = questionDAO.getQuestionsForTest(test.getPackageId());
        int srNo = 1;
        for (Question q : list) {
            questionsModel.addRow(new Object[]{
                srNo++, q.getQuestionText(), q.getOptA(), q.getOptB(), q.getOptC(), q.getOptD(), q.getCorrectOption(), q.getqId()
            });
        }
    }
}
