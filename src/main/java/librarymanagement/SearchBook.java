package librarymanagement;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.*;

public class SearchBook extends JFrame {

    JTextField searchField;
    JTable table;
    DefaultTableModel model;

    public SearchBook() {

        setTitle("Search Books");
        setSize(700, 450);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        JPanel topPanel = new JPanel();

        searchField = new JTextField(20);
        JButton searchButton = new JButton("Search");

        topPanel.add(new JLabel("Book Name / Author:"));
        topPanel.add(searchField);
        topPanel.add(searchButton);

        add(topPanel, BorderLayout.NORTH);

        model = new DefaultTableModel(
            new String[]{"Book ID", "Book Name", "Author", "Quantity"}, 0
        );

        table = new JTable(model);
        add(new JScrollPane(table), BorderLayout.CENTER);

        searchButton.addActionListener(e -> searchBooks());

        searchBooks();
    }

    private void searchBooks() {

        model.setRowCount(0);

        try {
            Connection con = DBConnection.getConnection();

            String sql = "SELECT * FROM books WHERE book_name LIKE ? OR author LIKE ?";

            PreparedStatement pst = con.prepareStatement(sql);

            String search = "%" + searchField.getText() + "%";

            pst.setString(1, search);
            pst.setString(2, search);

            ResultSet rs = pst.executeQuery();

            while (rs.next()) {
                model.addRow(new Object[]{
                    rs.getInt("book_id"),
                    rs.getString("book_name"),
                    rs.getString("author"),
                    rs.getInt("quantity")
                });
            }

            con.close();

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, e.getMessage());
        }
    }
}