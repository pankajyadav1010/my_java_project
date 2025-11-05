package ems;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class AddEmployeeFrame extends JFrame {
    JTextField empIdField, nameField, deptField, desigField, salaryField;
    JButton saveButton;

    public AddEmployeeFrame() {
        setTitle("Add Employee");
        setSize(400, 350);
        setLayout(new GridLayout(6, 2, 10, 10));

        add(new JLabel("Employee ID:"));
        empIdField = new JTextField();
        add(empIdField);

        add(new JLabel("Name:"));
        nameField = new JTextField();
        add(nameField);

        add(new JLabel("Department:"));
        deptField = new JTextField();
        add(deptField);

        add(new JLabel("Designation:"));
        desigField = new JTextField();
        add(desigField);

        add(new JLabel("Salary:"));
        salaryField = new JTextField();
        add(salaryField);

        saveButton = new JButton("Save Employee");
        add(saveButton);

        saveButton.addActionListener(e -> saveEmployee());

        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setVisible(true);
    }

    private void saveEmployee() {
        String empId = empIdField.getText().trim();
        String name = nameField.getText().trim();
        String dept = deptField.getText().trim();
        String desig = desigField.getText().trim();
        String salaryStr = salaryField.getText().trim();

        if (empId.isEmpty() || name.isEmpty() || dept.isEmpty() || desig.isEmpty() || salaryStr.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please fill all fields!");
            return;
        }

        try (Connection conn = DatabaseConnection.getConnection()) {
            String sql = "INSERT INTO employees (employee_id, name, department, designation, salary) VALUES (?, ?, ?, ?, ?)";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, empId);
            ps.setString(2, name);
            ps.setString(3, dept);
            ps.setString(4, desig);
            ps.setDouble(5, Double.parseDouble(salaryStr));
            ps.executeUpdate();

            JOptionPane.showMessageDialog(this, "Employee Added Successfully!");
            empIdField.setText("");
            nameField.setText("");
            deptField.setText("");
            desigField.setText("");
            salaryField.setText("");

        } catch (SQLIntegrityConstraintViolationException e) {
            JOptionPane.showMessageDialog(this, "Employee ID already exists!");
        } catch (Exception ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(this, "Error saving employee: " + ex.getMessage());
        }
    }
}
