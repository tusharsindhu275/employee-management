package com.project.employee;

import javax.swing.*;
import java.awt.*;
import java.sql.*;

public class UpdateEmployee extends JFrame {

    private JTextField txtId, txtName, txtGender, txtSalary;

    // DB details
    private static final String URL = "jdbc:mysql://localhost:3306/task";
    private static final String USER = "root";
    private static final String PASS = "1234";

    public UpdateEmployee() {

        setTitle("Update Employee");
        setSize(600, 450);               // normal size
        setLocationRelativeTo(null);     // center
        setResizable(true);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        // ===== MAIN PANEL =====
        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBackground(new Color(119, 136, 153));
        setContentPane(mainPanel);

        // ===== TITLE =====
        JLabel title = new JLabel("UPDATE EMPLOYEE", SwingConstants.CENTER);
        title.setFont(new Font("Tahoma", Font.BOLD | Font.ITALIC, 20));
        title.setBorder(BorderFactory.createEmptyBorder(20, 0, 20, 0));
        mainPanel.add(title, BorderLayout.NORTH);

        // ===== FORM PANEL =====
        JPanel formPanel = new JPanel(new GridLayout(4, 2, 20, 20));
        formPanel.setBorder(BorderFactory.createEmptyBorder(30, 100, 30, 100));
        formPanel.setBackground(new Color(119, 136, 153));

        formPanel.add(new JLabel("Enter ID:"));
        txtId = new JTextField();
        formPanel.add(txtId);

        formPanel.add(new JLabel("New Name:"));
        txtName = new JTextField();
        formPanel.add(txtName);

        formPanel.add(new JLabel("New Gender:"));
        txtGender = new JTextField();
        formPanel.add(txtGender);

        formPanel.add(new JLabel("New Salary:"));
        txtSalary = new JTextField();
        formPanel.add(txtSalary);

        mainPanel.add(formPanel, BorderLayout.CENTER);

        // ===== BUTTON PANEL =====
        JPanel buttonPanel = new JPanel();
        buttonPanel.setBackground(new Color(119, 136, 153));

        JButton btnUpdate = new JButton("Update");
        btnUpdate.setBackground(new Color(46, 139, 87));
        btnUpdate.setForeground(Color.WHITE);

        JButton btnBack = new JButton("Back");
        btnBack.setBackground(new Color(240, 128, 128));
        btnBack.setForeground(Color.WHITE);

        buttonPanel.add(btnUpdate);
        buttonPanel.add(btnBack);

        mainPanel.add(buttonPanel, BorderLayout.SOUTH);

        // ===== ACTIONS =====
        btnUpdate.addActionListener(e -> updateEmployee());

        btnBack.addActionListener(e -> {
            new Mainpage().setVisible(true);
            dispose();
        });
    }

    // ================= UPDATE METHOD =================
    private void updateEmployee() {

        if (txtId.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Employee ID is required ❌");
            return;
        }

        try {
            int id = Integer.parseInt(txtId.getText().trim());
            String name = txtName.getText().trim();
            String gender = txtGender.getText().trim();
            int salary = Integer.parseInt(txtSalary.getText().trim());

            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection(URL, USER, PASS);

            String sql = "UPDATE employee SET name=?, gender=?, salary=? WHERE id=?";
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, name);
            ps.setString(2, gender);
            ps.setInt(3, salary);
            ps.setInt(4, id);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                JOptionPane.showMessageDialog(this, "Employee Updated Successfully ✅");
                txtName.setText("");
                txtGender.setText("");
                txtSalary.setText("");
            } else {
                JOptionPane.showMessageDialog(this, "Employee ID not found ❌");
            }

            con.close();

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "ID & Salary must be numeric ❌");
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage());
        }
    }

    public static void main(String[] args) {
        new UpdateEmployee().setVisible(true);
    }
}