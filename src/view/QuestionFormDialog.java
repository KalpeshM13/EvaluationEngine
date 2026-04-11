package view;

import dao.QuestionDAO;
import model.Question;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.ActionEvent;

public class QuestionFormDialog extends JDialog {
    private JTextField txtQuestionText;
    private JTextField txtOptA;
    private JTextField txtOptB;
    private JTextField txtOptC;
    private JTextField txtOptD;
    private JComboBox<String> cbCorrectOption;
    
    private Question questionToEdit;
    private QuestionDAO questionDAO;
    private int currentTestId;
    private boolean saved = false;

    public QuestionFormDialog(JFrame parent, Question questionToEdit, int currentTestId) {
        super(parent, questionToEdit == null ? "Add Question" : "Edit Question", true);
        this.questionToEdit = questionToEdit;
        this.currentTestId = currentTestId;
        this.questionDAO = new QuestionDAO();

        setSize(700, 550);
        setLocationRelativeTo(parent);
        getContentPane().setBackground(ThemeManager.CANVAS_GRAY);
        
        initUI();
        if (questionToEdit != null) {
            populateFields();
        }
    }

    private void initUI() {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBackground(ThemeManager.PURE_WHITE);
        panel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(ThemeManager.NEUTRAL_GRAY, 1),
            new EmptyBorder(20, 20, 20, 20)
        ));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        int row = 0;

        panel.add(createLabel("Question Text:"), getGbc(gbc, 0, row));
        txtQuestionText = new JTextField();
        ThemeManager.styleTextField(txtQuestionText);
        panel.add(txtQuestionText, getGbc(gbc, 1, row++));

        panel.add(createLabel("Option A:"), getGbc(gbc, 0, row));
        txtOptA = new JTextField();
        ThemeManager.styleTextField(txtOptA);
        panel.add(txtOptA, getGbc(gbc, 1, row++));

        panel.add(createLabel("Option B:"), getGbc(gbc, 0, row));
        txtOptB = new JTextField();
        ThemeManager.styleTextField(txtOptB);
        panel.add(txtOptB, getGbc(gbc, 1, row++));

        panel.add(createLabel("Option C:"), getGbc(gbc, 0, row));
        txtOptC = new JTextField();
        ThemeManager.styleTextField(txtOptC);
        panel.add(txtOptC, getGbc(gbc, 1, row++));

        panel.add(createLabel("Option D:"), getGbc(gbc, 0, row));
        txtOptD = new JTextField();
        ThemeManager.styleTextField(txtOptD);
        panel.add(txtOptD, getGbc(gbc, 1, row++));

        panel.add(createLabel("Correct Option:"), getGbc(gbc, 0, row));
        String[] options = {"A", "B", "C", "D"};
        cbCorrectOption = new JComboBox<>(options);
        cbCorrectOption.setFont(ThemeManager.FONT_BODY);
        cbCorrectOption.setBackground(ThemeManager.PURE_WHITE);
        panel.add(cbCorrectOption, getGbc(gbc, 1, row++));

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 0));
        buttonPanel.setBackground(ThemeManager.PURE_WHITE);
        
        JButton btnSave = new JButton("Save");
        ThemeManager.stylePrimaryButton(btnSave);
        btnSave.setPreferredSize(new Dimension(100, 35));
        btnSave.addActionListener(this::handleSave);
        
        JButton btnCancel = new JButton("Cancel");
        ThemeManager.styleSecondaryButton(btnCancel);
        btnCancel.setPreferredSize(new Dimension(100, 35));
        btnCancel.addActionListener(e -> dispose());

        buttonPanel.add(btnCancel);
        buttonPanel.add(btnSave);

        gbc.gridx = 0; gbc.gridy = row; gbc.gridwidth = 2; 
        gbc.anchor = GridBagConstraints.EAST;
        gbc.insets = new Insets(20, 10, 10, 10);
        panel.add(buttonPanel, gbc);

        JPanel wrapper = new JPanel(new GridBagLayout());
        wrapper.setBackground(ThemeManager.CANVAS_GRAY);
        wrapper.add(panel);
        add(wrapper);
    }

    private JLabel createLabel(String text) {
        JLabel label = new JLabel(text);
        label.setFont(ThemeManager.FONT_BODY);
        label.setForeground(ThemeManager.SLATE_GRAY);
        return label;
    }

    private GridBagConstraints getGbc(GridBagConstraints gbc, int x, int y) {
        gbc.gridx = x;
        gbc.gridy = y;
        gbc.gridwidth = 1;
        return gbc;
    }

    private void populateFields() {
        txtQuestionText.setText(questionToEdit.getQuestionText());
        txtOptA.setText(questionToEdit.getOptA());
        txtOptB.setText(questionToEdit.getOptB());
        txtOptC.setText(questionToEdit.getOptC());
        txtOptD.setText(questionToEdit.getOptD());
        cbCorrectOption.setSelectedItem(questionToEdit.getCorrectOption());
    }

    private void handleSave(ActionEvent e) {
        String qt = txtQuestionText.getText().trim();
        if (qt.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Question text cannot be empty.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        String a = txtOptA.getText().trim();
        String b = txtOptB.getText().trim();
        String c = txtOptC.getText().trim();
        String d = txtOptD.getText().trim();
        String correct = (String) cbCorrectOption.getSelectedItem();

        if (questionToEdit == null) {
            Question newQ = new Question(0, currentTestId, qt, a, b, c, d, correct);
            questionDAO.addQuestion(newQ);
        } else {
            questionToEdit.setQuestionText(qt);
            questionToEdit.setOptA(a);
            questionToEdit.setOptB(b);
            questionToEdit.setOptC(c);
            questionToEdit.setOptD(d);
            questionToEdit.setCorrectOption(correct);
            questionDAO.updateQuestion(questionToEdit);
        }

        saved = true;
        dispose();
    }

    public boolean isSaved() {
        return saved;
    }
}
