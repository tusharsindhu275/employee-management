package com.project.employee;

import javax.swing.*;
import java.awt.*;
import java.sql.*;

public class Addemployee extends JFrame {

    private JTextField txtId, txtName, txtGender, txtSalary;

    public Addemployee() {

        setTitle("Add Employee");
        setSize(600, 450);                 // normal size
        setLocationRelativeTo(null);       // center
        setResizable(true);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        // ===== MAIN PANEL =====
        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBackground(new Color(255, 192, 203));
        setContentPane(mainPanel);

        // ===== TITLE =====
        JLabel title = new JLabel("ADD EMPLOYEE", SwingConstants.CENTER);
        title.setBackground(new Color(240, 240, 240));
        title.setFont(new Font("Times New Roman", Font.BOLD | Font.ITALIC, 21));
        title.setForeground(new Color(128, 0, 0));
        title.setBorder(BorderFactory.createEmptyBorder(20, 0, 20, 0));
        mainPanel.add(title, BorderLayout.NORTH);

        // ===== FORM PANEL =====
        JPanel formPanel = new JPanel(new GridLayout(4, 2, 20, 20));
        formPanel.setBorder(BorderFactory.createEmptyBorder(30, 100, 30, 100));
        formPanel.setBackground(new Color(255, 192, 203));

        JLabel label = new JLabel("Enter ID:");
        label.setFont(new Font("Tahoma", Font.PLAIN, 12));
        formPanel.add(label);
        txtId = new JTextField();
        formPanel.add(txtId);

        JLabel label_1 = new JLabel("Enter Name:");
        label_1.setFont(new Font("Tahoma", Font.PLAIN, 12));
        formPanel.add(label_1);
        txtName = new JTextField();
        formPanel.add(txtName);

        JLabel label_2 = new JLabel("Enter Gender:");
        label_2.setFont(new Font("Tahoma", Font.PLAIN, 12));
        formPanel.add(label_2);
        txtGender = new JTextField();
        formPanel.add(txtGender);

        JLabel label_3 = new JLabel("Enter Salary:");
        label_3.setFont(new Font("Tahoma", Font.PLAIN, 12));
        formPanel.add(label_3);
        txtSalary = new JTextField();
        formPanel.add(txtSalary);

        mainPanel.add(formPanel, BorderLayout.CENTER);

        // ===== BUTTON PANEL =====
        JPanel buttonPanel = new JPanel();
        buttonPanel.setBackground(new Color(255, 192, 203));

        JButton btnAdd = new JButton("Add");
        btnAdd.setBackground(new Color(60, 179, 113));
        btnAdd.setForeground(Color.WHITE);

        JButton btnBack = new JButton("Back");
        btnBack.setBackground(new Color(147, 112, 219));
        btnBack.setForeground(Color.WHITE);

        buttonPanel.add(btnAdd);
        buttonPanel.add(btnBack);

        mainPanel.add(buttonPanel, BorderLayout.SOUTH);

        // ===== ADD BUTTON LOGIC =====
        btnAdd.addActionListener(e -> addEmployee());

        // ===== BACK BUTTON =====
        btnBack.addActionListener(e -> {
            new Mainpage().setVisible(true);
            dispose();
        });
    }

    // ===== DATABASE INSERT METHOD =====
    private void addEmployee() {
        try {
            int id = Integer.parseInt(txtId.getText().trim());
            String name = txtName.getText().trim();
            String gender = txtGender.getText().trim();
            int salary = Integer.parseInt(txtSalary.getText().trim());

            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/task",
                    "root",
                    "1234"
            );

            String sql = "INSERT INTO employee (id, name, gender, salary) VALUES (?, ?, ?, ?)";
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, id);
            ps.setString(2, name);
            ps.setString(3, gender);
            ps.setInt(4, salary);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                JOptionPane.showMessageDialog(this, "Employee Added Successfully ✅");
                txtId.setText("");
                txtName.setText("");
                txtGender.setText("");
                txtSalary.setText("");
            }

            con.close();

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "ID & Salary must be numbers ❌");
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage());
        }
    }

    public static void main(String[] args) {
        new Addemployee().setVisible(true);
    }
}