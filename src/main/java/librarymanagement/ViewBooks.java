package librarymanagement;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.*;

public class ViewBooks extends JFrame {

    JTable table;
    DefaultTableModel model;

    public ViewBooks() {

        setTitle("View All Books");
        setSize(700, 450);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JLabel title = new JLabel("ALL LIBRARY BOOKS");
        title.setFont(new Font("Arial", Font.BOLD, 22));
        title.setHorizontalAlignment(JLabel.CENTER);

        model = new DefaultTableModel(
                new String[]{"Book ID", "Book Name", "Author", "Quantity"}, 0);

        table = new JTable(model);

        JScrollPane scrollPane = new JScrollPane(table);

        JButton refresh = new JButton("Refresh");

        refresh.addActionListener(e -> loadBooks());

        add(title, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);
        add(refresh, BorderLayout.SOUTH);

        loadBooks();
    }

    private void loadBooks() {

        model.setRowCount(0);

        String sql = "SELECT * FROM books";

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
                    rs.getInt("book_id"),
                    rs.getString("book_name"),
                    rs.getString("author"),
                    rs.getInt("quantity")
                });
            }

            rs.close();
            st.close();

        } catch (Exception e) {

            JOptionPane.showMessageDialog(this, e.getMessage());
        }
    }

    public static void main(String[] args) {
        new ViewBooks().setVisible(true);
    }
}