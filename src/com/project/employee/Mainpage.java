package com.project.employee;

import java.awt.*;
import javax.swing.*;

public class Mainpage extends JFrame {

    public Mainpage() {

    	setTitle("Employee Management System");
    	setSize(900, 600);              // normal opening size
    	setLocationRelativeTo(null);    // center screen
    	setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    	setResizable(true);             // allow maximize/restore

        // ===== MAIN PANEL =====
        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBackground(new Color(230, 240, 250));
        setContentPane(mainPanel);

        // ===== TITLE =====
        JLabel title = new JLabel("EMPLOYEE MANAGEMENT SYSTEM", SwingConstants.CENTER);
        title.setFont(new Font("Times New Roman", Font.BOLD, 22));
        title.setForeground(new Color(25, 25, 112));
        title.setBorder(BorderFactory.createEmptyBorder(20, 0, 20, 0));
        mainPanel.add(title, BorderLayout.NORTH);

        // ===== CENTER BUTTON PANEL =====
        JPanel centerPanel = new JPanel(new GridLayout(3, 2, 25, 25));
        centerPanel.setBorder(BorderFactory.createEmptyBorder(50, 200, 50, 200));
        centerPanel.setBackground(new Color(230, 240, 250));

        JButton btnFetch = new JButton("FETCH EMPLOYEE");
        JButton btnFetchAll = new JButton("FETCH ALL EMPLOYEE");
        JButton btnAdd = new JButton("ADD EMPLOYEE");
        JButton btnUpdate = new JButton("UPDATE EMPLOYEE");
        JButton btnDelete = new JButton("DELETE EMPLOYEE");
        JButton btnExit = new JButton("EXIT");

        styleButton(btnFetch);
        styleButton(btnFetchAll);
        styleButton(btnAdd);
        styleButton(btnUpdate);
        styleButton(btnDelete);

        btnExit.setBackground(new Color(178, 34, 34));
        btnExit.setForeground(Color.WHITE);
        btnExit.setFont(new Font("Tahoma", Font.BOLD, 14));

        centerPanel.add(btnFetch);
        centerPanel.add(btnFetchAll);
        centerPanel.add(btnAdd);
        centerPanel.add(btnUpdate);
        centerPanel.add(btnDelete);
        centerPanel.add(btnExit);

        mainPanel.add(centerPanel, BorderLayout.CENTER);

        // ===== NAVIGATION =====
        btnFetch.addActionListener(e -> {
            new fetch().setVisible(true);
            dispose();
        });

        btnFetchAll.addActionListener(e -> {
            new FetchAllEmployee().setVisible(true);
            dispose();
        });

        btnAdd.addActionListener(e -> {
            new Addemployee().setVisible(true);
            dispose();
        });

        btnUpdate.addActionListener(e -> {
            new UpdateEmployee().setVisible(true);
            dispose();
        });

        btnDelete.addActionListener(e -> {
            new DeleteEmployee().setVisible(true);
            dispose();
        });

        btnExit.addActionListener(e -> System.exit(0));
    }

    private void styleButton(JButton btn) {
        btn.setFont(new Font("Tahoma", Font.BOLD, 14));
        btn.setBackground(new Color(70, 130, 180));
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
    }

    public static void main(String[] args) {
        new Mainpage().setVisible(true);
    }
}