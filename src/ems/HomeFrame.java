package ems;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class HomeFrame extends JFrame implements ActionListener {
    JButton btnAddEmp, btnViewEmp, btnAttendance, btnViewAttendance,
            btnLeave, btnSalary, btnRemoveEmp, btnLogout;

    public HomeFrame() {
        setTitle("Employee Management System - Home");
        setSize(600, 400);
        setLocationRelativeTo(null);
        setLayout(new GridLayout(4, 2, 15, 15));
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        ((JComponent)getContentPane()).setBorder(BorderFactory.createEmptyBorder(15,15,15,15));

        btnAddEmp = new JButton("Add Employee");
        btnViewEmp = new JButton("View Employees");
        btnAttendance = new JButton("Employee Attendance");
        btnViewAttendance = new JButton("View Attendance");
        btnLeave = new JButton("Apply / Leave Data");
        btnSalary = new JButton("Salary & Slip");
        btnRemoveEmp = new JButton("Remove Employee");
        btnLogout = new JButton("Logout");

        add(btnAddEmp); add(btnViewEmp);
        add(btnAttendance); add(btnViewAttendance);
        add(btnLeave); add(btnSalary);
        add(btnRemoveEmp); add(btnLogout);

        btnAddEmp.addActionListener(this);
        btnViewEmp.addActionListener(this);
        btnAttendance.addActionListener(this);
        btnViewAttendance.addActionListener(this);
        btnLeave.addActionListener(this);
        btnSalary.addActionListener(this);
        btnRemoveEmp.addActionListener(this);
        btnLogout.addActionListener(this);

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        Object src = e.getSource();

        if (src == btnAddEmp) new AddEmployeeFrame();
        else if (src == btnViewEmp) new ViewEmployeeFrame();
        else if (src == btnAttendance) new AttendanceFrame();
        else if (src == btnViewAttendance) new ViewAttendanceFrame();
        
        
        else if (src == btnLeave) new ApplyLeaveFrame();
        else if (src == btnSalary) new SalaryFrame();

        else if (src == btnRemoveEmp) new RemoveEmployeeFrame();
        else if (src == btnLogout) {
            dispose();
            new LoginFrame();
        }
    }
}
