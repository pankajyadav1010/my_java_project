package ems;

import javax.swing.*;
import java.awt.*;
import java.sql.*;

public class ApplyLeaveFrame extends JFrame {
    private JTextField empIdField, fromField, toField;
    private JTextArea reasonArea;
    private JButton applyButton;

    public ApplyLeaveFrame() {
        setTitle("Apply Leave");
        setSize(400, 350);
        setLayout(new GridLayout(5, 2, 10, 10));

        add(new JLabel("Employee ID:"));
        empIdField = new JTextField();
        add(empIdField);

        add(new JLabel("From Date (YYYY-MM-DD):"));
        fromField = new JTextField();
        add(fromField);

        add(new JLabel("To Date (YYYY-MM-DD):"));
        toField = new JTextField();
        add(toField);

        add(new JLabel("Reason:"));
        reasonArea = new JTextArea();
        add(reasonArea);

        applyButton = new JButton("Apply Leave");
        add(new JLabel()); // empty cell
        add(applyButton);

        applyButton.addActionListener(e -> applyLeave());

        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setVisible(true);
    }

    private void applyLeave() {
        String empId = empIdField.getText().trim();
        String fromDate = fromField.getText().trim();
        String toDate = toField.getText().trim();
        String reason = reasonArea.getText().trim();

        if (empId.isEmpty() || fromDate.isEmpty() || toDate.isEmpty() || reason.isEmpty()) {
            JOptionPane.showMessageDialog(this, "All fields are required!");
            return;
        }

        try (Connection conn = DatabaseConnection.getConnection()) {
            String sql = "INSERT INTO leaves (emp_id, from_date, to_date, reason) VALUES (?, ?, ?, ?)";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, empId);
            ps.setString(2, fromDate);
            ps.setString(3, toDate);
            ps.setString(4, reason);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                JOptionPane.showMessageDialog(this, "Leave Applied Successfully!");
                empIdField.setText("");
                fromField.setText("");
                toField.setText("");
                reasonArea.setText("");
            } else {
                JOptionPane.showMessageDialog(this, "Failed to apply leave.");
            }

        } catch (Exception ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(this, "Error applying leave: " + ex.getMessage());
        }
    }
}
