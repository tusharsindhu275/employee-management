package com.project.employee;

import javax.swing.*;
import java.awt.*;
import java.sql.*;

public class fetch extends JFrame {

    private JTextField txtEmployeeId;
    private JTextArea textArea;

    public fetch() {

        setTitle("Fetch Employee");
        setSize(900, 600);                 // normal size
        setLocationRelativeTo(null);
        setResizable(true);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        // ===== MAIN PANEL =====
        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBackground(new Color(240, 230, 140));
        setContentPane(mainPanel);

        // ===== TITLE =====
        JLabel lblTitle = new JLabel("FETCH EMPLOYEE", SwingConstants.CENTER);
        lblTitle.setFont(new Font("Times New Roman", Font.BOLD | Font.ITALIC, 20));
        lblTitle.setBorder(BorderFactory.createEmptyBorder(20, 0, 20, 0));
        mainPanel.add(lblTitle, BorderLayout.NORTH);

        // ===== CENTER FORM PANEL =====
        JPanel centerPanel = new JPanel();
        centerPanel.setBackground(new Color(240, 230, 140));
        centerPanel.setLayout(new BoxLayout(centerPanel, BoxLayout.Y_AXIS));
        mainPanel.add(centerPanel, BorderLayout.CENTER);

        // ---- ID ROW ----
        JPanel idPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 10));
        idPanel.setBackground(new Color(240, 230, 140));

        JLabel lblId = new JLabel("Enter ID:");
        txtEmployeeId = new JTextField(15);
        JButton btnFetch = new JButton("Fetch");

        idPanel.add(lblId);
        idPanel.add(txtEmployeeId);
        idPanel.add(btnFetch);

        centerPanel.add(idPanel);

        // ---- TEXT AREA ----
        textArea = new JTextArea(8, 40);
        textArea.setEditable(false);
        textArea.setFont(new Font("Tahoma", Font.PLAIN, 18));
        textArea.setForeground(new Color(50, 205, 50));

        JScrollPane scrollPane = new JScrollPane(textArea);
        scrollPane.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
        scrollPane.getViewport().setBackground(Color.WHITE);

        centerPanel.add(scrollPane);

        // ===== BACK BUTTON =====
        JButton btnBack = new JButton("Back");
        JPanel bottomPanel = new JPanel();
        bottomPanel.setBackground(new Color(240, 230, 140));
        bottomPanel.add(btnBack);
        mainPanel.add(bottomPanel, BorderLayout.SOUTH);

        // ===== ACTIONS =====
        btnFetch.addActionListener(e -> fetchEmployee());
        btnBack.addActionListener(e -> {
            new Mainpage().setVisible(true);
            dispose();
        });
    }

    // ===== DATABASE LOGIC =====
    private void fetchEmployee() {

        String id = txtEmployeeId.getText().trim();

        if (id.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter Employee ID ❌");
            return;
        }

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/task",
                    "root",
                    "1234"
            );

            PreparedStatement ps =
                    con.prepareStatement("SELECT * FROM employee WHERE id=?");
            ps.setInt(1, Integer.parseInt(id));

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                textArea.setText(
                        "ID     : " + rs.getInt("id") + "\n" +
                        "Name   : " + rs.getString("name") + "\n" +
                        "Gender : " + rs.getString("gender") + "\n" +
                        "Salary : " + rs.getInt("salary")
                );
            } else {
                JOptionPane.showMessageDialog(this, "Employee Not Found ❌");
                textArea.setText("");
            }

            con.close();

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "ID must be numeric ❌");
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage());
        }
    }

    public static void main(String[] args) {
        new fetch().setVisible(true);
    }
}