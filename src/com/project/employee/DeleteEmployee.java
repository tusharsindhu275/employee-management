package com.project.employee;

import javax.swing.*;
import java.awt.*;
import java.sql.*;

public class DeleteEmployee extends JFrame {

    // DB details
    private static final String URL = "jdbc:mysql://localhost:3306/task";
    private static final String USER = "root";
    private static final String PASS = "1234";

    private JTextField textField;   // ✅ single correct variable

    public DeleteEmployee() {

        setTitle("Delete Employee");
        setSize(600, 350);
        setLocationRelativeTo(null);
        setResizable(true);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        // ===== MAIN PANEL =====
        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBackground(new Color(220, 230, 240));
        setContentPane(mainPanel);

        // ===== TITLE =====
        JLabel title = new JLabel("DELETE EMPLOYEE", SwingConstants.CENTER);
        title.setFont(new Font("Tahoma", Font.BOLD | Font.ITALIC, 20));
        title.setForeground(new Color(25, 25, 112));
        title.setBorder(BorderFactory.createEmptyBorder(20, 0, 20, 0));
        mainPanel.add(title, BorderLayout.NORTH);

        // ===== FORM PANEL (FIXED) =====
        JPanel formPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 40));
        formPanel.setBackground(new Color(220, 230, 240));

        JLabel lblId = new JLabel("Enter Employee ID:");
        lblId.setFont(new Font("Tahoma", Font.PLAIN, 14));

        textField = new JTextField(10);                 // ✅ size control
        textField.setPreferredSize(new Dimension(150, 25));

        formPanel.add(lblId);
        formPanel.add(textField);

        mainPanel.add(formPanel, BorderLayout.CENTER);

        // ===== BUTTON PANEL =====
        JPanel buttonPanel = new JPanel();
        buttonPanel.setBackground(new Color(220, 230, 240));

        JButton btnDelete = new JButton("Delete");
        btnDelete.setBackground(new Color(178, 34, 34));
        btnDelete.setForeground(Color.WHITE);
        btnDelete.setFont(new Font("Tahoma", Font.BOLD, 13));

        JButton btnBack = new JButton("Back");
        btnBack.setBackground(new Color(169, 169, 169));
        btnBack.setFont(new Font("Tahoma", Font.PLAIN, 13));

        buttonPanel.add(btnDelete);
        buttonPanel.add(btnBack);

        mainPanel.add(buttonPanel, BorderLayout.SOUTH);

        // ===== ACTIONS =====
        btnDelete.addActionListener(e -> deleteEmployee());

        btnBack.addActionListener(e -> {
            new Mainpage().setVisible(true);
            dispose();
        });
    }

    // ================= DELETE METHOD =================
    private void deleteEmployee() {

        if (textField.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter Employee ID ❌");
            return;
        }

        try {
            int id = Integer.parseInt(textField.getText().trim());

            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection(URL, USER, PASS);

            String sql = "DELETE FROM employee WHERE id=?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, id);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                JOptionPane.showMessageDialog(this, "Employee Deleted Successfully ✅");
                textField.setText("");
            } else {
                JOptionPane.showMessageDialog(this, "Employee ID not found ❌");
            }

            con.close();

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "ID must be numeric ❌");
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage());
        }
    }

    public static void main(String[] args) {
        new DeleteEmployee().setVisible(true);
    }
}