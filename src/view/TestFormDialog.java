package view;

import dao.TestDAO;
import model.Test;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.ActionEvent;

public class TestFormDialog extends JDialog {
    private JTextField txtTitle;
    private JTextField txtDurationMinutes;
    
    private Test testToEdit;
    private TestDAO testDAO;
    private boolean saved = false;

    public TestFormDialog(JFrame parent, Test testToEdit) {
        super(parent, testToEdit == null ? "Add Test Package" : "Edit Test Package", true);
        this.testToEdit = testToEdit;
        this.testDAO = new TestDAO();

        setSize(500, 400);
        setLocationRelativeTo(parent);
        getContentPane().setBackground(ThemeManager.CANVAS_GRAY);
        
        initUI();
        if (testToEdit != null) {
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

        panel.add(createLabel("Test Title:"), getGbc(gbc, 0, row));
        txtTitle = new JTextField();
        ThemeManager.styleTextField(txtTitle);
        panel.add(txtTitle, getGbc(gbc, 1, row++));

        panel.add(createLabel("Duration (Mins):"), getGbc(gbc, 0, row));
        txtDurationMinutes = new JTextField();
        ThemeManager.styleTextField(txtDurationMinutes);
        panel.add(txtDurationMinutes, getGbc(gbc, 1, row++));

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
        txtTitle.setText(testToEdit.getTitle());
        txtDurationMinutes.setText(String.valueOf(testToEdit.getDurationMinutes()));
    }

    private void handleSave(ActionEvent e) {
        String title = txtTitle.getText().trim();
        if (title.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Title cannot be empty.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        int duration = 0;
        try {
            duration = Integer.parseInt(txtDurationMinutes.getText().trim());
            if (duration <= 0) throw new NumberFormatException();
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Duration must be a valid positive number.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        if (testToEdit == null) {
            Test newTest = new Test(0, title, duration);
            testDAO.addTest(newTest);
        } else {
            testToEdit.setTitle(title);
            testToEdit.setDurationMinutes(duration);
            testDAO.updateTest(testToEdit);
        }

        saved = true;
        dispose();
    }

    public boolean isSaved() {
        return saved;
    }
}
