package ems;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class RemoveEmployeeFrame extends JFrame {
    JTextField empIdField;
    JButton removeButton;

    public RemoveEmployeeFrame() {
        setTitle("Remove Employee");
        setSize(400, 200);
        setLayout(new GridLayout(2, 2, 10, 10));

        add(new JLabel("Enter Employee ID:"));
        empIdField = new JTextField();
        add(empIdField);

        removeButton = new JButton("Remove Employee");
        add(removeButton);

        removeButton.addActionListener(e -> removeEmployee());

        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setVisible(true);
    }

    private void removeEmployee() {
        String empId = empIdField.getText().trim();

        if (empId.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter Employee ID!");
            return;
        }

        try (Connection conn = DatabaseConnection.getConnection()) {
            String sql = "DELETE FROM employees WHERE employee_id = ?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, empId);
            int rows = ps.executeUpdate();

            if (rows > 0) {
                JOptionPane.showMessageDialog(this, "Employee removed successfully!");
            } else {
                JOptionPane.showMessageDialog(this, "Employee not found!");
            }

        } catch (Exception ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(this, "Error removing employee.");
        }
    }
}
