package com.project.employee;

import javax.swing.*;
import javax.swing.table.*;
import java.awt.*;
import java.sql.*;

public class FetchAllEmployee extends JFrame {

    JTable table;
    DefaultTableModel model;

    // DB details
    private static final String URL = "jdbc:mysql://localhost:3306/task";
    private static final String USER = "root";
    private static final String PASS = "1234";

    public FetchAllEmployee() {

        setTitle("Fetch Employee");
        setSize(700, 450);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        // 🔥 MAIN PANEL (BorderLayout for resize)
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(new Color(127, 255, 212)); // aqua
        setContentPane(panel);

        // 🔹 TITLE (TOP)
        JLabel title = new JLabel("FETCH EMPLOYEE TABLE", SwingConstants.CENTER);
        title.setFont(new Font("Tahoma", Font.BOLD | Font.ITALIC, 16));
        title.setForeground(Color.BLACK);
        title.setBorder(BorderFactory.createEmptyBorder(10, 0, 10, 0));
        panel.add(title, BorderLayout.NORTH);

        // 🔹 TABLE MODEL
        model = new DefaultTableModel();
        model.addColumn("ID");
        model.addColumn("Name");
        model.addColumn("Gender");
        model.addColumn("Salary");

        table = new JTable(model);
        table.setRowHeight(30);
        table.setFont(new Font("Tahoma", Font.PLAIN, 13));
        table.getTableHeader().setFont(new Font("Tahoma", Font.BOLD, 13));

        // 🔥 ODD–EVEN ROW COLOR LOGIC
        table.setDefaultRenderer(Object.class, new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(
                    JTable table, Object value, boolean isSelected,
                    boolean hasFocus, int row, int column) {

                Component c = super.getTableCellRendererComponent(
                        table, value, isSelected, hasFocus, row, column);

                if (!isSelected) {
                    if (row % 2 == 0) {
                        c.setBackground(new Color(173, 216, 230)); // light blue
                    } else {
                        c.setBackground(new Color(255, 228, 181)); // light orange
                    }
                }
                return c;
            }
        });

        // 🔹 SCROLL PANE (NO WHITE SPACE)
        JScrollPane sp = new JScrollPane(table);
        sp.setBorder(BorderFactory.createEmptyBorder());
        sp.getViewport().setBackground(new Color(127, 255, 212));
        panel.add(sp, BorderLayout.CENTER);

        // 🔹 BACK BUTTON (BOTTOM)
        JButton btnBack = new JButton("Back");
        btnBack.setFont(new Font("Tahoma", Font.PLAIN, 12));
        btnBack.setBackground(new Color(165, 42, 42));
        btnBack.setForeground(Color.WHITE);

        JPanel bottomPanel = new JPanel();
        bottomPanel.setBackground(new Color(127, 255, 212));
        bottomPanel.add(btnBack);
        panel.add(bottomPanel, BorderLayout.SOUTH);

        btnBack.addActionListener(e -> {
            new Mainpage().setVisible(true);
            dispose();
        });

        // 🔹 LOAD DATA
        loadData();
    }

    // ================= FETCH DATA =================
    private void loadData() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection(URL, USER, PASS);

            String sql = "SELECT * FROM employee";
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                model.addRow(new Object[]{
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getString("gender"),
                        rs.getInt("salary")
                });
            }
            con.close();

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, e.getMessage());
        }
    }

    public static void main(String[] args) {
        new FetchAllEmployee().setVisible(true);
    }
}