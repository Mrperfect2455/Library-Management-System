package librarymanagement;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.*;

public class ViewIssuedBooks extends JFrame {

    JTable table;
    DefaultTableModel model;

    public ViewIssuedBooks() {

        setTitle("View Issued Books");
        setSize(750, 450);
        setLocationRelativeTo(null);

        model = new DefaultTableModel();
        model.setColumnIdentifiers(new String[]{
            "Issue ID", "Book ID", "Student ID",
            "Issue Date", "Return Date", "Status"
        });

        table = new JTable(model);

        JScrollPane scrollPane = new JScrollPane(table);
        add(scrollPane, BorderLayout.CENTER);

        loadIssuedBooks();
    }

    private void loadIssuedBooks() {

        try {
            Connection con = DBConnection.getConnection();

            String sql = "SELECT * FROM issued_books";

            PreparedStatement pst = con.prepareStatement(sql);
            ResultSet rs = pst.executeQuery();

            model.setRowCount(0);

            while (rs.next()) {
                model.addRow(new Object[]{
                    rs.getInt("issue_id"),
                    rs.getInt("book_id"),
                    rs.getInt("student_id"),
                    rs.getDate("issue_date"),
                    rs.getDate("return_date"),
                    rs.getString("status")
                });
            }

            con.close();

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, e.getMessage());
        }
    }
}