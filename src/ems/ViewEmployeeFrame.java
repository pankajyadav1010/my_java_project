package ems;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.*;

public class ViewEmployeeFrame extends JFrame {
    JTable table;
    DefaultTableModel model;

    public ViewEmployeeFrame() {
        setTitle("View Employees");
        setSize(700, 400);
        setLayout(new BorderLayout());

        // Table columns
        String[] columns = {"Employee ID", "Name", "Department", "Designation", "Salary"};
        model = new DefaultTableModel(columns, 0);
        table = new JTable(model);

        JScrollPane scrollPane = new JScrollPane(table);
        add(scrollPane, BorderLayout.CENTER);

        // Load data from MySQL
        loadEmployees();

        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setVisible(true);
    }

    private void loadEmployees() {
        try (Connection conn = DatabaseConnection.getConnection()) {
            // ✅ Fixed: Changed 'position' → 'designation'
            String sql = "SELECT employee_id, name, department, designation, salary FROM employees";
            PreparedStatement ps = conn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            // Clear table before loading
            model.setRowCount(0);

            while (rs.next()) {
                String id = rs.getString("employee_id");
                String name = rs.getString("name");
                String dept = rs.getString("department");
                String desig = rs.getString("designation");
                double salary = rs.getDouble("salary");

                model.addRow(new Object[]{id, name, dept, desig, salary});
            }

        } catch (Exception ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(this, "Error loading employee data.");
        }
    }
}
