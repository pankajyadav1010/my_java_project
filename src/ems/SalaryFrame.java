package ems;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class SalaryFrame extends JFrame implements ActionListener {
    JTextField txtEmpId, txtBasic, txtBonus, txtDeduction;
    JTextArea txtSlip;
    JButton btnGenerate, btnClear;

    public SalaryFrame() {
        setTitle("Salary Generation");
        setSize(520, 450);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));
        ((JComponent)getContentPane()).setBorder(BorderFactory.createEmptyBorder(10,10,10,10));

        JPanel form = new JPanel(new GridLayout(4, 2, 10, 10));
        form.setBorder(BorderFactory.createTitledBorder("Salary Details"));

        form.add(new JLabel("Employee ID:"));
        txtEmpId = new JTextField(); form.add(txtEmpId);

        form.add(new JLabel("Basic Salary:"));
        txtBasic = new JTextField(); form.add(txtBasic);

        form.add(new JLabel("Bonus:"));
        txtBonus = new JTextField(); form.add(txtBonus);

        form.add(new JLabel("Deduction:"));
        txtDeduction = new JTextField(); form.add(txtDeduction);

        JPanel btnPanel = new JPanel();
        btnGenerate = new JButton("Generate Slip");
        btnClear = new JButton("Clear");
        btnPanel.add(btnGenerate); btnPanel.add(btnClear);

        txtSlip = new JTextArea(10, 40);
        txtSlip.setEditable(false);
        JScrollPane scroll = new JScrollPane(txtSlip);

        add(form, BorderLayout.NORTH);
        add(btnPanel, BorderLayout.CENTER);
        add(scroll, BorderLayout.SOUTH);

        btnGenerate.addActionListener(this);
        btnClear.addActionListener(this);

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == btnGenerate) {
            try {
                double basic = Double.parseDouble(txtBasic.getText());
                double bonus = Double.parseDouble(txtBonus.getText());
                double deduction = Double.parseDouble(txtDeduction.getText());
                double net = basic + bonus - deduction;

                txtSlip.setText("------ Salary Slip ------\n" +
                        "Employee ID: " + txtEmpId.getText() + "\n" +
                        "Basic Salary: ₹" + basic + "\n" +
                        "Bonus: ₹" + bonus + "\n" +
                        "Deduction: ₹" + deduction + "\n" +
                        "---------------------------\n" +
                        "Net Pay: ₹" + net + "\n" +
                        "---------------------------");
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Enter valid numbers!");
            }
        } else {
            txtEmpId.setText(""); txtBasic.setText(""); txtBonus.setText(""); txtDeduction.setText(""); txtSlip.setText("");
        }
    }
}
