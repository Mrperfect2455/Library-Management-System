package librarymanagement;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.*;

public class ViewStudents extends JFrame {

    JTable table;
    DefaultTableModel model;

    public ViewStudents() {

        setTitle("View Students");
        setSize(700, 450);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JLabel title = new JLabel("ALL STUDENTS");
        title.setFont(new Font("Arial", Font.BOLD, 22));
        title.setHorizontalAlignment(JLabel.CENTER);

        model = new DefaultTableModel(
                new String[]{"Student ID", "Student Name", "Course", "Phone"}, 0);

        table = new JTable(model);

        JScrollPane scrollPane = new JScrollPane(table);

        JButton refresh = new JButton("Refresh");

        refresh.addActionListener(e -> loadStudents());

        add(title, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);
        add(refresh, BorderLayout.SOUTH);

        loadStudents();
    }

    private void loadStudents() {

        model.setRowCount(0);

        String sql = "SELECT * FROM students";

        try (Connection con = DBConnection.getConnection()) {

            if (con == null) {
                JOptionPane.showMessageDialog(this,
                        "Database connection failed!");
                return;
            }

            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(sql);

            while (rs.next()) {

                model.addRow(new Object[]{
                    rs.getInt("student_id"),
                    rs.getString("student_name"),
                    rs.getString("course"),
                    rs.getString("phone")
                });
            }

            rs.close();
            st.close();

        } catch (Exception e) {

            JOptionPane.showMessageDialog(this, e.getMessage());
        }
    }

    public static void main(String[] args) {
        new ViewStudents().setVisible(true);
    }
}